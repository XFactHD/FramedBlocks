package io.github.xfacthd.framedblocks.common.data;

import io.github.xfacthd.framedblocks.api.util.text.I18nUtils;
import io.github.xfacthd.framedblocks.api.util.text.ValuePrinter;
import io.github.xfacthd.framedblocks.common.data.property.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.RailShape;

public final class PropertyHolder {
    public static final EnumProperty<SlopeType> SLOPE_TYPE = EnumProperty.create("type", SlopeType.class);
    public static final EnumProperty<CornerType> CORNER_TYPE = EnumProperty.create("type", CornerType.class);
    public static final EnumProperty<StairsType> STAIRS_TYPE = EnumProperty.create("type", StairsType.class);
    public static final EnumProperty<ChestState> CHEST_STATE = EnumProperty.create("state", ChestState.class);
    public static final EnumProperty<RailShape> ASCENDING_RAIL_SHAPE = EnumProperty.create("shape", RailShape.class, RailShape::isSlope);
    public static final EnumProperty<NullableDirection> NULLABLE_FACE = EnumProperty.create("face", NullableDirection.class);
    public static final EnumProperty<LatchType> LATCH_TYPE = EnumProperty.create("latch", LatchType.class);
    public static final EnumProperty<HorizontalRotation> ROTATION = EnumProperty.create("rotation", HorizontalRotation.class);
    public static final EnumProperty<DirectionAxis> FACING_AXIS = EnumProperty.create("facing_axis", DirectionAxis.class);
    public static final EnumProperty<CompoundDirection> FACING_DIR = EnumProperty.create("facing_dir", CompoundDirection.class);
    public static final EnumProperty<ChainType> CHAIN_TYPE = EnumProperty.create("chain", ChainType.class);
    public static final EnumProperty<CornerTubeOrientation> CORNER_TYPE_ORIENTATION = EnumProperty.create("orientation", CornerTubeOrientation.class);
    public static final EnumProperty<PillarConnection> PILLAR_CONNECTION = EnumProperty.create("pillar", PillarConnection.class);

    public static final BooleanProperty RIGHT = BooleanProperty.create("right");
    public static final BooleanProperty UPSIDE_DOWN = BooleanProperty.create("upside_down");
    public static final BooleanProperty FRONT = BooleanProperty.create("front");
    public static final BooleanProperty HANGING = BooleanProperty.create("hanging");
    public static final BooleanProperty LEATHER = BooleanProperty.create("leather");
    public static final BooleanProperty MAP_FRAME = BooleanProperty.create("map_frame");
    public static final BooleanProperty ROTATE_SPLIT_LINE = BooleanProperty.create("rot_split_line");
    public static final BooleanProperty ACTIVE = BooleanProperty.create("active");
    public static final BooleanProperty SECOND = BooleanProperty.create("second");
    public static final BooleanProperty ALT = BooleanProperty.create("alt");
    public static final BooleanProperty REINFORCED = BooleanProperty.create("reinforced");
    public static final BooleanProperty SOLID_BG = BooleanProperty.create("solid_bg");
    public static final BooleanProperty ALT_TYPE = BooleanProperty.create("alt_type");
    public static final BooleanProperty SAW_ENCODER = BooleanProperty.create("saw_encoder");
    public static final BooleanProperty THICK = BooleanProperty.create("thick");
    public static final BooleanProperty ROTATE_TEXTURE = BooleanProperty.create("rotate_texture");
    public static final BooleanProperty OFFSET = BooleanProperty.create("offset");

    public static final IntegerProperty SOLID_FACES = IntegerProperty.create("solid_faces", 0b00000000, 0b00111111);
    public static final IntegerProperty FACES = IntegerProperty.create("faces", 1, (1 << 6) - 1);

    public static final class Labels {
        public static final String RIGHT = I18nUtils.translationKey("label", "state_cycling.property.right");

        private Labels() { }
    }

    public static final class Printers {
        public static final Component VALUE_REAR = I18nUtils.translate("value", "state_cycling.property.front.rear");
        public static final Component VALUE_FRONT = I18nUtils.translate("value", "state_cycling.property.front.front");
        public static final ValuePrinter<Boolean> FRONT_PRINTER = ValuePrinter.of(front -> front ? VALUE_FRONT : VALUE_REAR);

        private Printers() { }
    }

    private PropertyHolder() { }
}
