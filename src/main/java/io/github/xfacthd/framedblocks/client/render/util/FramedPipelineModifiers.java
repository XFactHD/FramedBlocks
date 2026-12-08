package io.github.xfacthd.framedblocks.client.render.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import io.github.xfacthd.framedblocks.api.util.Utils;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.pipeline.PipelineModifier;

public final class FramedPipelineModifiers {
    private static final RenderPipeline ENTITY_SOLID = RenderPipelines.entity(new RenderPipelines.EntityParameters(EntityRenderPipelineVariant.SOLID, null));

    public static final class ForceEntitySolid implements PipelineModifier {
        @Override
        public RenderPipeline apply(RenderPipeline pipeline, Identifier name) {
            if (pipeline == ENTITY_SOLID) {
                return pipeline.toBuilder()
                        .withLocation(name)
                        .withFragmentShader(Utils.id("core/entity_forced_solid"))
                        .build();
            }
            return pipeline;
        }
    }

    private FramedPipelineModifiers() { }
}
