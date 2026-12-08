package io.github.xfacthd.framedblocks.common.datagen.providers.registry;

import io.github.xfacthd.framedblocks.api.datamaps.SoundEventGroup;
import io.github.xfacthd.framedblocks.api.util.sound.SoundEventType;
import io.github.xfacthd.framedblocks.common.data.DataMapsSetup;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.data.DataMapProvider;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public final class FramedDataMapProvider extends DataMapProvider {
    public FramedDataMapProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        SoundEventGroup stoneLikeStep = new SoundEventGroup(SoundEventType.STEP, "stone_like");
        SoundEventGroup stoneLikePlace = new SoundEventGroup(SoundEventType.PLACE, "stone_like");
        SoundEventGroup stoneLikeHit = new SoundEventGroup(SoundEventType.HIT, "stone_like");
        SoundEventGroup stoneLikeFall = new SoundEventGroup(SoundEventType.FALL, "stone_like");

        builder(DataMapsSetup.SOUND_EVENT_GROUPS)
                .add(key(SoundEvents.STONE.stepSound()), stoneLikeStep, false)
                .add(key(SoundEvents.STONE.placeSound()), stoneLikePlace, false)
                .add(key(SoundEvents.STONE.hitSound()), stoneLikeHit, false)
                .add(key(SoundEvents.STONE.fallSound()), stoneLikeFall, false)
                .add(key(SoundEvents.GLASS.stepSound()), stoneLikeStep, false)
                .add(key(SoundEvents.GLASS.placeSound()), stoneLikePlace, false)
                .add(key(SoundEvents.GLASS.hitSound()), stoneLikeHit, false)
                .add(key(SoundEvents.GLASS.fallSound()), stoneLikeFall, false);
    }

    private static ResourceKey<SoundEvent> key(Optional<Holder<SoundEvent>> event) {
        return event.orElseThrow().key();
    }
}
