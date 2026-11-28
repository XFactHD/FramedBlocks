package io.github.xfacthd.framedblocks.client.render.outline;

import com.google.common.base.Preconditions;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.xfacthd.framedblocks.api.render.outline.OutlineRenderer;
import org.joml.Vector3f;

record LineDrawerImpl(PoseStack.Pose pose, VertexConsumer buffer, int lineColor, float lineWidth, Vector3f normal) implements OutlineRenderer.LineDrawer {
    private static final int LINE_STRIDE = 6;
    private static final String STRIDE_ERROR = "Packed vertex array size must be multiple of " + LINE_STRIDE;

    LineDrawerImpl(PoseStack.Pose pose, VertexConsumer buffer, int lineColor, float lineWidth) {
        this(pose, buffer, lineColor, lineWidth, new Vector3f());
    }

    @Override
    public void drawLine(float x1, float y1, float z1, float x2, float y2, float z2) {
        normal.set(x2 - x1, y2 - y1, z2 - z1).normalize();

        buffer.addVertex(pose, x1, y1, z1).setColor(lineColor).setNormal(pose, normal).setLineWidth(lineWidth);
        buffer.addVertex(pose, x2, y2, z2).setColor(lineColor).setNormal(pose, normal).setLineWidth(lineWidth);
    }

    @Override
    public void drawLines(float[] vertices) {
        Preconditions.checkArgument(vertices.length % LINE_STRIDE == 0, STRIDE_ERROR);

        for (int i = 0; i < vertices.length; i += LINE_STRIDE) {
            drawLine(vertices[i], vertices[i + 1], vertices[i + 2], vertices[i + 3], vertices[i + 4], vertices[i + 5]);
        }
    }
}
