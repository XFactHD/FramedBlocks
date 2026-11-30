package io.github.xfacthd.framedblocks.client.render.outline;

import com.google.common.base.Preconditions;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import io.github.xfacthd.framedblocks.api.block.FramedProperties;
import io.github.xfacthd.framedblocks.api.block.IBlockType;
import io.github.xfacthd.framedblocks.api.block.IFramedBlock;
import io.github.xfacthd.framedblocks.api.render.outline.OutlineRenderer;
import io.github.xfacthd.framedblocks.api.render.outline.RegisterOutlineRenderersEvent;
import io.github.xfacthd.framedblocks.common.config.ClientConfig;
import io.github.xfacthd.framedblocks.common.config.DevToolsConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.submit.SubmitNode;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.util.ARGB;
import net.minecraft.util.CommonColors;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.fml.ModLoader;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.submit.RenderPhaseKey;
import net.neoforged.neoforge.client.submit.RenderPhaseKeys;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class BlockOutlineRenderer {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final int DEFAULT_LINE_COLOR = ARGB.black(0x66);
    private static final Map<IBlockType, OutlineRenderer<?>> OUTLINE_RENDERERS = new IdentityHashMap<>();
    private static final Set<IBlockType> ERRORED_TYPES = new HashSet<>();

    public static void onRenderBlockHighlight(ExtractBlockOutlineRenderStateEvent event) {
        if (!ClientConfig.VIEW.isAdvancedBlockOutlinesEnabled() && !DevToolsConfig.VIEW.isOcclusionShapeDebugRenderingEnabled()) {
            return;
        }

        BlockHitResult result = event.getHitResult();
        ClientLevel level = Objects.requireNonNull(Minecraft.getInstance().level);
        BlockState state = level.getBlockState(result.getBlockPos());
        if (!(state.getBlock() instanceof IFramedBlock block)) {
            return;
        }

        if (DevToolsConfig.VIEW.isOcclusionShapeDebugRenderingEnabled()) {
            BlockState newState = state.trySetValue(FramedProperties.SOLID, true);
            event.getLevelRenderState().blockOutlineRenderState = new BlockOutlineRenderState(
                    result.getBlockPos(),
                    event.isInTranslucentPass(),
                    event.isHighContrast(),
                    newState.getOcclusionShape(),
                    List.of()
            );
            event.setCanceled(true);
            return;
        }

        IBlockType type = block.getBlockType();
        if (type.hasSpecialOutline()) {
            OutlineRenderer<Object> renderer = getRenderer(type);
            if (renderer == null) {
                if (ERRORED_TYPES.add(type)) {
                    LOGGER.error("IBlockType '{}' requests custom outline rendering but no OutlineRender was registered!", type.getName());
                }
                return;
            }

            Object data = renderer.extractOutlineData(state, level, result.getBlockPos());
            if (data == null) {
                return;
            }

            Vec3 offset = Vec3.atLowerCornerOf(result.getBlockPos()).subtract(event.getCamera().position());
            boolean highContrast = event.isHighContrast();
            event.addCustomRenderer((renderState, submitNodeCollector, poseStack, _) -> {
                poseStack.pushPose();
                poseStack.translate(offset.x + .5, offset.y + .5, offset.z + .5);
                renderer.rotateMatrix(poseStack, state);
                poseStack.translate(-.5, -.5, -.5);

                float lineWidth = Minecraft.getInstance().gameRenderer.gameRenderState().windowRenderState.appropriateLineWidth;
                boolean improvedTransparency = Minecraft.getInstance().gameRenderer.useImprovedTransparency();
                submitLineDraw(submitNodeCollector, poseStack, highContrast, renderState.isTranslucent(), lineWidth, improvedTransparency, drawer -> renderer.draw(state, data, drawer));

                poseStack.popPose();

                return true;
            });
        }
    }

    @SuppressWarnings("unchecked")
    private static @Nullable OutlineRenderer<Object> getRenderer(IBlockType type) {
        return (OutlineRenderer<Object>) OUTLINE_RENDERERS.get(type);
    }

    private static void submitLineDraw(SubmitNodeCollector submitNodeCollector, PoseStack poseStack, boolean highContrast, boolean translucent, float lineWidth, boolean improvedTransparency, LineRenderer renderer) {
        if (highContrast) {
            LineRenderer.submit(submitNodeCollector, poseStack, RenderTypes.secondaryBlockOutline(), CommonColors.BLACK, 7F, RenderPhaseKeys.SOLID, renderer);
            LineRenderer.submit(submitNodeCollector, poseStack, RenderTypes.linesDepthBias(), CommonColors.HIGH_CONTRAST_DIAMOND, lineWidth, RenderPhaseKeys.SOLID, renderer);
        } else {
            RenderPhaseKey<SubmitNode> phase = translucent ? RenderPhaseKeys.AFTER_TERRAIN : RenderPhaseKeys.SHAPE_OUTLINES;
            RenderType renderType = improvedTransparency ? RenderTypes.linesTranslucentNoDepthWrite() : RenderTypes.linesTranslucent();
            LineRenderer.submit(submitNodeCollector, poseStack, renderType, DEFAULT_LINE_COLOR, lineWidth, phase, renderer);
        }
    }

    public static void init() {
        ModLoader.postEvent(new RegisterOutlineRenderersEvent((type, renderer) -> {
            Preconditions.checkArgument(type.hasSpecialOutline(), "IBlockType %s returns false from IBlockType#hasSpecialOutline()", type);
            OUTLINE_RENDERERS.put(type, renderer);
        }));
    }

    public static boolean hasOutlineRenderer(IBlockType type) {
        return OUTLINE_RENDERERS.containsKey(type);
    }

    private BlockOutlineRenderer() { }
}
