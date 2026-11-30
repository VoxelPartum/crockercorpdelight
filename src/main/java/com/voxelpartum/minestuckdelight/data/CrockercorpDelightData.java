package com.voxelpartum.minestuckdelight.data;

import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = CrockercorpDelight.MOD_ID)
public class CrockercorpDelightData {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event){
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();

        DatapackBuiltinEntriesProvider datapackProvider = new DatapackBuiltinEntriesProvider(output, event.getLookupProvider(), registrySetBuilder(), Set.of(CrockercorpDelight.MOD_ID));
        CompletableFuture<HolderLookup.Provider> lookupProvider = datapackProvider.getRegistryProvider();
        generator.addProvider(event.includeServer(), datapackProvider);

        CDBlockTags blockTags = new CDBlockTags(output, lookupProvider, helper);

        generator.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(), List.of(
                new LootTableProvider.SubProviderEntry(CDBlookLoot::new, LootContextParamSets.BLOCK))
                , lookupProvider));

        generator.addProvider(event.includeClient(), new CDBlockstateProvider(output, helper));
        generator.addProvider(event.includeServer(), new CDRecipeProvider(output, event.getLookupProvider()));
        generator.addProvider(event.includeClient(), new CDItemModelProvider(output, helper));
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new CDItemTagProvider(output, event.getLookupProvider(), blockTags.contentsGetter(), helper));

    }

    private static RegistrySetBuilder registrySetBuilder(){
        return new RegistrySetBuilder().add(Registries.CONFIGURED_FEATURE, CDConfiguredFeatureProvider::register);
    }

}
