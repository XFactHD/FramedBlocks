package io.github.xfacthd.framedblocks.api.render.fakelevel;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.lighting.LightEngine;
import net.neoforged.neoforge.client.model.ModelDataViewBlockAndTintGetter;

/// Root interface of fake levels used for rendering block models outside of chunk geometry.
public sealed interface BlockRenderFakeLevel extends ModelDataViewBlockAndTintGetter permits DelegatingBlockRenderFakeLevel, FreestandingBlockRenderFakeLevel {
    @Override
    default int getBrightness(LightLayer layer, BlockPos pos) {
        return LightEngine.MAX_LEVEL;
    }
}
