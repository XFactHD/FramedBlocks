package io.github.xfacthd.framedblocks.client.render.debug;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.xfacthd.framedblocks.api.block.blockentity.IFramedBlockEntity;
import io.github.xfacthd.framedblocks.api.render.debug.BlockDebugRenderer;
import io.github.xfacthd.framedblocks.api.util.Utils;
import io.github.xfacthd.framedblocks.client.data.FramedClientRegistries;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.common.NeoForge;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class FramedBlockDebugRenderer {
    private static final ContextKey<DebugRenderState> DATA_KEY = new ContextKey<>(Utils.id("debug_renderers"));

    @SuppressWarnings("unchecked")
    private static void onExtractRenderState(ExtractLevelRenderStateEvent event) {
        HitResult hit = Minecraft.getInstance().hitResult;
        if (!(hit instanceof BlockHitResult blockHit) || blockHit.getType() == HitResult.Type.MISS) {
            return;
        }

        ClientLevel level = Objects.requireNonNull(Minecraft.getInstance().level);
        BlockPos pos = blockHit.getBlockPos();
        if (!(level.getBlockEntity(pos) instanceof IFramedBlockEntity be)) {
            return;
        }

        LevelRenderState renderState = event.getRenderState();
        float partialTick = event.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        List<BlockDebugRenderer<?>> renderers = new ArrayList<>(FramedClientRegistries.BLOCK_DEBUG_RENDERERS.size());
        for (BlockDebugRenderer<?> renderer : FramedClientRegistries.BLOCK_DEBUG_RENDERERS) {
            if (renderer.isEnabled() && renderer.isValidFor(be)) {
                ((BlockDebugRenderer<IFramedBlockEntity>) renderer).extract(be, blockHit, partialTick, renderState);
                renderers.add(renderer);
            }
        }
        renderState.setRenderData(DATA_KEY, new DebugRenderState(pos, renderers));
    }

    private static void onSubmitCustomGeometry(SubmitCustomGeometryEvent event) {
        LevelRenderState levelRenderState = event.getLevelRenderState();
        DebugRenderState renderState = levelRenderState.getRenderData(DATA_KEY);
        if (renderState == null) {
            return;
        }

        PoseStack poseStack = event.getPoseStack();

        Vec3 offset = Vec3.atLowerCornerOf(renderState.pos).subtract(levelRenderState.cameraRenderState.pos);
        poseStack.pushPose();
        poseStack.translate(offset.x, offset.y, offset.z);

        SubmitNodeCollector submitNodeCollector = event.getSubmitNodeCollector();
        for (BlockDebugRenderer<?> renderer : renderState.renderers) {
            poseStack.pushPose();
            renderer.submit(levelRenderState, poseStack, submitNodeCollector);
            poseStack.popPose();
        }
        poseStack.popPose();
    }

    public static void init() {
        if (Utils.PRODUCTION) {
            return;
        }

        NeoForge.EVENT_BUS.addListener(FramedBlockDebugRenderer::onExtractRenderState);
        NeoForge.EVENT_BUS.addListener(FramedBlockDebugRenderer::onSubmitCustomGeometry);
    }

    private record DebugRenderState(BlockPos pos, List<BlockDebugRenderer<?>> renderers) { }

    private FramedBlockDebugRenderer() { }
}
