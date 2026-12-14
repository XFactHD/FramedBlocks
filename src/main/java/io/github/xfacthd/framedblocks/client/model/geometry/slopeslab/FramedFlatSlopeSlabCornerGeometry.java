package io.github.xfacthd.framedblocks.client.model.geometry.slopeslab;

import io.github.xfacthd.framedblocks.api.block.FramedProperties;
import io.github.xfacthd.framedblocks.api.model.data.FramedBlockData;
import io.github.xfacthd.framedblocks.api.model.data.QuadMapBuilder;
import io.github.xfacthd.framedblocks.api.model.geometry.Geometry;
import io.github.xfacthd.framedblocks.api.model.quad.Modifiers;
import io.github.xfacthd.framedblocks.api.model.quad.QuadModifier;
import io.github.xfacthd.framedblocks.api.model.wrapping.GeometryFactory;
import io.github.xfacthd.framedblocks.common.data.PropertyHolder;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.Direction;
import org.jspecify.annotations.Nullable;

public class FramedFlatSlopeSlabCornerGeometry extends Geometry {
    private final Direction facing;
    private final boolean top;
    private final boolean upsideDown;
    private final boolean altSlope;

    public FramedFlatSlopeSlabCornerGeometry(GeometryFactory.Context ctx) {
        this.facing = ctx.state().getValue(FramedProperties.FACING_HOR);
        this.top = ctx.state().getValue(FramedProperties.TOP);
        this.upsideDown = ctx.state().getValue(PropertyHolder.UPSIDE_DOWN);
        this.altSlope = ctx.state().getValue(FramedProperties.ALT_SLOPE);
    }

    @Override
    public void transformQuad(QuadMapBuilder quadMap, BakedQuad quad, FramedBlockData blockData, @Nullable Object modelData) {
        Direction face = quad.direction();
        boolean offset = upsideDown != top;

        if (!altSlope && (face == facing.getOpposite() || face == facing.getClockWise())) {
            Direction cutDir = face == facing.getClockWise() ? face.getClockWise() : face.getCounterClockWise();
            float lenTop = upsideDown ? 1F : 0F;
            float lenBot = upsideDown ? 0F : 1F;

            QuadModifier.of(quad)
                    .apply(Modifiers.cut(cutDir, lenTop, lenBot))
                    .apply(Modifiers.makeVerticalSlope(!upsideDown, FramedSlopeSlabGeometry.SLOPE_ANGLE))
                    .applyIf(Modifiers.offset(upsideDown ? Direction.DOWN : Direction.UP, .5F), offset)
                    .export(quadMap, null);
        } else if (altSlope && ((!upsideDown && face == Direction.UP) || (upsideDown && face == Direction.DOWN))) {
            QuadModifier.of(quad)
                    .apply(Modifiers.cut(facing.getClockWise(), 1, 0))
                    .apply(Modifiers.makeVerticalSlope(facing.getOpposite(), FramedSlopeSlabGeometry.SLOPE_ANGLE_VERT))
                    .applyIf(Modifiers.offset(upsideDown ? Direction.UP : Direction.DOWN, .5F), !offset)
                    .export(quadMap, null);

            QuadModifier.of(quad)
                    .apply(Modifiers.cut(facing.getOpposite(), 0, 1))
                    .apply(Modifiers.makeVerticalSlope(facing.getClockWise(), FramedSlopeSlabGeometry.SLOPE_ANGLE_VERT))
                    .applyIf(Modifiers.offset(upsideDown ? Direction.UP : Direction.DOWN, .5F), !offset)
                    .export(quadMap, null);
        } else if (face == facing || face == facing.getCounterClockWise()) {
            boolean rightFace = face == facing;
            float right = rightFace ? (offset ? .5F : 0) : (offset ? 1 : .5F);
            float left =  rightFace ? (offset ? 1 : .5F) : (offset ? .5F : 0);

            QuadModifier.of(quad)
                    .apply(Modifiers.cut(upsideDown ? Direction.DOWN : Direction.UP, right, left))
                    .applyIf(Modifiers.cut(upsideDown ? Direction.UP : Direction.DOWN, .5F), offset)
                    .export(quadMap, face);
        } else if ((upsideDown && !top && face == Direction.UP) || (!upsideDown && top && face == Direction.DOWN)) {
            QuadModifier.of(quad)
                    .apply(Modifiers.setPosition(.5F))
                    .export(quadMap, null);
        }
    }
}
