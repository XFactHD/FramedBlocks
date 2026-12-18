package io.github.xfacthd.framedblocks.api.render.fakelevel;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.model.data.ModelData;

/// Freestanding implementation of a block render fake level for use in contexts where a real
/// level is either unavailable or is intentionally not used. Anchored at (0,0,0) by default.
public non-sealed interface FreestandingBlockRenderFakeLevel extends BlockRenderFakeLevel {
    @Override
    default BlockPos blockPos() {
        return BlockPos.ZERO;
    }

    /// Simple implementation of a freestanding fake level.
    ///
    /// @param blockState The blockstate to provide at the anchor position
    /// @param modelData  The model data to provide at the anchor position
    record Simple(BlockState blockState, ModelData modelData) implements FreestandingBlockRenderFakeLevel { }
}
