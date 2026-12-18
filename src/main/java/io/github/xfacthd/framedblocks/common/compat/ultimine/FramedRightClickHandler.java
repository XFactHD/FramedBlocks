package io.github.xfacthd.framedblocks.common.compat.ultimine;

import dev.ftb.mods.ftbultimine.api.rightclick.RightClickHandler;
import dev.ftb.mods.ftbultimine.api.shape.ShapeContext;
import io.github.xfacthd.framedblocks.api.block.IFramedBlock;
import io.github.xfacthd.framedblocks.api.block.IFramedDoubleBlock;
import io.github.xfacthd.framedblocks.api.block.blockentity.FrameModifier;
import io.github.xfacthd.framedblocks.api.block.blockentity.IFramedBlockEntity;
import io.github.xfacthd.framedblocks.api.block.cache.DoubleBlockStateCache;
import io.github.xfacthd.framedblocks.api.block.doubleblock.CamoGetter;
import io.github.xfacthd.framedblocks.api.camo.applicator.CamoApplicator;
import io.github.xfacthd.framedblocks.api.util.DirUtils;
import io.github.xfacthd.framedblocks.common.FBContent;
import io.github.xfacthd.framedblocks.common.data.camo.CamoContainerFactories;
import io.github.xfacthd.framedblocks.common.data.component.PaintRollerContents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Collection;

final class FramedRightClickHandler implements RightClickHandler {
    @Override
    public int handleRightClickBlock(ShapeContext context, InteractionHand hand, Collection<BlockPos> positions) {
        ItemStack stack = context.player().getItemInHand(hand);
        if (stack.isEmpty() || !(context.origState().getBlock() instanceof IFramedBlock)) {
            return 0;
        }

        if (stack.is(FBContent.ITEM_PAINT_ROLLER)) {
            boolean apply = PaintRollerContents.get(stack).hasOverlay();
            return tryApplyToBlocks(context, hand, positions, false, (be, _) -> be.hasOverlay() != apply);
        }
        FrameModifier modifier = FrameModifier.findMatching(stack);
        if (modifier != null) {
            return tryApplyToBlocks(context, hand, positions, false, (be, _) -> !modifier.isActive(be));
        }

        boolean applicator;
        boolean remover;
        if (stack.getCapability(CamoApplicator.CAPABILITY) != null) {
            applicator = true;
            remover = false;
        } else {
            applicator = CamoContainerFactories.isCamoApplicator(stack);
            remover = CamoContainerFactories.isCamoRemover(stack);
        }
        if ((!applicator && !remover) || isMultiCamoFace(context.origState(), context.face())) {
            return 0;
        }

        boolean applyCamo;
        if (applicator ^ remover) {
            applyCamo = applicator;
        } else if (context.player().level().getBlockEntity(context.origPos()) instanceof IFramedBlockEntity origBlockEntity) {
            applyCamo = origBlockEntity.getCamo(context.face(), null).isEmpty();
        } else {
            return 0;
        }
        return tryApplyToBlocks(context, hand, positions, true, (be, face) -> be.getCamo(face, null).isEmpty() == applyCamo);
    }

    private static int tryApplyToBlocks(ShapeContext context, InteractionHand hand, Collection<BlockPos> positions, boolean camo, ApplicationPredicate predicate) {
        Player player = context.player();
        Level level = player.level();
        Direction face = context.face();

        int modified = 0;
        for (BlockPos pos : positions) {
            BlockState state = level.getBlockState(pos);
            if (!(state.getBlock() instanceof IFramedBlock)) {
                continue;
            }
            if (camo && isMultiCamoFace(state, face)) {
                continue;
            }
            if (!(level.getBlockEntity(pos) instanceof IFramedBlockEntity be) || !predicate.test(be, face)) {
                continue;
            }
            Vec3 hitPos = camo ? computeFaceCenter(state, level, pos, face) : Vec3.atCenterOf(pos);
            if (be.handleInteraction(player, hand, new BlockHitResult(hitPos, face, pos, false)).consumesAction()) {
                modified++;
            }
        }
        return modified;
    }

    private static boolean isMultiCamoFace(BlockState state, Direction side) {
        if (!(state.getBlock() instanceof IFramedDoubleBlock block)) {
            return false;
        }

        DoubleBlockStateCache cache = block.getCache(state);
        return cache.getCamoGetter(side, null) == CamoGetter.NONE;
    }

    private static Vec3 computeFaceCenter(BlockState state, Level level, BlockPos pos, Direction face) {
        VoxelShape shape = state.getShape(level, pos);
        Direction.Axis axis = face.getAxis();
        double x = 0;
        double y = 0;
        double z = 0;

        double depth = DirUtils.isPositive(face) ? shape.max(axis) : shape.min(axis);
        switch (axis) {
            case X -> x = depth;
            case Y -> y = depth;
            case Z -> z = depth;
        }

        for (Direction.Axis perpAxis : DirUtils.getPerpendicularAxes(axis)) {
            double min = shape.min(perpAxis);
            double center = (shape.max(perpAxis) - min) / 2D + min;
            switch (perpAxis) {
                case X -> x = center;
                case Y -> y = center;
                case Z -> z = center;
            }
        }
        return new Vec3(pos.getX() + x, pos.getY() + y, pos.getZ() + z);
    }

    @FunctionalInterface
    private interface ApplicationPredicate {
        boolean test(IFramedBlockEntity be, Direction face);
    }
}
