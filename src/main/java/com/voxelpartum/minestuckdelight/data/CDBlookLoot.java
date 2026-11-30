package com.voxelpartum.minestuckdelight.data;

import com.voxelpartum.minestuckdelight.block.CDBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class CDBlookLoot extends BlockLootSubProvider {

    public CDBlookLoot(HolderLookup.Provider holder) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), holder);
    }

    @Override
    protected void generate() {

        dropNamedContainer(CDBlocks.BREATH_CABINET.get());
        dropNamedContainer(CDBlocks.LIFE_CABINET.get());
        dropNamedContainer(CDBlocks.LIGHT_CABINET.get());
        dropNamedContainer(CDBlocks.TIME_CABINET.get());
        dropNamedContainer(CDBlocks.HEART_CABINET.get());
        dropNamedContainer(CDBlocks.RAGE_CABINET.get());
        dropNamedContainer(CDBlocks.BLOOD_CABINET.get());
        dropNamedContainer(CDBlocks.DOOM_CABINET.get());
        dropNamedContainer(CDBlocks.VOID_CABINET.get());
        dropNamedContainer(CDBlocks.SPACE_CABINET.get());
        dropNamedContainer(CDBlocks.MIND_CABINET.get());
        dropNamedContainer(CDBlocks.HOPE_CABINET.get());
        dropNamedContainer(CDBlocks.CARVED_CABINET.get());
        dropNamedContainer(CDBlocks.TREATED_CABINET.get());
        dropNamedContainer(CDBlocks.LACQUERED_CABINET.get());
        dropNamedContainer(CDBlocks.GLOWING_CABINET.get());
        dropNamedContainer(CDBlocks.FROST_CABINET.get());
        dropNamedContainer(CDBlocks.RAINBOW_CABINET.get());
        dropNamedContainer(CDBlocks.END_CABINET.get());
        dropNamedContainer(CDBlocks.DEAD_CABINET.get());
        dropNamedContainer(CDBlocks.CINDERED_CABINET.get());
        dropNamedContainer(CDBlocks.SHADEWOOD_CABINET.get());


    }

    protected void dropNamedContainer(Block block) {
        add(block, this::createNameableBlockEntityTable);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return CDBlocks.REGISTER.getEntries().stream().map(e -> (Block) e.value()).toList();
    }

}
