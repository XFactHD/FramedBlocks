package io.github.xfacthd.framedblocks.api.model.wrapping.statemerger;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Set;

final class IgnoreAllStateMerger extends StateMerger {
    IgnoreAllStateMerger(Block block) {
        super(Set.copyOf(block.getStateDefinition().getProperties()));
    }

    @Override
    public BlockState apply(BlockState state) {
        return state.getBlock().defaultBlockState();
    }
}
