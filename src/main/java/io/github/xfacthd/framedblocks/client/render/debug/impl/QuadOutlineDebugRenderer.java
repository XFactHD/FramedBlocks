package io.github.xfacthd.framedblocks.client.render.debug.impl;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.xfacthd.framedblocks.api.block.blockentity.IFramedBlockEntity;
import io.github.xfacthd.framedblocks.api.model.util.ModelUtils;
import io.github.xfacthd.framedblocks.api.render.debug.BlockDebugRenderer;
import io.github.xfacthd.framedblocks.api.render.fakelevel.FreestandingBlockRenderFakeLevel;
import io.github.xfacthd.framedblocks.api.util.Utils;
import io.github.xfacthd.framedblocks.client.render.outline.LineRenderer;
import io.github.xfacthd.framedblocks.common.config.DevToolsConfig;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.feature.submit.SubmitNode;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.CommonColors;
import net.minecraft.util.RandomSource;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.client.submit.RenderPhaseKey;
import net.neoforged.neoforge.client.submit.RenderPhaseKeys;
import net.neoforged.neoforge.model.data.ModelData;
import org.joml.Vector3fc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public final class QuadOutlineDebugRenderer implements BlockDebugRenderer<IFramedBlockEntity> {
    private static final Direction[] DIRECTIONS = Arrays.copyOf(Direction.values(), 7);
    private static final RandomSource RANDOM = RandomSource.create();
    private static final ContextKey<QuadOutlineRenderState> DATA_KEY = new ContextKey<>(Utils.id("quad_outline_debug_renderer"));

    @Override
    public void extract(IFramedBlockEntity be, BlockHitResult blockHit, float partialTick, LevelRenderState renderState) {
        BlockPos pos = be.getBlockPos();
        BlockState state = be.getBlockState();

        ModelData modelData = Objects.requireNonNull(be.getLevel()).getModelData(pos);
        BlockStateModel model = ModelUtils.getModel(state);
        boolean sneak = Objects.requireNonNull(Minecraft.getInstance().player).isShiftKeyDown();

        renderState.setRenderData(DATA_KEY, new QuadOutlineRenderState(state, pos, modelData, model, sneak));
    }

    @Override
    public void submit(LevelRenderState renderState, PoseStack poseStack, SubmitNodeCollector collector) {
        QuadOutlineRenderState renderData = renderState.getRenderData(DATA_KEY);
        if (renderData == null) {
            return;
        }

        List<BlockStateModelPart> srcParts = new ObjectArrayList<>();
        renderData.model.collectParts(renderData, renderData.blockPos, renderData.blockState, RANDOM, srcParts);
        List<Line> lines = new ArrayList<>();
        for (BlockStateModelPart part : srcParts) {
            for (Direction side : DIRECTIONS) {
                for (BakedQuad quad : part.getQuads(side)) {
                    for (int i = 0; i < 4; i++) {
                        Vector3fc vertOne = quad.position(i);
                        Vector3fc vertTwo = quad.position((i + 1) % 4);
                        if (!vertOne.equals(vertTwo)) {
                            lines.add(new Line(vertOne, vertTwo));
                        }
                    }
                }
            }
        }
        if (!lines.isEmpty()) {
            float lineWidth = Minecraft.getInstance().getWindow().getAppropriateLineWidth();
            RenderPhaseKey<SubmitNode> phase = renderData.sneak ? RenderPhaseKeys.ALWAYS_ON_TOP : RenderPhaseKeys.SOLID;
            LineRenderer.submit(collector, poseStack, RenderTypes.lines(), CommonColors.BLACK, lineWidth, phase, drawer -> {
                for (Line line : lines) {
                    drawer.drawLine(line.x1, line.y1, line.z1, line.x2, line.y2, line.z2);
                }
            });
        }
    }

    @Override
    public boolean isEnabled() {
        return DevToolsConfig.VIEW.isQuadOutlineDebugRendererEnabled();
    }

    @Override
    public boolean isValidFor(IFramedBlockEntity blockEntity) {
        return true;
    }

    private record QuadOutlineRenderState(
            BlockState blockState,
            BlockPos blockPos,
            ModelData modelData,
            BlockStateModel model,
            boolean sneak
    ) implements FreestandingBlockRenderFakeLevel { }

    private record Line(float x1, float y1, float z1, float x2, float y2, float z2) {
        Line(Vector3fc v1, Vector3fc v2) {
            this(v1.x(), v1.y(), v1.z(), v2.x(), v2.y(), v2.z());
        }
    }
}
