package io.github.xfacthd.framedblocks.common.data;

import com.google.common.base.Stopwatch;
import com.mojang.logging.LogUtils;
import io.github.xfacthd.framedblocks.api.block.IFramedBlock;
import io.github.xfacthd.framedblocks.api.block.cache.StateCache;
import io.github.xfacthd.framedblocks.api.model.wrapping.statemerger.StateMerger;
import io.github.xfacthd.framedblocks.api.util.Utils;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class StateCacheBuilder {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static void initializeStateCaches() {
        LOGGER.debug("Initializing custom state metadata caches");
        Stopwatch watch = Stopwatch.createStarted();
        long stateCount = 0L;
        ObjectOpenHashSet<StateCache> cacheDedup = new ObjectOpenHashSet<>();
        cacheDedup.add(StateCache.EMPTY);
        for (Block block : BuiltInRegistries.BLOCK) {
            if (!(block instanceof IFramedBlock framedBlock)) {
                continue;
            }

            List<BlockState> states = block.getStateDefinition().getPossibleStates();
            StateMerger stateMerger = framedBlock.getStateMerger();
            Map<BlockState, StateCache> caches = new IdentityHashMap<>(states.size());
            for (BlockState state : states) {
                StateCache cache = caches.computeIfAbsent(stateMerger.apply(state), framedBlock::initCache);
                cache = cacheDedup.addOrGet(cache);
                state.framedblocks$initCache(cache);
            }
            stateCount += states.size();
        }
        watch.stop();
        LOGGER.debug("Initialized {} unique caches for {} states in {}", cacheDedup.size(), stateCount, watch);
    }

    public static final class CacheReloader implements ResourceManagerReloadListener {
        public static final CacheReloader INSTANCE = new CacheReloader();
        public static final Identifier LISTENER_ID = Utils.id("state_caches");

        private CacheReloader() { }

        @Override
        public void onResourceManagerReload(ResourceManager mgr) {
            initializeStateCaches();
        }
    }

    private StateCacheBuilder() { }
}
