package io.github.xfacthd.framedblocks.client.render.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import io.github.xfacthd.framedblocks.api.util.Utils;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import org.jspecify.annotations.Nullable;

public final class FramedRenderPipelines {
    private static final Identifier DEBUG_QUADS_DEPTH_ID = Utils.id("debug_quads_depth");
    public static final RenderPipeline ENTITY_SOLID_NO_SHADE = RenderPipelines.entity(new RenderPipelines.EntityParameters(new EntityRenderPipelineVariant(
            "framedblocks_solid_no_shade",
            ColorTargetState.DEFAULT,
            DepthStencilState.DEFAULT,
            EntityRenderPipelineVariant.Lighting.NONE,
            false,
            true,
            false,
            true,
            false,
            false,
            false,
            false,
            false
    ), null));
    public static final RenderPipeline ENTITY_CUTOUT_CULL_NO_SHADE = RenderPipelines.entity(new RenderPipelines.EntityParameters(new EntityRenderPipelineVariant(
            "framedblocks_cutout_no_shade",
            ColorTargetState.DEFAULT,
            DepthStencilState.DEFAULT,
            EntityRenderPipelineVariant.Lighting.NONE,
            false,
            true,
            true,
            false,
            false,
            false,
            false,
            false,
            false
    ), null));

    public static RenderPipeline debugQuadsDepth(@Nullable OitStage oitStage) {
        return RenderPipelines.dynamicPipeline(
                oitStage,
                DEBUG_QUADS_DEPTH_ID,
                parameters -> {
                    RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
                            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
                            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
                            .withFragmentShader("core/position_color")
                            .withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
                            .withCull(false)
                            .withVertexShader("core/position_color")
                            .withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
                            .withPrimitiveTopology(PrimitiveTopology.QUADS);
                    return RenderPipelines.finishDynamicPipeline(
                            builder,
                            DEBUG_QUADS_DEPTH_ID,
                            true,
                            parameters,
                            nonOitBuilder -> nonOitBuilder.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                                    .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
                    );
                }
        );
    }

    public static void onRegisterRenderPipelines(RegisterRenderPipelinesEvent event) {
        event.registerStaticPipeline(ENTITY_SOLID_NO_SHADE, RenderPassLayouts.COLOR_DEPTH);
        event.registerStaticPipeline(ENTITY_CUTOUT_CULL_NO_SHADE, RenderPassLayouts.COLOR_DEPTH);
    }

    private FramedRenderPipelines() { }
}
