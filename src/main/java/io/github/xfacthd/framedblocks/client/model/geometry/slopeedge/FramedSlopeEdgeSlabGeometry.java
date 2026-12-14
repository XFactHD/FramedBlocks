package io.github.xfacthd.framedblocks.client.model.geometry.slopeedge;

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

public class FramedSlopeEdgeSlabGeometry extends Geometry {
    private final Direction dir;
    private final boolean top;
    private final boolean upsideDown;
    private final boolean altSlope;
    private final boolean backfaceAligned;

    public FramedSlopeEdgeSlabGeometry(GeometryFactory.Context ctx) {
        this.dir = ctx.state().getValue(FramedProperties.FACING_HOR);
        this.top = ctx.state().getValue(FramedProperties.TOP);
        this.upsideDown = ctx.state().getValue(PropertyHolder.UPSIDE_DOWN);
        this.altSlope = ctx.state().getValue(FramedProperties.ALT_SLOPE);
        this.backfaceAligned = upsideDown == top;
    }

    @Override
    public void transformQuad(QuadMapBuilder quadMap, BakedQuad quad, FramedBlockData blockData, @Nullable Object cacheKeyUserData) {
        Direction quadDir = quad.direction();
        Direction backFace = upsideDown ? Direction.UP : Direction.DOWN;
        if (quadDir == dir) {
            QuadModifier.of(quad)
                    .apply(Modifiers.cut(top ? Direction.DOWN : Direction.UP, .5F))
                    .export(quadMap, dir);
        } else if (quadDir == backFace) {
            if (!backfaceAligned) {
                QuadModifier.of(quad)
                        .apply(Modifiers.setPosition(.5F))
                        .export(quadMap, null);
            }
        } else if (quadDir == backFace.getOpposite()) {
            QuadModifier.of(quad)
                    .apply(Modifiers.cut(dir.getOpposite(), .5F))
                    .applyIf(Modifiers.setPosition(.5F), backfaceAligned)
                    .export(quadMap, backfaceAligned ? null : quadDir);

            if (altSlope) {
                QuadModifier.of(quad)
                        .apply(Modifiers.cut(dir, .5F))
                        .apply(Modifiers.makeVerticalSlope(dir, -45))
                        .apply(Modifiers.offset(backFace, backfaceAligned ? 1F : .5F))
                        .export(quadMap, null);
            }
        } else if (quadDir == dir.getOpposite()) {
            if (!altSlope) {
                QuadModifier.of(quad)
                        .apply(Modifiers.cut(backFace.getOpposite(), .5F))
                        .apply(Modifiers.makeVerticalSlope(upsideDown, -45))
                        .apply(Modifiers.offset(dir, 1F))
                        .applyIf(Modifiers.offset(backFace.getOpposite(), .5F), !backfaceAligned)
                        .export(quadMap, null);
            }
        } else {
            float lenTop = (upsideDown ? 1F : 0F) + (backfaceAligned ? 0F : .5F);
            float lenBot = (upsideDown ? 0F : 1F) + (backfaceAligned ? 0F : .5F);
            QuadModifier.of(quad)
                    .apply(Modifiers.cut(top ? Direction.DOWN : Direction.UP, .5F))
                    .apply(Modifiers.cut(dir.getOpposite(), lenTop, lenBot))
                    .export(quadMap, quadDir);
        }
    }
}
