package io.github.xfacthd.framedblocks.common.datagen.providers.registry;

import io.github.xfacthd.framedblocks.common.block.interactive.FramedItemFrameBlock;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import java.util.Optional;

public final class FramedBlockSoundSetProvider {
    public static void buildBlockSoundSets(BootstrapContext<BlockSoundSet> context) {
        context.register(FramedItemFrameBlock.NORMAL_SOUND, new BlockSoundSet(
                1F, 1F,
                Optional.of(holder(SoundEvents.ITEM_FRAME_BREAK)),
                Optional.empty(),
                Optional.of(holder(SoundEvents.ITEM_FRAME_PLACE)),
                Optional.of(SoundEvents.SCAFFOLDING.hitSound().orElseThrow()),
                Optional.empty()
        ));
        context.register(FramedItemFrameBlock.GLOWING_SOUND, new BlockSoundSet(
                1F, 1F,
                Optional.of(holder(SoundEvents.GLOW_ITEM_FRAME_BREAK)),
                Optional.empty(),
                Optional.of(holder(SoundEvents.GLOW_ITEM_FRAME_PLACE)),
                Optional.of(SoundEvents.SCAFFOLDING.hitSound().orElseThrow()),
                Optional.empty()
        ));
    }

    private static Holder<SoundEvent> holder(SoundEvent event) {
        return BuiltInRegistries.SOUND_EVENT.wrapAsHolder(event);
    }

    private FramedBlockSoundSetProvider() { }
}
