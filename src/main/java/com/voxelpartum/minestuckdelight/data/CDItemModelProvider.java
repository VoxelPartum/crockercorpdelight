package com.voxelpartum.minestuckdelight.data;

import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import com.voxelpartum.minestuckdelight.block.CDBlocks;
import com.voxelpartum.minestuckdelight.block.CDTreeBlocks;
import com.voxelpartum.minestuckdelight.item.CDItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class CDItemModelProvider extends ItemModelProvider {
    public CDItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CrockercorpDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(CDItems.DOG_MOULD.get());
        basicItem(CDItems.CORGI_CANDY.get());
        basicItem(CDItems.SCOTTY_DOG.get());
        basicItem(CDItems.BILESLAW.get());
        basicItem(CDItems.GRASSHOPPER_SALSA.get());
        basicItem(CDItems.STRAWBERRY_MILKSHAKE.get());
        basicItem(CDItems.MIND_HONEY.get());
        basicItem(CDItems.SOPOR_ELIXIR.get());
        basicItem(CDItems.WICKED_ELIXIR.get());
        basicItem(CDItems.INSTANT_CAKE_MIX.get());
        basicItem(CDItems.INSTANT_CAKE.get());
        basicItem(CDItems.CONTINUE.get());
        basicItem(CDItems.DARK_CANDY.get());

        basicItem(CDItems.APPLE_CAKE_SLICE.get());
        basicItem(CDItems.BLUE_CAKE_SLICE.get());
        basicItem(CDItems.COLD_CAKE_SLICE.get());
        basicItem(CDItems.RED_CAKE_SLICE.get());
        basicItem(CDItems.HOT_CAKE_SLICE.get());
        basicItem(CDItems.REVERSE_CAKE_SLICE.get());
        basicItem(CDItems.FUCHSIA_CAKE_SLICE.get());
        basicItem(CDItems.NEGATIVE_CAKE_SLICE.get());
        basicItem(CDItems.CARROT_CAKE_SLICE.get());
        basicItem(CDItems.CHOCOLATEY_CAKE_SLICE.get());
        basicItem(CDItems.MOON_CAKE_SLICE.get());
        basicItem(CDItems.PAN_CAKE_SLICE.get());

        simpleBlockItem(CDTreeBlocks.DARK_LOG.get());
        simpleBlockItem(CDTreeBlocks.DARK_WOOD.get());
        simpleBlockItem(CDTreeBlocks.STRIPPED_DARK_LOG.get());
        simpleBlockItem(CDTreeBlocks.STRIPPED_DARK_WOOD.get());
        simpleBlockItem(CDTreeBlocks.DARK_PLANKS.get());
        simpleBlockItem(CDTreeBlocks.DARK_PLANKS_STAIR.get());
        simpleBlockItem(CDTreeBlocks.DARK_PLANKS_SLAB.get());
        basicItem(CDTreeBlocks.DARK_PLANKS_DOOR_ITEM.get());


        simpleBlockItem(CDBlocks.BREATH_CABINET.get());
        simpleBlockItem(CDBlocks.LIFE_CABINET.get());
        simpleBlockItem(CDBlocks.LIGHT_CABINET.get());
        simpleBlockItem(CDBlocks.TIME_CABINET.get());
        simpleBlockItem(CDBlocks.HEART_CABINET.get());
        simpleBlockItem(CDBlocks.RAGE_CABINET.get());
        simpleBlockItem(CDBlocks.BLOOD_CABINET.get());
        simpleBlockItem(CDBlocks.DOOM_CABINET.get());
        simpleBlockItem(CDBlocks.VOID_CABINET.get());
        simpleBlockItem(CDBlocks.SPACE_CABINET.get());
        simpleBlockItem(CDBlocks.MIND_CABINET.get());
        simpleBlockItem(CDBlocks.HOPE_CABINET.get());
        simpleBlockItem(CDBlocks.CARVED_CABINET.get());
        simpleBlockItem(CDBlocks.TREATED_CABINET.get());
        simpleBlockItem(CDBlocks.LACQUERED_CABINET.get());
        simpleBlockItem(CDBlocks.GLOWING_CABINET.get());
        simpleBlockItem(CDBlocks.FROST_CABINET.get());
        simpleBlockItem(CDBlocks.RAINBOW_CABINET.get());
        simpleBlockItem(CDBlocks.END_CABINET.get());
        simpleBlockItem(CDBlocks.DEAD_CABINET.get());
        simpleBlockItem(CDBlocks.CINDERED_CABINET.get());
        simpleBlockItem(CDBlocks.SHADEWOOD_CABINET.get());
    }

}
