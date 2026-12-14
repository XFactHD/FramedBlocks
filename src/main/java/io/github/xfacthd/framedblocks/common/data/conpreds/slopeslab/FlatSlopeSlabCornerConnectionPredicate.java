package io.github.xfacthd.framedblocks.common.data.conpreds.slopeslab;

import io.github.xfacthd.framedblocks.api.block.FramedProperties;
import io.github.xfacthd.framedblocks.api.predicate.contex.ConnectionPredicate;
import io.github.xfacthd.framedblocks.common.data.PropertyHolder;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class FlatSlopeSlabCornerConnectionPredicate implements ConnectionPredicate {
    @Override
    public boolean canConnectFullEdge(BlockState state, Direction side, @Nullable Direction edge) {
        Direction facing = state.getValue(FramedProperties.FACING_HOR);
        boolean top = state.getValue(FramedProperties.TOP);
        boolean upsideDown = state.getValue(PropertyHolder.UPSIDE_DOWN);
        Direction dirTwo = upsideDown ? Direction.UP : Direction.DOWN;

        if (upsideDown == top) {
            if (side == dirTwo) {
                return true;
            }
            if (side == facing || side == facing.getCounterClockWise()) {
                return edge == dirTwo;
            }
        }
        return false;
    }

    @Override
    public boolean canConnectDetailed(BlockState state, Direction side, Direction edge) {
        Direction facing = state.getValue(FramedProperties.FACING_HOR);
        boolean top = state.getValue(FramedProperties.TOP);
        boolean upsideDown = state.getValue(PropertyHolder.UPSIDE_DOWN);
        Direction dirTwo = upsideDown ? Direction.DOWN : Direction.UP;

        if (side == facing) {
            return edge == facing.getCounterClockWise();
        }
        if (upsideDown != top && side == dirTwo.getOpposite()) {
            return true;
        }
        if (side == facing.getCounterClockWise()) {
            return edge == facing;
        }
        if (side == dirTwo || side == facing.getClockWise() || side == facing.getOpposite()) {
            if (upsideDown != top && (edge == facing.getOpposite() || edge == facing.getClockWise())) {
                return true;
            }
            return edge == facing || edge == facing.getCounterClockWise();
        }
        return false;
    }
}
