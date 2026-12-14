package io.github.xfacthd.framedblocks.common.data.shapes;

import io.github.xfacthd.framedblocks.api.block.FramedProperties;
import io.github.xfacthd.framedblocks.api.shapes.CommonShapes;
import io.github.xfacthd.framedblocks.api.shapes.ShapeGenerator;
import io.github.xfacthd.framedblocks.common.data.PropertyHolder;

public final class MoreCommonShapes {
    public static final ShapeGenerator FRONT_INV_PANEL_GENERATOR = CommonShapes.createPanelGenerator(FramedProperties.FACING_HOR, PropertyHolder.FRONT);

    private MoreCommonShapes() { }
}
