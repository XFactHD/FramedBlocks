package io.github.xfacthd.framedblocks.api.util.sound;

import io.github.xfacthd.framedblocks.api.datamaps.SoundEventGroup;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

/// Provides various helpers for handling sounds.
public final class SoundUtils {
    /// {@return the sound set registered to the given key, if present}
    ///
    /// @param level    The current level
    /// @param soundSetKey The sound set to resolve
    public static @Nullable BlockSoundSet resolve(LevelReader level, Optional<ResourceKey<BlockSoundSet>> soundSetKey) {
        if (soundSetKey.isEmpty()) {
            return null;
        }
        Optional<Holder.Reference<BlockSoundSet>> soundSet = level.registryAccess().get(soundSetKey.get());
        if (soundSet.isEmpty() || soundSet.get().value() == BlockSoundSet.EMPTY) {
            return null;
        }
        return soundSet.get().value();
    }

    /// Play the block place sound of the given sound set.
    ///
    /// @param context    The context in which the block was placed.
    /// @param soundSet   The sound set to play
    /// @param serverOnly Whether the sound plays on both sides or only on the server
    public static void playPlaceSound(BlockPlaceContext context, @Nullable BlockSoundSet soundSet, boolean serverOnly) {
        playPlaceSound(context.getLevel(), context.getClickedPos(), serverOnly ? null : context.getPlayer(), soundSet);
    }

    /// Play the block place sound of the given sound set.
    ///
    /// @param level      The current level
    /// @param pos        The position of the block
    /// @param player     The player to only play this to on the client
    /// @param soundSet   The sound set to play
    public static void playPlaceSound(Level level, BlockPos pos, @Nullable Player player, @Nullable BlockSoundSet soundSet) {
        if (soundSet == null) {
            return;
        }
        Optional<Holder<SoundEvent>> sound = soundSet.placeSound();
        if (sound.isPresent()) {
            level.playSound(player, pos, sound.get(), SoundSource.BLOCKS, (soundSet.volume() + 1F) / 2F, soundSet.pitch() * .8F);
        }
    }

    /// Play the block step sound of the given sound set.
    ///
    /// @param entity     The entity walking over the block
    /// @param soundSet   The sound set to play
    /// @param volumeMult The multiplier to apply to the sound's volume
    /// @param pitchMult  The multiplier to apply to the sound's pitch
    public static void playStepSound(Entity entity, @Nullable BlockSoundSet soundSet, float volumeMult, float pitchMult) {
        if (soundSet == null) {
            return;
        }
        Optional<Holder<SoundEvent>> sound = soundSet.stepSound();
        if (sound.isPresent()) {
            entity.playSound(sound.get().value(), soundSet.volume() * volumeMult, soundSet.pitch() * pitchMult);
        }
    }

    /// Play the block fall sound of the given sound set.
    ///
    /// @param entity   The entity falling onto the block
    /// @param soundSet The sound set to play
    public static void playFallSound(Entity entity, @Nullable BlockSoundSet soundSet) {
        if (soundSet == null) {
            return;
        }
        Optional<Holder<SoundEvent>> sound = soundSet.fallSound();
        if (sound.isPresent()) {
            entity.playSound(sound.get().value(), soundSet.volume() * .5F, soundSet.pitch() * .75F);
        }
    }

    /// {@return whether the given event type of the two sound sets are considered equal by their sound event group}
    ///
    /// @param soundSetOne The first sound set to compare
    /// @param soundSetTwo The second sound set to compare
    /// @param eventType   The sound event type to compare them in
    public static boolean isSameSound(@Nullable BlockSoundSet soundSetOne, @Nullable BlockSoundSet soundSetTwo, SoundEventType eventType) {
        if (soundSetOne == null || soundSetTwo == null) {
            return false;
        }
        if (soundSetOne == soundSetTwo) {
            return true;
        }

        Holder<SoundEvent> soundOne = eventType.resolve(soundSetOne);
        Holder<SoundEvent> soundTwo = eventType.resolve(soundSetTwo);
        if (soundOne == soundTwo) {
            return true;
        }

        SoundEventGroup groupOne = SoundEventGroup.getGroup(soundOne);
        if (groupOne == null || groupOne.type() != eventType) {
            return false;
        }
        return groupOne.equals(SoundEventGroup.getGroup(soundTwo));
    }

    public static final class Client {
        /// Play the block hit sound of the given sound set.
        ///
        /// @param soundManager The sound manager to play the sound with
        /// @param pos          The position to play the sound at
        /// @param soundSet     The sound set to play
        public static void playHitSound(SoundManager soundManager, BlockPos pos, @Nullable BlockSoundSet soundSet) {
            if (soundSet == null) {
                return;
            }
            Optional<Holder<SoundEvent>> sound = soundSet.hitSound();
            if (sound.isPresent()) {
                soundManager.play(new SimpleSoundInstance(
                        sound.get().value(),
                        SoundSource.BLOCKS,
                        (soundSet.volume() + 1F) / 8F,
                        soundSet.pitch() * .5F,
                        SoundInstance.createUnseededRandom(),
                        pos
                ));
            }
        }

        /// Play the block break sound of the givne sound set.
        ///
        /// @param level    The level the block was in
        /// @param pos      The position the block was at
        /// @param soundSet The sound set to play
        public static void playBreakSound(Level level, BlockPos pos, @Nullable BlockSoundSet soundSet) {
            if (soundSet == null) {
                return;
            }
            Optional<Holder<SoundEvent>> sound = soundSet.breakSound();
            if (sound.isPresent()) {
                level.playLocalSound(pos, sound.get().value(), SoundSource.BLOCKS, (soundSet.volume() + 1F) / 2F, soundSet.pitch() * .8F, false);
            }
        }

        private Client() { }
    }

    private SoundUtils() { }
}
