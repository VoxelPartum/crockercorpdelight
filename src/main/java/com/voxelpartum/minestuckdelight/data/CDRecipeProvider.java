package com.voxelpartum.minestuckdelight.data;

import com.mraof.minestuck.block.AspectTreeBlocks;
import com.mraof.minestuck.item.MSItems;
import com.mraof.minestuck.util.MSTags;
import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import com.voxelpartum.minestuckdelight.block.CDTreeBlocks;
import com.voxelpartum.minestuckdelight.compat.extra_delight.EDCompat;
import com.voxelpartum.minestuckdelight.item.CDItems;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import static vectorwing.farmersdelight.data.recipe.CuttingRecipes.*;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class CDRecipeProvider extends RecipeProvider {
    public CDRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output){

        CDAlchemyRecipesProvider.buildRecipes(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), 4)
                .unlockedBy("has_"+id(CDTreeBlocks.DARK_LOG_ITEM.get()).getPath(), has(CDTreeBlocks.DARK_LOG_ITEM))
                .requires(CDTreeBlocks.DARK_LOG_ITEM).save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.DARK_WOOD_ITEM.get(), 3)
                .pattern("LL")
                .pattern("LL")
                .define('L', CDTreeBlocks.DARK_LOG_ITEM)
                .unlockedBy("has_"+CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), has(CDTreeBlocks.DARK_PLANKS_ITEM.asItem()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.STRIPPED_DARK_WOOD_ITEM.get(), 3)
                .pattern("LL")
                .pattern("LL")
                .define('L', CDTreeBlocks.STRIPPED_DARK_LOG_ITEM)
                .unlockedBy("has_"+CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), has(CDTreeBlocks.DARK_PLANKS_ITEM.asItem()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.DARK_PLANKS_SLAB_ITEM.get(), 6)
                .pattern("PPP")
                .define('P', CDTreeBlocks.DARK_PLANKS_ITEM)
                .unlockedBy("has_"+CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), has(CDTreeBlocks.DARK_PLANKS_ITEM.asItem()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.DARK_PLANKS_STAIR_ITEM.get(), 4)
                .pattern("P  ")
                .pattern("PP ")
                .pattern("PPP")
                .define('P', CDTreeBlocks.DARK_PLANKS_ITEM)
                .unlockedBy("has_"+CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), has(CDTreeBlocks.DARK_PLANKS_ITEM.asItem()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.DARK_PLANKS_FENCE_ITEM.get(), 3)
                .pattern("PSP")
                .pattern("PSP")
                .define('P', CDTreeBlocks.DARK_PLANKS_ITEM)
                .define('S', Items.STICK)
                .unlockedBy("has_"+CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), has(CDTreeBlocks.DARK_PLANKS_ITEM.asItem()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.DARK_PLANKS_FENCE_GATE_ITEM.get())
                .pattern("SPS")
                .pattern("SPS")
                .define('P', CDTreeBlocks.DARK_PLANKS_ITEM)
                .define('S', Items.STICK)
                .unlockedBy("has_"+CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), has(CDTreeBlocks.DARK_PLANKS_ITEM.asItem()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.DARK_PLANKS_DOOR_ITEM.get(), 3)
                .pattern("PP")
                .pattern("PP")
                .pattern("PP")
                .define('P', CDTreeBlocks.DARK_PLANKS_ITEM)
                .unlockedBy("has_"+CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), has(CDTreeBlocks.DARK_PLANKS_ITEM.asItem()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, CDTreeBlocks.DARK_PLANKS_TRAPDOOR_ITEM.get(), 2)
                .pattern("PPP")
                .pattern("PPP")
                .define('P', CDTreeBlocks.DARK_PLANKS_ITEM)
                .unlockedBy("has_"+CDTreeBlocks.DARK_PLANKS_ITEM.asItem(), has(CDTreeBlocks.DARK_PLANKS_ITEM.asItem()))
                .save(output);

        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(CDTreeBlocks.DARK_PLANKS_DOOR_ITEM), AXES, CDTreeBlocks.DARK_PLANKS_ITEM.get()).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(CDTreeBlocks.DARK_PLANKS_TRAPDOOR_ITEM), AXES, CDTreeBlocks.DARK_PLANKS_ITEM.get()).save(output);

        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(CDTreeBlocks.DARK_LOG_ITEM), AXES_STRIP, CDTreeBlocks.STRIPPED_DARK_LOG_ITEM.get())
                .addResult(ModItems.TREE_BARK.get())
                .addSound(SoundEvents.AXE_STRIP)
                .save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(CDTreeBlocks.DARK_WOOD_ITEM), AXES_STRIP, CDTreeBlocks.STRIPPED_DARK_WOOD_ITEM.get())
                .addResult(ModItems.TREE_BARK.get())
                .addSound(SoundEvents.AXE_STRIP)
                .save(output);;

        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.APPLE_CAKE), KNIVES, CDItems.APPLE_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.BLUE_CAKE), KNIVES, CDItems.BLUE_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.COLD_CAKE), KNIVES, CDItems.COLD_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.RED_CAKE), KNIVES, CDItems.RED_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.HOT_CAKE), KNIVES, CDItems.HOT_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.REVERSE_CAKE), KNIVES, CDItems.REVERSE_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.FUCHSIA_CAKE), KNIVES, CDItems.FUCHSIA_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.NEGATIVE_CAKE), KNIVES, CDItems.NEGATIVE_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.CARROT_CAKE), KNIVES, CDItems.CARROT_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.CHOCOLATEY_CAKE), KNIVES, CDItems.CHOCOLATEY_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.MOON_CAKE), KNIVES, CDItems.MOON_CAKE_SLICE.get(), 7).save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MSItems.PAN_CAKE), KNIVES, CDItems.PAN_CAKE_SLICE.get(), 7).save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(MSItems.JAR_OF_BUGS.get(), 1, 100, 0.35f, Items.GLASS_BOTTLE)
                .addIngredient(MSTags.Items.BUGS)
                .addIngredient(MSTags.Items.BUGS)
                .addIngredient(MSTags.Items.BUGS)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(MSItems.CANDY_CORN.get(), 8, 100, 0.35f)
                .addIngredient(Items.ORANGE_DYE)
                .addIngredient(Items.YELLOW_DYE)
                .addIngredient(Items.WHITE_DYE)
                .addIngredient(Items.SUGAR)
                .addIngredient(Items.HONEY_BOTTLE, 2)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(MSItems.SOPOR_SLIME_PIE.get(), 1, 100, 0.35f, ModItems.PIE_CRUST.get())
                .addIngredient(MSItems.BATTERY)
                .addIngredient(Items.SLIME_BALL)
                .addIngredient(Items.SUSPICIOUS_STEW)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(MSItems.GRUB_SAUCE.get(), 2, 100, 0.35f, Items.PAPER)
                .addIngredient(MSTags.Items.BUGS)
                .addIngredient(MSTags.Items.BUGS)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.CORGI_CANDY.get(), 1, 100, 0.35f, CDItems.DOG_MOULD.get())
                .addIngredient(MSItems.IODINE_LICORICE, 2)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.SCOTTY_DOG.get(), 1, 100, 0.35f, CDItems.DOG_MOULD.get())
                .addIngredient(MSItems.IODINE_LICORICE, 2)
                .addIngredient(MSItems.TAR_LICORICE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.BILESLAW.get(), 1, 200, 1f)
                .addIngredient(CommonTags.Items.CROPS_CABBAGE)
                .addIngredient(CommonTags.Items.CROPS_CABBAGE)
                .addIngredient(Items.CARROT)
                .addIngredient(MSTags.Items.BUGS)
                .addIngredient(MSItems.GRUB_SAUCE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.GRASSHOPPER_SALSA.get(), 1, 200, 1f)
                .addIngredient(MSItems.GRASSHOPPER, 2)
                .addIngredient(CommonTags.Items.CROPS_ONION)
                .addIngredient(ModItems.TOMATO_SAUCE.get())
                .addIngredient(MSItems.GRUB_SAUCE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.STRAWBERRY_MILKSHAKE.get(), 2, 100, 0.35f, Items.GLASS_BOTTLE)
                .addIngredient(MSItems.STRAWBERRY_CHUNK)
                .addIngredient(Items.ICE)
                .addIngredient(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "foods/milk")))
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.MIND_HONEY.get(), 1, 100, 0.35f, Items.GLASS_BOTTLE)
                .addIngredient(MSItems.BATTERY)
                .addIngredient(Items.HONEY_BOTTLE)
                .addIngredient(MSItems.RAW_URANIUM)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.SOPOR_ELIXIR.get(), 1, 100, 0.35f, Items.GLASS_BOTTLE)
                .addIngredient(MSItems.BATTERY)
                .addIngredient(Items.SLIME_BALL)
                .addIngredient(Items.SUSPICIOUS_STEW)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CDItems.WICKED_ELIXIR.get()).unlockedBy("has_faygo", has(MSTags.Items.FAYGO))
                .unlockedBy("has_sopor_elixir", has(CDItems.SOPOR_ELIXIR.get())).requires(MSTags.Items.FAYGO)
                .requires(CDItems.SOPOR_ELIXIR.get()).save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.INSTANT_CAKE.get(), 1, 300, 1.0f, Items.BUCKET)
                .addIngredient(CDItems.INSTANT_CAKE_MIX.get())
                .addIngredient(Items.EGG)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(CDItems.CONTINUE.get(), 1, 600, 2.0f)
                .addIngredient(MSTags.Items.GRIST_CANDY)
                .addIngredient(MSItems.CUEBALL)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.BREATH_CABINET, AspectTreeBlocks.BREATH_ASPECT_SLAB, AspectTreeBlocks.BREATH_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.LIFE_CABINET, AspectTreeBlocks.LIFE_ASPECT_SLAB, AspectTreeBlocks.LIFE_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.LIGHT_CABINET, AspectTreeBlocks.LIGHT_ASPECT_SLAB, AspectTreeBlocks.LIGHT_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.TIME_CABINET, AspectTreeBlocks.TIME_ASPECT_SLAB, AspectTreeBlocks.TIME_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.HEART_CABINET, AspectTreeBlocks.HEART_ASPECT_SLAB, AspectTreeBlocks.HEART_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.RAGE_CABINET, AspectTreeBlocks.RAGE_ASPECT_SLAB, AspectTreeBlocks.RAGE_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.BLOOD_CABINET, AspectTreeBlocks.BLOOD_ASPECT_SLAB, AspectTreeBlocks.BLOOD_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.DOOM_CABINET, AspectTreeBlocks.DOOM_ASPECT_SLAB, AspectTreeBlocks.DOOM_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.VOID_CABINET, AspectTreeBlocks.VOID_ASPECT_SLAB, AspectTreeBlocks.VOID_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.SPACE_CABINET, AspectTreeBlocks.SPACE_ASPECT_SLAB, AspectTreeBlocks.SPACE_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.MIND_CABINET, AspectTreeBlocks.MIND_ASPECT_SLAB, AspectTreeBlocks.MIND_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.HOPE_CABINET, AspectTreeBlocks.HOPE_ASPECT_SLAB, AspectTreeBlocks.HOPE_ASPECT_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.CARVED_CABINET, MSItems.CARVED_SLAB, MSItems.CARVED_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.TREATED_CABINET, MSItems.TREATED_PLANKS_SLAB, MSItems.TREATED_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.LACQUERED_CABINET, MSItems.LACQUERED_SLAB, MSItems.LACQUERED_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.GLOWING_CABINET, MSItems.GLOWING_SLAB, MSItems.GLOWING_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.FROST_CABINET, MSItems.FROST_SLAB, MSItems.FROST_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.RAINBOW_CABINET, MSItems.RAINBOW_SLAB, MSItems.RAINBOW_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.END_CABINET, MSItems.END_SLAB, MSItems.END_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.DEAD_CABINET, MSItems.DEAD_SLAB, MSItems.DEAD_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.CINDERED_CABINET, MSItems.CINDERED_SLAB, MSItems.CINDERED_TRAPDOOR, output);
        cabinetBlock(RecipeCategory.BUILDING_BLOCKS, CDItems.SHADEWOOD_CABINET, MSItems.SHADEWOOD_SLAB, MSItems.SHADEWOOD_TRAPDOOR, output);

        for(int i=0; i<CDItems.CABINET_ITEMS.size(); i++){
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EDCompat.COUNTERTOP_ITEMS.get(i)).unlockedBy(CDItems.CABINET_ITEMS.get(i).toString(),
                    InventoryChangeTrigger.TriggerInstance.hasItems(CDItems.CABINET_ITEMS.get(i).get())).requires(CDItems.CABINET_ITEMS.get(i).get()).save(output);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, CDItems.CABINET_ITEMS.get(i).get()).unlockedBy(EDCompat.COUNTERTOP_ITEMS.get(i).asItem().toString(),
                            InventoryChangeTrigger.TriggerInstance.hasItems(EDCompat.COUNTERTOP_ITEMS.get(i).get())).requires(EDCompat.COUNTERTOP_ITEMS.get(i).get())
                    .save(output, ResourceLocation.fromNamespaceAndPath(CrockercorpDelight.MOD_ID, BuiltInRegistries.ITEM.getKey(CDItems.CABINET_ITEMS.get(i).get().asItem()).getPath()+"_from_countertop"));
        }

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EDCompat.COUNTERTOP_ITEMS.getLast()).unlockedBy(CDItems.VOID_CABINET.get().toString()+"_from_cabinet",
                InventoryChangeTrigger.TriggerInstance.hasItems(CDItems.VOID_CABINET.get())).requires(CDItems.VOID_CABINET.get()).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, CDItems.VOID_CABINET.get()).unlockedBy(EDCompat.COUNTERTOP_ITEMS.getLast().asItem().toString(),
                        InventoryChangeTrigger.TriggerInstance.hasItems(EDCompat.COUNTERTOP_ITEMS.getLast().get())).requires(EDCompat.COUNTERTOP_ITEMS.getLast().get())
                .save(output, ResourceLocation.fromNamespaceAndPath(CrockercorpDelight.MOD_ID, BuiltInRegistries.ITEM.getKey(CDItems.VOID_CABINET.get().asItem()).getPath()+"_from_countertop"));

    }

    public static void cabinetBlock (RecipeCategory category, Supplier<Item> resultItem, ItemLike slabType, ItemLike trapdoorType, RecipeOutput output){
        ShapedRecipeBuilder.shaped(category, resultItem.get())
                .pattern("___")
                .pattern("# #")
                .pattern("___")
                .define('_', slabType)
                .define('#', trapdoorType)
                .unlockedBy("has_"+trapdoorType.asItem().toString(), has(trapdoorType))
                .save(output);
    }

    private static ResourceLocation id(ItemLike item)
    {
        return Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item.asItem()));
    }

}
