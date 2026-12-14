package io.github.xfacthd.framedblocks.client.screen;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.math.Axis;
import io.github.xfacthd.framedblocks.client.screen.pip.BlockPictureInPictureRenderer;
import io.github.xfacthd.framedblocks.common.blockentity.special.FramedSignBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.gui.screens.inventory.HangingSignEditScreen;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.entity.SignTextSlot;

public final class FramedSignScreen extends AbstractSignEditScreen {
    private static final Component TITLE_NORMAL = Component.translatable("sign.edit");
    private static final Component TITLE_HANGING = Component.translatable("hanging_sign.edit");
    private static final BlockPictureInPictureRenderer.RenderConfig[] TRANSFORMS = Util.make(() -> {
        BlockPictureInPictureRenderer.RenderConfig[] transforms = new BlockPictureInPictureRenderer.RenderConfig[16];
        for (int i = 0; i < 16; i++) {
            float yRot = 22.5F * i;
            transforms[i] = new BlockPictureInPictureRenderer.RenderConfig(
                    poseStack -> {
                        poseStack.rotateDegrees(Axis.YN, yRot);
                        poseStack.rotateDegrees(Axis.ZP, 180F);
                        poseStack.translate(-.5, -.55, -.5);
                    },
                    Lighting.Entry.ITEMS_FLAT,
                    true
            );
        }
        return transforms;
    });

    private final SignBlock signBlock;
    private final int signOffY;
    private final int signHeight;
    private final float signScale;
    private final int textYOffset;
    private final int textSpacing;

    private FramedSignScreen(
            FramedSignBlockEntity sign,
            SignTextSlot textSlot,
            Component title,
            int signOffY,
            int signHeight,
            float signScale,
            int textYOffset,
            int textSpacing
    ) {
        super(sign, textSlot, Minecraft.getInstance().isTextFilteringEnabled(), title);
        this.signBlock = (SignBlock) sign.getBlockState().getBlock();
        this.signOffY = signOffY;
        this.signHeight = signHeight;
        this.signScale = signScale;
        this.textYOffset = textYOffset;
        this.textSpacing = textSpacing;
    }

    @Override
    protected void extractSignBackground(GuiGraphicsExtractor graphics) {
        int centerX = width / 2;
        int x0 = centerX - 48;
        int x1 = centerX + 48;
        int centerY = height / 2;
        int y0 = centerY - signOffY;
        int y1 = centerY + (signHeight - signOffY);
        float yRot = Mth.positiveModulo(signBlock.getYRotationDegrees(sign.getBlockState()), 360F);
        BlockPictureInPictureRenderer.RenderConfig transform = TRANSFORMS[(int) (yRot * 16 / 360)];
        graphics.submitPictureInPictureRenderState(BlockPictureInPictureRenderer.RenderState.create(
                (FramedSignBlockEntity) sign, transform, x0, y0, x1, y1, signScale, graphics.peekScissorStack()
        ));
    }

    @Override
    public int getSignTextYOffset() {
        return textYOffset;
    }

    @Override
    protected int getSignTextSpacing() {
        return textSpacing;
    }

    private static FramedSignScreen normal(FramedSignBlockEntity sign, SignTextSlot textSlot, int signOffY, int signHeight) {
        return new FramedSignScreen(sign, textSlot, TITLE_NORMAL, signOffY, signHeight, 62.5F * 1.5F, SignEditScreen.TEXT_Y_OFFSET, SignEditScreen.TEXT_SPACING);
    }

    public static FramedSignScreen standing(FramedSignBlockEntity sign, SignTextSlot textSlot) {
        return normal(sign, textSlot, 50, 104);
    }

    public static FramedSignScreen wall(FramedSignBlockEntity sign, SignTextSlot textSlot) {
        return normal(sign, textSlot, 58, 58);
    }

    public static FramedSignScreen hanging(FramedSignBlockEntity sign, SignTextSlot textSlot) {
        return new FramedSignScreen(sign, textSlot, TITLE_HANGING, 80, 82, 62.5F * 1.15F, HangingSignEditScreen.TEXT_Y_OFFSET, HangingSignEditScreen.TEXT_SPACING);
    }
}
