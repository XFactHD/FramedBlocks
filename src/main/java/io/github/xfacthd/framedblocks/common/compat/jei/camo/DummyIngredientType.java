package io.github.xfacthd.framedblocks.common.compat.jei.camo;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.Locale;

public enum DummyIngredientType implements StringRepresentable {
    EMPTY,
    CAMO_EXAMPLES,
    EMPTY_FRAMES,
    EMPTY_DOUBLE_FRAMES,
    ;

    public static final Codec<DummyIngredientType> CODEC = StringRepresentable.fromEnum(DummyIngredientType::values);
    public static final StreamCodec<ByteBuf, DummyIngredientType> STREAM_CODEC = ByteBufCodecs.enumCodec(DummyIngredientType.class, DummyIngredientType::ordinal);

    private final String name = toString().toLowerCase(Locale.ROOT);

    public Ingredient toIngredient() {
        return new JeiCamoApplicationDummyIngredient(this).toVanilla();
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
