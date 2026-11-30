package com.voxelpartum.minestuckdelight.data;

import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import com.voxelpartum.minestuckdelight.block.CDBlocks;
import com.voxelpartum.minestuckdelight.block.CDTreeBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CDBlockTags extends BlockTagsProvider {

    public CDBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CrockercorpDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(BlockTags.SAPLINGS).add(CDTreeBlocks.DARK_SAPLING.get());
        tag(BlockTags.LEAVES).add(CDTreeBlocks.DARK_LEAVES.get());
        tag(BlockTags.LOGS).add(CDTreeBlocks.DARK_LOG.get(), CDTreeBlocks.STRIPPED_DARK_LOG.get(), CDTreeBlocks.DARK_WOOD.get(), CDTreeBlocks.STRIPPED_DARK_WOOD.get());
        tag(BlockTags.PLANKS).add(CDTreeBlocks.DARK_PLANKS.get());
        tag(BlockTags.WOODEN_STAIRS).add(CDTreeBlocks.DARK_PLANKS_STAIR.get());
        tag(BlockTags.WOODEN_SLABS).add(CDTreeBlocks.DARK_PLANKS_SLAB.get());
        tag(BlockTags.WOODEN_DOORS).add(CDTreeBlocks.DARK_PLANKS_DOOR.get());
        tag(BlockTags.WOODEN_TRAPDOORS).add(CDTreeBlocks.DARK_PLANKS_TRAPDOOR.get());
        tag(BlockTags.WOODEN_FENCES).add(CDTreeBlocks.DARK_PLANKS_FENCE.get());
        tag(BlockTags.FENCE_GATES).add(CDTreeBlocks.DARK_PLANKS_FENCE_GATE.get());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(CDBlocks.BREATH_CABINET.get())
                .add(CDBlocks.LIFE_CABINET.get())
                .add(CDBlocks.LIGHT_CABINET.get())
                .add(CDBlocks.TIME_CABINET.get())
                .add(CDBlocks.HEART_CABINET.get())
                .add(CDBlocks.RAGE_CABINET.get())
                .add(CDBlocks.BLOOD_CABINET.get())
                .add(CDBlocks.DOOM_CABINET.get())
                .add(CDBlocks.VOID_CABINET.get())
                .add(CDBlocks.SPACE_CABINET.get())
                .add(CDBlocks.MIND_CABINET.get())
                .add(CDBlocks.HOPE_CABINET.get())
                .add(CDBlocks.CARVED_CABINET.get())
                .add(CDBlocks.TREATED_CABINET.get())
                .add(CDBlocks.LACQUERED_CABINET.get())
                .add(CDBlocks.GLOWING_CABINET.get())
                .add(CDBlocks.FROST_CABINET.get())
                .add(CDBlocks.RAINBOW_CABINET.get())
                .add(CDBlocks.END_CABINET.get())
                .add(CDBlocks.DEAD_CABINET.get())
                .add(CDBlocks.CINDERED_CABINET.get())
                .add(CDBlocks.SHADEWOOD_CABINET.get())
        ;

    }
}
