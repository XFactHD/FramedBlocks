package io.github.xfacthd.framedblocks.common.data.facepreds.slopeslab;

import io.github.xfacthd.framedblocks.api.block.FramedProperties;
import io.github.xfacthd.framedblocks.api.predicate.fullface.FullFacePredicate;
import io.github.xfacthd.framedblocks.common.data.PropertyHolder;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

public final class SlopeSlabFullFacePredicate implements FullFacePredicate {
    public static final SlopeSlabFullFacePredicate INSTANCE = new SlopeSlabFullFacePredicate();

    private SlopeSlabFullFacePredicate() { }

    @Override
    public boolean test(BlockState state, Direction side) {
        boolean top = state.getValue(FramedProperties.TOP);
        if (state.getValue(PropertyHolder.UPSIDE_DOWN)) {
            return top && side == Direction.UP;
        } else {
            return !top && side == Direction.DOWN;
        }
    }
}
