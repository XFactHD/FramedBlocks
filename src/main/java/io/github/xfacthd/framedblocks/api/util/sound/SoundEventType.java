package io.github.xfacthd.framedblocks.api.util.sound;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import org.jspecify.annotations.Nullable;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;

/// Represents the different types of sound events which can be played for a block.
public enum SoundEventType implements StringRepresentable {
    /// The sound played when a block is broken.
    BREAK(BlockSoundSet::breakSound),
    /// The sound played when an entity walks over a block.
    STEP(BlockSoundSet::stepSound),
    /// The sound played when a block is placed.
    PLACE(BlockSoundSet::placeSound),
    /// The sound played when a block is punched.
    HIT(BlockSoundSet::hitSound),
    /// The sound played when an entity falls onto a block.
    FALL(BlockSoundSet::fallSound),
    ;

    public static final Codec<SoundEventType> CODEC = StringRepresentable.fromEnum(SoundEventType::values);

    private final String name = toString().toLowerCase(Locale.ROOT);
    private final Function<BlockSoundSet, Optional<Holder<SoundEvent>>> eventResolver;

    SoundEventType(Function<BlockSoundSet, Optional<Holder<SoundEvent>>> eventResolver) {
        this.eventResolver = eventResolver;
    }

    /// {@return the sound event of this event type from the given sound type}
    ///
    /// @param type The sound type to resolve the event from
    public @Nullable Holder<SoundEvent> resolve(BlockSoundSet type) {
        return eventResolver.apply(type).orElse(null);
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
