package io.github.xfacthd.framedblocks.common.data.component;

import io.github.xfacthd.framedblocks.api.util.registration.DeferredDataComponentType;
import io.github.xfacthd.framedblocks.api.util.text.I18nUtils;
import io.github.xfacthd.framedblocks.common.FBContent;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.common.tooltip.TooltipAppender;
import net.neoforged.neoforge.event.RegisterTooltipAppendersEvent;

import java.util.function.Consumer;

public final class TooltipAppenders {
    public static final String TANK_CONTENTS = I18nUtils.translationKey("desc", "block.fluid_tank.contents");
    public static final Component EMPTY_FLUID = I18nUtils.translate("desc", "block.fluid_tank.contents.empty").withStyle(ChatFormatting.ITALIC);

    public static void onRegisterTooltipAppenders(RegisterTooltipAppendersEvent event) {
        appender(event, FBContent.DC_TYPE_TANK_CONTENTS, ((value, _, appender, _, _) -> {
            Component name = EMPTY_FLUID;
            if (!value.isEmpty()) {
                name = value.getFluid().getFluidType().getDescription().copy().withStyle(ChatFormatting.WHITE);
            }
            appender.accept(Component.translatable(TANK_CONTENTS, name).withStyle(ChatFormatting.GOLD));
        }));
    }

    private static <T> void appender(RegisterTooltipAppendersEvent event, DeferredDataComponentType<T> type, ComponentTooltipAppender<T> appender) {
        event.registerComponentAppenderBeforeAll(type, TooltipAppender.createComponentAppender(type.value(), value ->
                (ctx, consumer, flag, components) -> appender.addToTooltip(value, ctx, consumer, flag, components)
        ));
    }

    private interface ComponentTooltipAppender<T> {
        void addToTooltip(T value, Item.TooltipContext context, Consumer<Component> appender, TooltipFlag flag, DataComponentGetter components);
    }

    private TooltipAppenders() { }
}
