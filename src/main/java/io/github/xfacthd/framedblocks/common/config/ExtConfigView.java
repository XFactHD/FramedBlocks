package io.github.xfacthd.framedblocks.common.config;

import io.github.xfacthd.framedblocks.api.screen.overlay.OverlayDisplayMode;
import io.github.xfacthd.framedblocks.api.util.ConfigView;
import io.github.xfacthd.framedblocks.client.model.SolidFrameMode;
import org.jspecify.annotations.Nullable;

import java.util.regex.Pattern;

public final class ExtConfigView {
    public interface Synced extends ConfigView.Synced {
        int getPoweredSawEnergyCapacity();

        int getPoweredSawMaxInput();

        int getPoweredSawConsumption();

        int getPoweredSawCraftingDuration();
    }

    public interface Client extends ConfigView.Client {
        int getGhostRenderOpacity();

        SolidFrameMode getSolidFrameMode();

        boolean isButtonPlateOverlayEnabled();

        boolean isSpecialCubeOverlayEnabled();

        boolean isCamoShownInJadeTooltip();

        boolean isCamoCraftingJeiSupportEnabled();

        boolean isAlternativeInputsEnabledInSawJeiTransfer();

        boolean isAlternativeInputsEnabledInPoweredSawJeiTransfer();

        boolean isItemTransferEnabledInPoweredSawJeiTransfer();

        boolean isDoubleBlockPartIndicatorEnabled();

        OverlayDisplayMode getGlobalMaxOverlayMode();

        OverlayDisplayMode getStateLockMode();

        OverlayDisplayMode getToggleWaterlogMode();

        OverlayDisplayMode getToggleAltSlopeMode();

        OverlayDisplayMode getReinforcementMode();

        OverlayDisplayMode getPrismOffsetMode();

        OverlayDisplayMode getSplitLineMode();

        OverlayDisplayMode getOneWayWindowMode();

        OverlayDisplayMode getFrameBackgroundMode();

        OverlayDisplayMode getCamoRotationMode();

        OverlayDisplayMode getTrapdoorTextureRotationMode();

        OverlayDisplayMode getCopycatStyleMode();
    }

    public interface DevTools extends ConfigView.DevTools {
        boolean isConnectionDebugRendererEnabled();

        boolean isQuadWindingDebugRendererEnabled();

        boolean isQuadOutlineDebugRendererEnabled();

        boolean isStateMergerDebugLoggingEnabled();

        @Nullable Pattern getStateMergerDebugFilter();

        boolean isOcclusionShapeDebugRenderingEnabled();

        boolean isCollapsibleBlockDebugRendererEnabled();
    }

    private ExtConfigView() { }
}
