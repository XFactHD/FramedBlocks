package io.github.xfacthd.framedblocks.common.data.shapes.slopeslab;

import io.github.xfacthd.framedblocks.api.block.FramedProperties;
import io.github.xfacthd.framedblocks.api.shapes.ShapeCache;
import io.github.xfacthd.framedblocks.api.shapes.ShapeContainer;
import io.github.xfacthd.framedblocks.api.shapes.ShapeGenerator;
import io.github.xfacthd.framedblocks.api.shapes.ShapeUtils;
import io.github.xfacthd.framedblocks.common.block.slopeslab.SlopeSlabShape;
import io.github.xfacthd.framedblocks.common.data.PropertyHolder;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class SlopeSlabShapes implements ShapeGenerator {
    public static final ShapeCache<SlopeSlabShape> SHAPES = makeCache(() -> ShapeUtils.orUnoptimized(
            Block.box(0, 0, 0, 16, 4, 16),
            Block.box(0, 0, 0, 16, 8,  8)
    ));
    public static final ShapeCache<SlopeSlabShape> OCCLUSION_SHAPES = makeCache(() -> ShapeUtils.orUnoptimized(
            Block.box(0, 0, 0, 16,   .5, 16),
            Block.box(0, 0, 0, 16,    4, 15),
            Block.box(0, 0, 0, 16, 7.75,  8),
            Block.box(0, 6, 0, 16,    8, .5)
    ));

    @Override
    public ShapeContainer generatePrimary(List<BlockState> states) {
        return generate(states, SHAPES);
    }

    @Override
    public ShapeContainer generateOcclusion(List<BlockState> states) {
        return generate(states, OCCLUSION_SHAPES);
    }

    private static ShapeContainer generate(List<BlockState> states, ShapeCache<SlopeSlabShape> cache) {
        Map<BlockState, VoxelShape> map = new IdentityHashMap<>(states.size());

        int maskTop = 0b0100;
        int maskUpsideDown = 0b1000;
        VoxelShape[] shapes = new VoxelShape[16];
        ShapeUtils.makeHorizontalRotations(cache.get(SlopeSlabShape.BOTTOM_RIGHT_SIDE_UP), Direction.NORTH, shapes, 0);
        ShapeUtils.makeHorizontalRotations(cache.get(SlopeSlabShape.TOP_RIGHT_SIDE_UP), Direction.NORTH, shapes, maskTop);
        ShapeUtils.makeHorizontalRotations(cache.get(SlopeSlabShape.BOTTOM_UPSIDE_DOWN), Direction.NORTH, shapes, maskUpsideDown);
        ShapeUtils.makeHorizontalRotations(cache.get(SlopeSlabShape.TOP_UPSIDE_DOWN), Direction.NORTH, shapes, maskTop | maskUpsideDown);

        for (BlockState state : states) {
            Direction dir = state.getValue(FramedProperties.FACING_HOR);
            int top = state.getValue(FramedProperties.TOP) ? maskTop : 0;
            int upsideDown = state.getValue(PropertyHolder.UPSIDE_DOWN) ? maskUpsideDown : 0;
            int idx = dir.get2DDataValue() | top | upsideDown;
            map.put(state, shapes[idx]);
        }

        return ShapeContainer.of(map);
    }

    private static ShapeCache<SlopeSlabShape> makeCache(Supplier<VoxelShape> bottomShapeFactory) {
        return ShapeCache.createEnum(SlopeSlabShape.class, map -> {
            VoxelShape shapeBottom = bottomShapeFactory.get();
            map.put(SlopeSlabShape.BOTTOM_RIGHT_SIDE_UP, shapeBottom);
            map.put(SlopeSlabShape.TOP_RIGHT_SIDE_UP, shapeBottom.move(0, .5, 0));

            VoxelShape shapeTop = ShapeUtils.rotateShapeUnoptimizedAroundZ(Direction.UP, Direction.DOWN, shapeBottom);
            map.put(SlopeSlabShape.BOTTOM_UPSIDE_DOWN, shapeTop.move(0, -.5, 0));
            map.put(SlopeSlabShape.TOP_UPSIDE_DOWN, shapeTop);
        });
    }

    public record ShapeKey(boolean top, boolean topHalf) { }
}
