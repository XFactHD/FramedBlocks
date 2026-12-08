package io.github.xfacthd.framedblocks.client.data;

import io.github.xfacthd.framedblocks.api.model.item.ItemModelDataProvider;
import io.github.xfacthd.framedblocks.api.model.item.block.BlockItemModelProvider;
import io.github.xfacthd.framedblocks.api.render.debug.BlockDebugRenderer;
import io.github.xfacthd.framedblocks.api.screen.overlay.BlockInteractOverlay;
import io.github.xfacthd.framedblocks.api.util.FramedConstants;
import io.github.xfacthd.framedblocks.api.util.Utils;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.client.registries.NewClientRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

import java.util.function.Consumer;

public final class FramedClientRegistries {
    public static final Registry<BlockItemModelProvider> BLOCK_ITEM_MODEL_PROVIDERS = create(
            FramedConstants.ClientRegistries.BLOCK_ITEM_MODEL_PROVIDERS,
            builder -> builder.defaultKey(Utils.id("default"))
    );
    public static final Registry<ItemModelDataProvider> ITEM_MODEL_DATA_PROVIDERS = create(
            FramedConstants.ClientRegistries.ITEM_MODEL_DATA_PROVIDERS,
            builder -> builder.defaultKey(Utils.id("default"))
    );
    public static final Registry<BlockInteractOverlay> BLOCK_INTERACT_OVERLAYS = create(FramedConstants.ClientRegistries.BLOCK_INTERACT_OVERLAYS);
    public static final Registry<BlockDebugRenderer<?>> BLOCK_DEBUG_RENDERERS = create(FramedConstants.ClientRegistries.BLOCK_DEBUG_RENDERERS);

    private static <T> Registry<T> create(ResourceKey<Registry<T>> key) {
        return create(key, _ -> {});
    }

    private static <T> Registry<T> create(ResourceKey<Registry<T>> key, Consumer<RegistryBuilder<T>> consumer) {
        RegistryBuilder<T> builder = new RegistryBuilder<>(key);
        consumer.accept(builder);
        return builder.create();
    }

    public static void onRegisterNewRegistries(NewClientRegistryEvent event) {
        event.register(BLOCK_ITEM_MODEL_PROVIDERS);
        event.register(ITEM_MODEL_DATA_PROVIDERS);
        event.register(BLOCK_INTERACT_OVERLAYS);
        event.register(BLOCK_DEBUG_RENDERERS);
    }

    private FramedClientRegistries() { }
}
