package io.github.xfacthd.framedblocks.client.screen.pip;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import io.github.xfacthd.framedblocks.api.block.IFramedDoubleBlock;
import io.github.xfacthd.framedblocks.api.block.blockentity.IFramedBlockEntity;
import io.github.xfacthd.framedblocks.api.block.doubleblock.DoubleBlockParts;
import io.github.xfacthd.framedblocks.api.model.block.FramedBlockDisplayContext;
import io.github.xfacthd.framedblocks.api.model.data.AbstractFramedBlockData;
import io.github.xfacthd.framedblocks.api.model.data.FramedBlockData;
import io.github.xfacthd.framedblocks.api.util.ClientUtils;
import io.github.xfacthd.framedblocks.client.FBClientContent;
import io.github.xfacthd.framedblocks.client.model.block.AdvancedBlockModelRenderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.model.data.ModelData;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class BlockPictureInPictureRenderer extends PictureInPictureRenderer<BlockPictureInPictureRenderer.RenderState> {
    private RenderConfig lastConfig = RenderConfig.DEFAULT;
    @Nullable
    private BlockState lastBlockState;
    private BlockPos lastBlockPos = BlockPos.ZERO;
    private AbstractFramedBlockData lastBlockData = FramedBlockData.EMPTY;

    @Override
    protected void renderToTexture(RenderState renderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector) {
        RenderConfig config = renderState.config;
        config.poseTransform.accept(poseStack);

        Minecraft.getInstance().gameRenderer.lighting().setupFor(config.lighting);
        for (AdvancedBlockModelRenderState model : renderState.modelRenderStates) {
            model.submitMultiLayer(poseStack, submitNodeCollector, LightCoordsUtil.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 0);
        }

        lastConfig = config;
        lastBlockState = renderState.state;
        lastBlockPos = renderState.pos;
        lastBlockData = renderState.blockData;
    }

    @Override
    public void prepare(RenderState renderState, GuiRenderState guiRenderState, FeatureRenderDispatcher featureRenderDispatcher, int guiScale) {
        RenderSystem.pushPipelineModifier(FBClientContent.PIPELINE_MODIFIER_FORCE_ENTITY_SOLID);
        super.prepare(renderState, guiRenderState, featureRenderDispatcher, guiScale);
        RenderSystem.popPipelineModifier();
    }

    @Override
    protected boolean textureIsReadyToBlit(RenderState renderState) {
        for (AdvancedBlockModelRenderState model : renderState.modelRenderStates) {
            if (model.isAnimated()) {
                return false;
            }
        }
        if (lastConfig != renderState.config) {
            return false;
        }
        if (lastBlockState != renderState.state) {
            return false;
        }
        if (!lastBlockPos.equals(renderState.pos)) {
            return false;
        }
        return lastBlockData.equals(renderState.blockData);
    }

    @Override
    protected float getTranslateY(int height, int guiScale) {
        return height / 2F;
    }

    @Override
    protected String getTextureLabel() {
        return "framedblocks block-in-ui";
    }

    @Override
    public Class<RenderState> getRenderStateClass() {
        return RenderState.class;
    }

    public record RenderState(
            List<AdvancedBlockModelRenderState> modelRenderStates,
            BlockState state,
            BlockPos pos,
            AbstractFramedBlockData blockData,
            RenderConfig config,
            int x0,
            int y0,
            int x1,
            int y1,
            float scale,
            @Nullable ScreenRectangle scissorArea,
            @Nullable ScreenRectangle bounds
    ) implements PictureInPictureRenderState {
        public static RenderState create(
                IFramedBlockEntity be,
                RenderConfig transform,
                int x0,
                int y0,
                int x1,
                int y1,
                float scale,
                @Nullable ScreenRectangle scissorArea
        ) {
            return create(be, be.getBlockState(), transform, x0, y0, x1, y1, scale, scissorArea);
        }

        public static RenderState create(
                IFramedBlockEntity be,
                BlockState state,
                RenderConfig config,
                int x0,
                int y0,
                int x1,
                int y1,
                float scale,
                @Nullable ScreenRectangle scissorArea
        ) {
            ModelData modelData = config.useModelData ? be.getModelData(false, state) : ModelData.EMPTY;
            BlockAndTintGetter level = ClientUtils.asTintGetter(be.getLevel());
            return new RenderState(
                    extractModelRenderStates(level, be.getBlockPos(), state, modelData),
                    state,
                    be.getBlockPos(),
                    Objects.requireNonNullElse(modelData.get(AbstractFramedBlockData.PROPERTY), FramedBlockData.EMPTY),
                    config,
                    x0,
                    y0,
                    x1,
                    y1,
                    scale,
                    scissorArea,
                    PictureInPictureRenderState.getBounds(x0, y0, x1, y1, scissorArea)
            );
        }

        private static List<AdvancedBlockModelRenderState> extractModelRenderStates(BlockAndTintGetter level, BlockPos pos, BlockState state, ModelData modelData) {
            BlockDisplayContext context = new FramedBlockDisplayContext(level, pos, state, modelData);
            if (state.getBlock() instanceof IFramedDoubleBlock doubleBlock) {
                DoubleBlockParts parts = doubleBlock.getCache(state).getParts();
                return List.of(extractModelRenderState(parts.stateOne(), context), extractModelRenderState(parts.stateTwo(), context));
            } else {
                return List.of(extractModelRenderState(state, context));
            }
        }

        private static AdvancedBlockModelRenderState extractModelRenderState(BlockState state, BlockDisplayContext context) {
            AdvancedBlockModelRenderState modelRenderState = new AdvancedBlockModelRenderState();
            Minecraft.getInstance().getBlockModelResolver().update(modelRenderState, state, context);
            return modelRenderState;
        }
    }

    public record RenderConfig(Consumer<PoseStack> poseTransform, Lighting.Entry lighting, boolean useModelData) {
        public static final RenderConfig DEFAULT = new RenderConfig(_ -> {}, Lighting.Entry.ITEMS_3D, true);

        @Override
        public boolean equals(@Nullable Object obj) {
            return obj == this;
        }

        @Override
        public int hashCode() {
            return System.identityHashCode(this);
        }
    }
}
