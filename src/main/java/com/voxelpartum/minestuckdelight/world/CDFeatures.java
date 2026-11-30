package com.voxelpartum.minestuckdelight.world;

import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class CDFeatures {

    public static final ResourceKey<ConfiguredFeature<?,?>> DARK_TREE = key("dark_tree");

    private static ResourceKey<ConfiguredFeature<?, ?>> key(String name)
    {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(CrockercorpDelight.MOD_ID, name));
    }

}
