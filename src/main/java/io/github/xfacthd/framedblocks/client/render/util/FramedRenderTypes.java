package io.github.xfacthd.framedblocks.client.render.util;

import io.github.xfacthd.framedblocks.api.util.ClientUtils;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.NeoForgeRenderTypes;

public final class FramedRenderTypes {
    private static final boolean IRIS_LOADED = ModList.get().isLoaded("iris");
    public static final RenderType DEBUG_QUADS_DEPTH = RenderType.create(
            "framedblocks:debug_quads_depth",
            RenderSetup.builder(FramedRenderPipelines::debugQuadsDepth)
                    .sortOnUpload()
                    .createRenderSetup()
    );
    private static final RenderType BLOCK_ENTITY_SOLID_NO_SHADE = RenderType.create(
            "framedblocks:entity_solid_no_shade",
            RenderSetup.nonOitBuilder(FramedRenderPipelines.ENTITY_SOLID_NO_SHADE)
                    .withTexture("Sampler0", ClientUtils.BLOCK_ATLAS)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()
    );
    private static final RenderType BLOCK_ENTITY_CUTOUT_CULL_NO_SHADE = RenderType.create(
            "framedblocks:entity_cutout_cull_no_shade",
            RenderSetup.nonOitBuilder(FramedRenderPipelines.ENTITY_CUTOUT_CULL_NO_SHADE)
                    .withTexture("Sampler0", ClientUtils.BLOCK_ATLAS)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()
    );
    public static final RenderType BLOCK_ENTITY_TRANSLUCENT_CULL_ITEM_TARGET_NO_SHADE = NeoForgeRenderTypes.getEntityUnlitTranslucent(ClientUtils.BLOCK_ATLAS);

    public static RenderType getEntityRenderType(ChunkSectionLayer chunkLayer, boolean noShade) {
        if (!noShade || IRIS_LOADED) {
            return ClientUtils.getEntityRenderType(chunkLayer);
        }
        return switch (chunkLayer) {
            case SOLID -> BLOCK_ENTITY_SOLID_NO_SHADE;
            case CUTOUT -> BLOCK_ENTITY_CUTOUT_CULL_NO_SHADE;
            case TRANSLUCENT -> BLOCK_ENTITY_TRANSLUCENT_CULL_ITEM_TARGET_NO_SHADE;
        };
    }

    private FramedRenderTypes() { }
}
