package io.github.xfacthd.framedblocks.client;

import com.mojang.serialization.MapCodec;
import io.github.xfacthd.framedblocks.api.model.item.ItemModelDataProvider;
import io.github.xfacthd.framedblocks.api.model.item.block.BlockItemModelProvider;
import io.github.xfacthd.framedblocks.api.render.debug.BlockDebugRenderer;
import io.github.xfacthd.framedblocks.api.screen.overlay.BlockInteractOverlay;
import io.github.xfacthd.framedblocks.api.util.FramedConstants;
import io.github.xfacthd.framedblocks.client.data.FramedClientRegistries;
import io.github.xfacthd.framedblocks.client.model.geometry.cube.FramedTargetGeometry;
import io.github.xfacthd.framedblocks.client.model.item.FramedBlockItemModel;
import io.github.xfacthd.framedblocks.client.model.item.PaintRollerItemModel;
import io.github.xfacthd.framedblocks.client.model.item.TankItemModel;
import io.github.xfacthd.framedblocks.client.model.item.dataprovider.AdjustableDoubleBlockItemModelDataProvider;
import io.github.xfacthd.framedblocks.client.model.item.modelprovider.FenceItemGeometry;
import io.github.xfacthd.framedblocks.client.model.item.property.BlueprintProperty;
import io.github.xfacthd.framedblocks.client.model.unbaked.FramedBlockModelDefinition;
import io.github.xfacthd.framedblocks.client.render.block.FramedBannerRenderer;
import io.github.xfacthd.framedblocks.client.render.block.FramedChestRenderer;
import io.github.xfacthd.framedblocks.client.render.block.FramedItemFrameRenderer;
import io.github.xfacthd.framedblocks.client.render.block.FramedStandingSignRenderer;
import io.github.xfacthd.framedblocks.client.render.block.FramedTankRenderer;
import io.github.xfacthd.framedblocks.client.render.debug.impl.CollapsibleBlockDebugRenderer;
import io.github.xfacthd.framedblocks.client.render.debug.impl.ConnectionPredicateDebugRenderer;
import io.github.xfacthd.framedblocks.client.render.debug.impl.QuadOutlineDebugRenderer;
import io.github.xfacthd.framedblocks.client.render.debug.impl.QuadWindingDebugRenderer;
import io.github.xfacthd.framedblocks.client.render.item.BannerItemRenderer;
import io.github.xfacthd.framedblocks.client.render.item.CamoApplicatorRenderer;
import io.github.xfacthd.framedblocks.client.render.item.TankItemRenderer;
import io.github.xfacthd.framedblocks.client.render.particle.BlockOverlayParticleProvider;
import io.github.xfacthd.framedblocks.client.render.particle.CamoParticleProvider;
import io.github.xfacthd.framedblocks.client.render.util.AnimationSplitterSource;
import io.github.xfacthd.framedblocks.client.render.util.AreaMaskSource;
import io.github.xfacthd.framedblocks.client.render.util.FramedPipelineModifiers;
import io.github.xfacthd.framedblocks.client.screen.CamoApplicatorScreen;
import io.github.xfacthd.framedblocks.client.screen.FramedStorageScreen;
import io.github.xfacthd.framedblocks.client.screen.PaintRollerScreen;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.CamoRotationOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.CopycatStyleOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.FrameBackgroundOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.OneWayWindowOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.PrismOffsetOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.ReinforcementOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.SplitLineOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.StateLockOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.ToggleAltSlopeOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.ToggleWaterloggableOverlay;
import io.github.xfacthd.framedblocks.client.screen.overlay.impl.TrapdoorTextureRotationOverlay;
import io.github.xfacthd.framedblocks.client.screen.saw.FramingSawScreen;
import io.github.xfacthd.framedblocks.client.screen.saw.PoweredFramingSawScreen;
import io.github.xfacthd.framedblocks.common.FBContent;
import io.github.xfacthd.framedblocks.common.util.registration.DeferredMapCodecRegister;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.ShelfRenderer;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.model.block.CustomBlockModelDefinition;
import net.neoforged.neoforge.client.pipeline.PipelineModifier;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class FBClientContent {
    private static final DeferredMapCodecRegister<ItemModel.Unbaked> ITEM_MODELS = mapCodecRegister(net.minecraft.client.core.registries.ClientRegistries.ITEM_MODEL_TYPE);
    private static final DeferredMapCodecRegister<SpecialModelRenderer.Unbaked<?>> SPECIAL_MODEL_RENDERERS = mapCodecRegister(net.minecraft.client.core.registries.ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE);
    private static final DeferredMapCodecRegister<ConditionalItemModelProperty> CONDITIONAL_ITEM_PROPERTIES = mapCodecRegister(net.minecraft.client.core.registries.ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(FramedConstants.MOD_ID);
    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS = DependentDeferredRegister.createBlockEntityRenderers(FramedConstants.MOD_ID);
    private static final DeferredMapCodecRegister<SpriteSource> SPRITE_SOURCES = mapCodecRegister(net.minecraft.client.core.registries.ClientRegistries.SPRITE_SOURCE_TYPE);
    private static final DependentDeferredRegister.ParticleProviders PARTICLE_PROVIDERS = DependentDeferredRegister.createParticleProviders(FramedConstants.MOD_ID);
    private static final DeferredMapCodecRegister<CustomBlockModelDefinition> BLOCK_STATE_MODEL_DISPATCHERS = mapCodecRegister(NeoForgeClientRegistries.Keys.BLOCK_STATE_MODEL_DISPATCHER_TYPE);
    private static final DeferredRegister<PipelineModifier> RENDER_PIPELINE_MODIFIERS = register(NeoForgeClientRegistries.Keys.RENDER_PIPELINE_MODIFIER);
    private static final DeferredRegister<BlockItemModelProvider> BLOCK_ITEM_MODEL_PROVIDERS = register(FramedConstants.ClientRegistries.BLOCK_ITEM_MODEL_PROVIDERS);
    private static final DeferredRegister<ItemModelDataProvider> ITEM_MODEL_DATA_PROVIDERS = register(FramedConstants.ClientRegistries.ITEM_MODEL_DATA_PROVIDERS);
    private static final DeferredRegister<BlockInteractOverlay> BLOCK_INTERACT_OVERLAYS = register(FramedConstants.ClientRegistries.BLOCK_INTERACT_OVERLAYS);
    private static final DeferredRegister<BlockDebugRenderer<?>> BLOCK_DEBUG_RENDERERS = register(FramedConstants.ClientRegistries.BLOCK_DEBUG_RENDERERS);

    public static final ResourceKey<PipelineModifier> PIPELINE_MODIFIER_FORCE_ENTITY_SOLID;

    static {
        ITEM_MODELS.register("block", FramedBlockItemModel.Unbaked.CODEC);
        ITEM_MODELS.register("tank", TankItemModel.Unbaked.CODEC);
        ITEM_MODELS.register("paint_roller", PaintRollerItemModel.Unbaked.CODEC);

        SPECIAL_MODEL_RENDERERS.register("tank", TankItemRenderer.Unbaked.CODEC);
        SPECIAL_MODEL_RENDERERS.register("banner", BannerItemRenderer.Unbaked.CODEC);
        SPECIAL_MODEL_RENDERERS.register("camo_applicator", CamoApplicatorRenderer.Unbaked.CODEC);

        CONDITIONAL_ITEM_PROPERTIES.register("blueprint_has_data", BlueprintProperty.CODEC);

        MENU_SCREENS.registerScreen(FBContent.MENU_TYPE_FRAMED_STORAGE, FramedStorageScreen::new);
        MENU_SCREENS.registerScreen(FBContent.MENU_TYPE_FRAMED_DOUBLE_CHEST, FramedStorageScreen::new);
        MENU_SCREENS.registerScreen(FBContent.MENU_TYPE_FRAMING_SAW, FramingSawScreen::create);
        MENU_SCREENS.registerScreen(FBContent.MENU_TYPE_POWERED_FRAMING_SAW, PoweredFramingSawScreen::new);
        MENU_SCREENS.registerScreen(FBContent.MENU_TYPE_CAMO_APPLICATOR, CamoApplicatorScreen::new);
        MENU_SCREENS.registerScreen(FBContent.MENU_TYPE_PAINT_ROLLER, PaintRollerScreen::new);

        BLOCK_ENTITY_RENDERERS.registerRenderer(FBContent.BE_TYPE_FRAMED_SIGN, FramedStandingSignRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(FBContent.BE_TYPE_FRAMED_HANGING_SIGN, HangingSignRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(FBContent.BE_TYPE_FRAMED_CHEST, FramedChestRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(FBContent.BE_TYPE_FRAMED_ITEM_FRAME, FramedItemFrameRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(FBContent.BE_TYPE_FRAMED_TANK, FramedTankRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(FBContent.BE_TYPE_FRAMED_SHELF, ShelfRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(FBContent.BE_TYPE_FRAMED_BANNER, FramedBannerRenderer::new);

        SPRITE_SOURCES.register("anim_splitter", AnimationSplitterSource.CODEC);
        SPRITE_SOURCES.register("area_mask", AreaMaskSource.CODEC);

        PARTICLE_PROVIDERS.registerProvider(FBContent.CAMO_PARTICLE, CamoParticleProvider::new);
        PARTICLE_PROVIDERS.registerProvider(FBContent.BLOCK_OVERLAY_PARTICLE, BlockOverlayParticleProvider::new);

        BLOCK_STATE_MODEL_DISPATCHERS.register("wrapper", FramedBlockModelDefinition.CODEC);

        PIPELINE_MODIFIER_FORCE_ENTITY_SOLID = RENDER_PIPELINE_MODIFIERS.register("force_solid", FramedPipelineModifiers.ForceEntitySolid::new).key();

        BLOCK_ITEM_MODEL_PROVIDERS.register("default", () -> BlockItemModelProvider.DEFAULT);
        BLOCK_ITEM_MODEL_PROVIDERS.register("fence", () -> FenceItemGeometry.PROVIDER);

        ITEM_MODEL_DATA_PROVIDERS.register("default", () -> ItemModelDataProvider.DEFAULT);
        ITEM_MODEL_DATA_PROVIDERS.register("double_block", () -> ItemModelDataProvider.DOUBLE_BLOCK);
        ITEM_MODEL_DATA_PROVIDERS.register("target", () -> FramedTargetGeometry.ITEM_MODEL_DATA_PROVIDER);
        ITEM_MODEL_DATA_PROVIDERS.register("adjustable_double_block", () -> AdjustableDoubleBlockItemModelDataProvider.INSTANCE);

        BLOCK_INTERACT_OVERLAYS.register("state_lock", StateLockOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("toggle_waterloggable", ToggleWaterloggableOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("toggle_alt_slope", ToggleAltSlopeOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("reinforcement", ReinforcementOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("prism_offset", PrismOffsetOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("split_line", SplitLineOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("one_way_window", OneWayWindowOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("frame_background", FrameBackgroundOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("camo_rotation", CamoRotationOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("trapdoor_texture_rotation", TrapdoorTextureRotationOverlay::new);
        BLOCK_INTERACT_OVERLAYS.register("copycat_style", CopycatStyleOverlay::new);

        BLOCK_DEBUG_RENDERERS.register("collapsible_block", CollapsibleBlockDebugRenderer::new);
        BLOCK_DEBUG_RENDERERS.register("connection_predicate", ConnectionPredicateDebugRenderer::new);
        BLOCK_DEBUG_RENDERERS.register("quad_outline", QuadOutlineDebugRenderer::new);
        BLOCK_DEBUG_RENDERERS.register("quad_winding", QuadWindingDebugRenderer::new);
    }

    public static void init(IEventBus modBus) {
        modBus.addListener(FramedClientRegistries::onRegisterNewRegistries);

        ITEM_MODELS.register(modBus);
        SPECIAL_MODEL_RENDERERS.register(modBus);
        CONDITIONAL_ITEM_PROPERTIES.register(modBus);
        MENU_SCREENS.register(modBus);
        BLOCK_ENTITY_RENDERERS.register(modBus);
        SPRITE_SOURCES.register(modBus);
        PARTICLE_PROVIDERS.register(modBus);
        BLOCK_STATE_MODEL_DISPATCHERS.register(modBus);
        RENDER_PIPELINE_MODIFIERS.register(modBus);
        BLOCK_ITEM_MODEL_PROVIDERS.register(modBus);
        ITEM_MODEL_DATA_PROVIDERS.register(modBus);
        BLOCK_INTERACT_OVERLAYS.register(modBus);
        BLOCK_DEBUG_RENDERERS.register(modBus);
    }

    private static <T> DeferredRegister<T> register(ResourceKey<Registry<T>> key) {
        return DeferredRegister.create(key, FramedConstants.MOD_ID);
    }

    private static <T> DeferredMapCodecRegister<T> mapCodecRegister(ResourceKey<Registry<MapCodec<? extends T>>> key) {
        return DeferredMapCodecRegister.createMapCodecs(key, FramedConstants.MOD_ID);
    }

    private FBClientContent() { }
}
