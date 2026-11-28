package io.github.xfacthd.framedblocks.client.render.outline;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.xfacthd.framedblocks.api.render.outline.OutlineRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.CustomFeatureRenderer;
import net.minecraft.client.renderer.feature.submit.SubmitNode;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.neoforged.neoforge.client.submit.RenderPhaseKey;

import java.util.function.Consumer;

public interface LineRenderer extends Consumer<OutlineRenderer.LineDrawer> {
    static void submit(SubmitNodeCollector collector, PoseStack poseStack, RenderType renderType, int color, float lineWidth, RenderPhaseKey<SubmitNode> phase, LineRenderer renderer) {
        SubmitNodeCollector.CustomGeometryRenderer customRenderer = (pose, buffer) -> renderer.accept(new LineDrawerImpl(pose, buffer, color, lineWidth));
        collector.submitSpecial(phase, new CustomFeatureRenderer.Submit(poseStack.last().copy(), renderType, customRenderer));
    }
}
