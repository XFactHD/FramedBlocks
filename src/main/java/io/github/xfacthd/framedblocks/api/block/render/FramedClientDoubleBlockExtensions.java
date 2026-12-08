package io.github.xfacthd.framedblocks.api.block.render;

import io.github.xfacthd.framedblocks.api.block.blockentity.FramedDoubleBlockEntity;
import io.github.xfacthd.framedblocks.api.block.overlay.BlockOverlay;
import io.github.xfacthd.framedblocks.api.camo.CamoContainerHelper;
import io.github.xfacthd.framedblocks.api.model.data.AbstractFramedBlockData;
import io.github.xfacthd.framedblocks.api.util.sound.SoundEventType;
import io.github.xfacthd.framedblocks.api.util.sound.SoundUtils;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockState;

public final class FramedClientDoubleBlockExtensions extends FramedClientBlockExtensions {
    public static final FramedClientDoubleBlockExtensions INSTANCE = new FramedClientDoubleBlockExtensions();

    private FramedClientDoubleBlockExtensions() { }

    @Override
    public boolean addHitEffects(BlockState state, Level level, BlockPos pos, Direction face, ParticleEngine engine) {
        boolean suppressed = suppressParticles(state, level, pos);
        if (!suppressed && level.getBlockEntity(pos) instanceof FramedDoubleBlockEntity be) {
            Holder<BlockOverlay> overlay = be.getOverlay();
            ParticleHelper.Client.addHitEffects(state, level, pos, face, be.getCamo(), overlay, engine);
            ParticleHelper.Client.addHitEffects(state, level, pos, face, be.getCamoTwo(), overlay, engine);
            return true;
        }
        return suppressed;
    }

    @Override
    public boolean addDestroyEffects(BlockState state, Level level, BlockPos pos, ParticleEngine engine) {
        boolean suppressed = suppressParticles(state, level, pos);
        if (!suppressed && level.getBlockEntity(pos) instanceof FramedDoubleBlockEntity be) {
            Holder<BlockOverlay> overlay = be.getOverlay();
            ParticleHelper.Client.addDestroyEffects(state, level, pos, be.getCamo(), overlay, engine);
            ParticleHelper.Client.addDestroyEffects(state, level, pos, be.getCamoTwo(), overlay, engine);
            return true;
        }
        return suppressed;
    }

    @Override
    public boolean playHitSound(BlockState state, Level level, BlockPos pos, Direction hitFace, SoundManager soundManager) {
        if (level.getBlockEntity(pos) instanceof FramedDoubleBlockEntity be) {
            BlockSoundSet soundOne = be.getCamo().getContent().getSounds(level);
            SoundUtils.Client.playHitSound(soundManager, pos, soundOne);

            BlockSoundSet soundTwo = be.getCamoTwo().getContent().getSounds(level);
            if (!SoundUtils.isSameSound(soundOne, soundTwo, SoundEventType.HIT)) {
                SoundUtils.Client.playHitSound(soundManager, pos, soundTwo);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean playBreakSound(BlockState state, Level level, BlockPos pos) {
        if (level.getBlockEntity(pos) instanceof FramedDoubleBlockEntity be) {
            BlockSoundSet soundOne = be.getCamo().getContent().getSounds(level);
            SoundUtils.Client.playBreakSound(level, pos, soundOne);

            BlockSoundSet soundTwo = be.getCamoTwo().getContent().getSounds(level);
            if (!SoundUtils.isSameSound(soundOne, soundTwo, SoundEventType.BREAK)) {
                SoundUtils.Client.playBreakSound(level, pos, soundTwo);
            }

            return true;
        }
        return false;
    }

    @Override
    void collectCamoTintValues(AbstractFramedBlockData data, BlockAndTintGetter level, BlockPos pos, IntList tintValues) {
        super.collectCamoTintValues(data, level, pos, tintValues);
        CamoContainerHelper.Client.collectTintValues(data.unwrap(true).getCamoContainer(), level, pos, tintValues);
    }
}
