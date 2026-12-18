package io.github.xfacthd.framedblocks.common.compat.ultimine;

import com.mojang.logging.LogUtils;
import dev.ftb.mods.ftbultimine.api.neoforge.FTBUltimineEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

public final class UltimineCompat {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static void init() {
        if (ModList.get().isLoaded("ftbultimine")) {
            try {
                GuardedAccess.init();
            } catch (Throwable t) {
                LOGGER.warn("An error occured while initializing FTB Ultimine integration!", t);
            }
        }
    }

    private static final class GuardedAccess {
        public static void init() {
            NeoForge.EVENT_BUS.addListener(GuardedAccess::onRegisterRightClickHandlers);
        }

        private static void onRegisterRightClickHandlers(FTBUltimineEvent.RegisterRightClickHandler event) {
            event.getEventData().registerHandler(new FramedRightClickHandler());
        }

        private GuardedAccess() { }
    }

    private UltimineCompat() { }
}
