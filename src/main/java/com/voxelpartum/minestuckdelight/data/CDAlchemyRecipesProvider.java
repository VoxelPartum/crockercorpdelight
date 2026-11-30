package com.voxelpartum.minestuckdelight.data;

import com.mraof.minestuck.api.alchemy.recipe.GristCostRecipeBuilder;
import com.mraof.minestuck.api.alchemy.recipe.combination.CombinationRecipeBuilder;
import com.mraof.minestuck.item.MSItems;
import com.voxelpartum.minestuckdelight.block.CDTreeBlocks;
import com.voxelpartum.minestuckdelight.item.CDItems;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

import static com.mraof.minestuck.api.alchemy.GristTypes.*;

public class CDAlchemyRecipesProvider {

    public static void buildRecipes(RecipeOutput output){

        CombinationRecipeBuilder.of(CDTreeBlocks.DARK_SAPLING_ITEM.get()).input(ItemTags.SAPLINGS).or().input(MSItems.GRIMOIRE).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_SAPLING_ITEM.get()).grist(BUILD, 16).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_LOG_ITEM.get()).grist(BUILD, 8).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_WOOD_ITEM.get()).grist(BUILD, 8).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.STRIPPED_DARK_LOG_ITEM.get()).grist(BUILD, 8).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.STRIPPED_DARK_WOOD_ITEM.get()).grist(BUILD, 8).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_PLANKS_ITEM.get()).grist(BUILD, 2).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_PLANKS_STAIR_ITEM.get()).grist(BUILD, 3).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_PLANKS_SLAB_ITEM.get()).grist(BUILD, 1).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_PLANKS_FENCE_ITEM.get()).grist(BUILD, 3).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_PLANKS_FENCE_GATE_ITEM.get()).grist(BUILD, 8).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_PLANKS_DOOR_ITEM.get()).grist(BUILD, 4).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_PLANKS_TRAPDOOR_ITEM.get()).grist(BUILD, 6).build(output);
        GristCostRecipeBuilder.of(CDTreeBlocks.DARK_LEAVES_ITEM.get()).grist(BUILD, 1).build(output);

        CombinationRecipeBuilder.of(CDItems.CHESS_PIECE.get()).input(Tags.Items.NUGGETS).and().input(MSItems.CHESSBOARD).build(output);
        GristCostRecipeBuilder.of(CDItems.CHESS_PIECE.get()).grist(BUILD, 1).build(output);

        CombinationRecipeBuilder.of(CDItems.DOG_MOULD.get()).input(Items.BONE).and().input(ItemTags.TRIM_TEMPLATES).build(output);
        GristCostRecipeBuilder.of(CDItems.DOG_MOULD.get()).grist(TAR, 15).grist(SHALE, 20).grist(CHALK, 20).grist(RUST, 36).build(output);

        GristCostRecipeBuilder.of(CDItems.CORGI_CANDY.get()).grist(AMBER, 10).grist(IODINE, 5).build(output);
        GristCostRecipeBuilder.of(CDItems.SCOTTY_DOG.get()).grist(TAR, 15).grist(AMBER, 10).grist(IODINE, 5).build(output);

        CombinationRecipeBuilder.of(CDItems.INSTANT_CAKE_MIX.get()).input(MSItems.BARBASOL_BOMB).and().input(Items.COCOA_BEANS).build(output);
        GristCostRecipeBuilder.of(CDItems.INSTANT_CAKE_MIX.get()).grist(IODINE, 50).grist(AMBER, 80).grist(TAR, 10).build(output);

        GristCostRecipeBuilder.of(CDItems.CONTINUE.get()).grist(BUILD, 1000).grist(ZILLIUM, 1).build(output);

    }

}
