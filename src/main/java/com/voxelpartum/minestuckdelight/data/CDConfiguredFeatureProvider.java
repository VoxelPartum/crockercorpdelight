package com.voxelpartum.minestuckdelight.data;

import com.voxelpartum.minestuckdelight.block.CDTreeBlocks;
import com.voxelpartum.minestuckdelight.world.CDFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.RandomSpreadFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.BendingTrunkPlacer;

public class CDConfiguredFeatureProvider {

    public static void register(BootstrapContext<ConfiguredFeature<?,?>> context){

        context.register(CDFeatures.DARK_TREE, new ConfiguredFeature<>(Feature.TREE,
                ((new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(CDTreeBlocks.DARK_LOG.get().defaultBlockState()),
                        new BendingTrunkPlacer(4, 2, 0, 3, UniformInt.of(1, 2)), BlockStateProvider.simple(CDTreeBlocks.DARK_LEAVES.get().defaultBlockState()),
                        new RandomSpreadFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), ConstantInt.of(2), 50), new TwoLayersFeatureSize(1, 0, 1))).build())));

    }

}
