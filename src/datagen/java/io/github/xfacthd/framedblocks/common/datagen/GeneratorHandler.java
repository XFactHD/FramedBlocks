package io.github.xfacthd.framedblocks.common.datagen;

import io.github.xfacthd.framedblocks.api.util.FramedConstants;
import io.github.xfacthd.framedblocks.common.datagen.dummy.DummyObjects;
import io.github.xfacthd.framedblocks.common.datagen.providers.*;
import io.github.xfacthd.framedblocks.common.datagen.providers.model.*;
import io.github.xfacthd.framedblocks.common.datagen.providers.recipe.*;
import io.github.xfacthd.framedblocks.common.datagen.providers.registry.*;
import io.github.xfacthd.framedblocks.common.datagen.providers.tag.*;
import net.minecraft.core.registries.Registries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

@Mod(value = FramedConstants.MOD_ID, dist = Dist.CLIENT)
public final class GeneratorHandler {
    public GeneratorHandler(IEventBus modBus) {
        if (DatagenModLoader.isRunningDataGen()) {
            DummyObjects.init(modBus);
            modBus.addListener(GeneratorHandler::onGatherRegistries);
            modBus.addListener(GeneratorHandler::onGatherData);
        }
    }

    private static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(FramedConstants.Registries.BLOCK_OVERLAY, FramedBlockOverlayProvider::buildBlockOverlayEntries)
                .add(Registries.BLOCK_SOUND_SET, FramedBlockSoundSetProvider::buildBlockSoundSets)
                .lootTable(FramedBlockLoot.create())
                .recipe(FramedRecipeProvider::new)
                .recipe(FramingSawRecipeProvider::new);
    }

    private static void onGatherData(GatherDataEvent.Client event) {
        event.createProvider(FramedSpriteSourceProvider::new);
        event.createProvider(FramedBlockModelProvider::new);
        event.createProvider(FramedItemModelProvider::new);
        event.createProvider(FramedLanguageProvider::new);
        event.createProvider(FramedTemplateProvider::new);

        event.createProvider(FramedBlockTagProvider::new);
        event.createProvider(FramedItemTagProvider::new);
        event.createProvider(FramedDataMapProvider::new);
        event.createProvider(FramedOverlayTagProvider::new);
    }
}
