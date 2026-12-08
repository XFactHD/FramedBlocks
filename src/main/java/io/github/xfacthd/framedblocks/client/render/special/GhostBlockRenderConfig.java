package io.github.xfacthd.framedblocks.client.render.special;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.textures.AddressMode;
import com.mojang.renderpearl.api.textures.FilterMode;
import io.github.xfacthd.framedblocks.api.util.ClientUtils;
import io.github.xfacthd.framedblocks.common.config.ClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.BlockRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.ItemRenderPipelineVariant;
import org.jspecify.annotations.Nullable;

abstract sealed class GhostBlockRenderConfig {
    private static final GhostBlockRenderConfig DEFAULT = new Default();
    private static final GhostBlockRenderConfig FALLBACK = new Fallback();

    static GhostBlockRenderConfig get() {
        return ClientConfig.VIEW.isAlternatePlacementPreviewRendererEnabled() ? FALLBACK : DEFAULT;
    }

    void setupSamplers(FeatureFrameContext context, RenderPass renderPass) {
        renderPass.setUniform(
                "Sampler0",
                context.textureManager().getTexture(ClientUtils.BLOCK_ATLAS).textureView(),
                RenderSystem.getSamplerCache().getSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.NEAREST, true)
        );
        renderPass.setUniform(
                "Sampler2",
                context.lightmap(),
                RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
        );
    }

    abstract RenderPipeline getPipeline(@Nullable OitStage oitStage);

    private static final class Default extends GhostBlockRenderConfig {
        @Override
        RenderPipeline getPipeline(@Nullable OitStage oitStage) {
            return RenderPipelines.block(new RenderPipelines.BlockParameters(BlockRenderPipelineVariant.TRANSLUCENT, oitStage));
        }
    }

    private static final class Fallback extends GhostBlockRenderConfig {
        @Override
        void setupSamplers(FeatureFrameContext context, RenderPass renderPass) {
            super.setupSamplers(context, renderPass);
            renderPass.setUniform(
                    "Sampler1",
                    Minecraft.getInstance().gameRenderer.overlayTexture().getTextureView(),
                    RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
        }

        @Override
        RenderPipeline getPipeline(@Nullable OitStage oitStage) {
            return RenderPipelines.item(new RenderPipelines.ItemParameters(ItemRenderPipelineVariant.TRANSLUCENT, oitStage));
        }
    }
}
