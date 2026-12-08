package io.github.xfacthd.framedblocks.client.screen.overlay;

import io.github.xfacthd.framedblocks.api.screen.overlay.OverlayDisplayMode;
import io.github.xfacthd.framedblocks.api.util.Utils;
import io.github.xfacthd.framedblocks.client.data.FramedClientRegistries;
import io.github.xfacthd.framedblocks.common.config.ClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.gui.GuiLayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class BlockInteractOverlayLayer implements GuiLayer {
    public static final Identifier LISTENER_ID = Utils.id("block_interact_overlay");
    public static final ResourceManagerReloadListener RELOAD_LISTENER = BlockInteractOverlayLayer::onResourceReload;
    private static final List<BlockInteractOverlayWrapper> OVERLAYS = new ArrayList<>();

    @Override
    public void render(GuiGraphicsExtractor graphics) {
        Player player = Objects.requireNonNull(Minecraft.getInstance().player);
        if (player.isSpectator() || Minecraft.getInstance().gui.hud.isHidden()) {
            return;
        }

        OverlayDisplayMode cfgMode = ClientConfig.VIEW.getGlobalMaxOverlayMode();
        Identifier renderedOverlay = null;
        for (BlockInteractOverlayWrapper overlay : OVERLAYS) {
            if (overlay.render(graphics, player, cfgMode)) {
                if (Utils.PRODUCTION) {
                    break;
                }

                if (renderedOverlay != null) {
                    String msg = "Only one overlay may be active at any time, encountered collision between '%s' and '%s'"
                            .formatted(renderedOverlay, overlay.getName());
                    throw new IllegalStateException(msg);
                }
                renderedOverlay = overlay.getName();
            }
        }
    }

    public static void init() {
        FramedClientRegistries.BLOCK_INTERACT_OVERLAYS.listElements().forEach(holder ->
                OVERLAYS.add(new BlockInteractOverlayWrapper(holder.key().identifier(), holder.value()))
        );
    }

    private static void onResourceReload(@SuppressWarnings("unused") ResourceManager manager) {
        OVERLAYS.forEach(overlay -> overlay.textWidthValid = false);
    }
}
