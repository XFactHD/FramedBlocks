package io.github.xfacthd.framedblocks.api.datagen.loot.objects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.xfacthd.framedblocks.api.camo.CamoContainer;
import io.github.xfacthd.framedblocks.api.camo.CamoList;
import io.github.xfacthd.framedblocks.api.camo.empty.EmptyCamoContainer;
import io.github.xfacthd.framedblocks.api.util.FramedConstants;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Optional;

/// Loot function splitting a single camo entry off of the camo list from the BE to drop camos split over the dropped
/// framed block items of blocks dropping as multiple items of a different type (i.e. Framed Double Slabs dropping as
/// two Framed Slabs, each holding one of the two camos).
public final class SplitCamoLootFunction extends LootItemConditionalFunction {
    public static final MapCodec<SplitCamoLootFunction> MAP_CODEC = RecordCodecBuilder.mapCodec(inst -> commonFields(inst).and(
            Codec.intRange(0, Integer.MAX_VALUE).fieldOf("camo_index").forGetter(func -> func.camoIndex)
    ).apply(inst, SplitCamoLootFunction::new));

    private final int camoIndex;

    private SplitCamoLootFunction(Optional<Holder<LootItemCondition>> condition, int camoIndex) {
        super(condition);
        this.camoIndex = camoIndex;
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext ctx) {
        CamoList camoList = stack.remove(FramedConstants.Objects.DC_TYPE_CAMO_LIST);
        if (camoList != null && !camoList.isEmpty()) {
            CamoContainer<?, ?> camo = camoList.getCamo(camoIndex);
            if (camo != EmptyCamoContainer.EMPTY) {
                stack.set(FramedConstants.Objects.DC_TYPE_CAMO_LIST, CamoList.of(camo));
            }
        }
        return stack;
    }

    @Override
    protected void validateCustom(ValidationContext context) { }

    @Override
    public MapCodec<SplitCamoLootFunction> codec() {
        return MAP_CODEC;
    }

    /// {@return a builder for a function splitting off the camo at the given index}
    ///
    /// @param camoIndex The camo index to split off
    public static SplitCamoLootFunction.Builder split(int camoIndex) {
        return new Builder(camoIndex);
    }

    /// Builder for split camo loot functions.
    public static final class Builder extends LootItemConditionalFunction.Builder<Builder> {
        private final int camoIndex;

        private Builder(int camoIndex) {
            this.camoIndex = camoIndex;
        }

        @Override
        protected Builder getThis() {
            return this;
        }

        @Override
        public LootItemFunction build() {
            return new SplitCamoLootFunction(getCondition(), camoIndex);
        }
    }
}
