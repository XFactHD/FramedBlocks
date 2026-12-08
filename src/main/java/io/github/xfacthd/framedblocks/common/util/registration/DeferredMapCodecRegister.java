package io.github.xfacthd.framedblocks.common.util.registration;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class DeferredMapCodecRegister<B> extends DeferredRegister<MapCodec<? extends B>> {
    private DeferredMapCodecRegister(ResourceKey<? extends Registry<MapCodec<? extends B>>> registryKey, String namespace) {
        super(registryKey, namespace);
    }

    public <I extends B> void register(String name, MapCodec<I> codec) {
        register(name, () -> codec);
    }

    public static <T> DeferredMapCodecRegister<T> createMapCodecs(ResourceKey<Registry<MapCodec<? extends T>>> key, String namespace) {
        return new DeferredMapCodecRegister<>(key, namespace);
    }
}
