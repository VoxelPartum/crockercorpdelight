package com.voxelpartum.minestuckdelight.item;

import com.google.common.collect.Sets;
import com.mraof.minestuck.effects.MSEffects;
import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import com.voxelpartum.minestuckdelight.block.CDBlocks;
import com.voxelpartum.minestuckdelight.util.CDSoundEvents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.registry.ModEffects;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Supplier;

import static vectorwing.farmersdelight.common.registry.ModItems.*;

public class CDItems {

    public static final DeferredRegister<Item> REGISTER = DeferredRegister.createItems(CrockercorpDelight.MOD_ID);
    public static final LinkedHashSet<Supplier<Item>> CREATIVE_TAB_ITEMS = Sets.newLinkedHashSet();

    public static final List<Supplier<Item>> CABINET_ITEMS = new ArrayList<Supplier<Item>>();

    public static final Supplier<Item> DOG_MOULD = registerWithTab("dog_mould", () ->
            new Item(new Item.Properties().stacksTo(1)));

    public static final Supplier<Item> CORGI_CANDY = registerWithTab("corgi_candy",
            () -> new ConsumableItem(foodItem((new FoodProperties.Builder())
                    .nutrition(2).saturationModifier(0.05f).usingConvertsTo(CDItems.DOG_MOULD.get()).build())));

    public static final Supplier<Item> SCOTTY_DOG = registerWithTab("scotty_dog",
            () -> new ConsumableItem(foodItem((new FoodProperties.Builder())
                    .nutrition(3).saturationModifier(0.1f).usingConvertsTo(CDItems.DOG_MOULD.get()).build())));

    public static final Supplier<Item> CHESS_PIECE = registerWithTab("chess_piece",
            () -> new CDConsumableItem(new Item.Properties()
                    .food(new FoodProperties.Builder().nutrition(0).saturationModifier(0.0f).build()),
                    CDSoundEvents.CHESS_CRUNCH.get(), UseAnim.EAT));

    public static final Supplier<Item> BILESLAW = registerWithTab("bileslaw",
            () -> new ConsumableItem(bowlFoodItem((new FoodProperties.Builder())
                    .nutrition(10).saturationModifier(0.6f)
                    .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1200,0,false,false),1f)
                    .build()), true));

    public static final Supplier<Item> GRASSHOPPER_SALSA = registerWithTab("grasshopper_salsa",
            () -> new ConsumableItem(bowlFoodItem((new FoodProperties.Builder())
                    .nutrition(11).saturationModifier(0.75f)
                    .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800,0,false,false),1f)
                    .build()), true));

    public static final Supplier<Item> STRAWBERRY_MILKSHAKE = registerWithTab("strawberry_milkshake",
            () -> new HoneyBottleItem(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).food(Foods.HONEY_BOTTLE).stacksTo(16)));

    //maybe make this give you some random number of negative effects.
    public static final Supplier<Item> MIND_HONEY = registerWithTab("mind_honey",
            ()-> new CDConsumableItem(drinkItem().food(
                    (new FoodProperties.Builder()).nutrition(7).saturationModifier(0.05F).alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.POISON, 600, 0), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 900, 0), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.WEAKNESS, 600, 0), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 900, 0), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600, 0), 1.0F)
                            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 900, 0), 1.0F)
                            .build()), false, SoundEvents.HONEY_DRINK, UseAnim.DRINK));

    public static final Supplier<Item> SOPOR_ELIXIR = registerWithTab("sopor_elixir",
            ()-> new CDConsumableItem(drinkItem().food(
                    (new FoodProperties.Builder()).nutrition(7).saturationModifier(0.55F).alwaysEdible()
                            .effect(() -> new MobEffectInstance(MSEffects.SOPOR_SICKNESS, 1000, 0), 1.0F)
                            .build()), false, SoundEvents.HONEY_DRINK, UseAnim.DRINK));

    public static final Supplier<Item> WICKED_ELIXIR = registerWithTab("wicked_elixir",
            ()-> new CDConsumableItem(drinkItem().food(
                    (new FoodProperties.Builder()).nutrition(8).saturationModifier(0.65F).alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1000, 1), 1.0F)
                            .effect(() -> new MobEffectInstance(MSEffects.SOPOR_SICKNESS, 1000, 1), 1.0F)
                            .build()), false, SoundEvents.GENERIC_DRINK, UseAnim.DRINK));

    public static final Supplier<Item> INSTANT_CAKE_MIX = registerWithTab("instant_cake_mix", () -> new Item(new Item.Properties()));

    public static final Supplier<Item> INSTANT_CAKE = registerWithTab("instant_cake",
            () -> new CDConsumableItem(new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(4)
                    .food(new FoodProperties.Builder().nutrition(14).saturationModifier(0.28f).build()),
                    SoundEvents.GENERIC_EAT, UseAnim.EAT));

    public static final Supplier<Item> CONTINUE = registerWithTab("continue",
            () -> new ContinueItem(new Item.Properties().stacksTo(16)
                    .food(new FoodProperties.Builder().nutrition(20).saturationModifier(1f).fast().build()),
                    SoundEvents.GENERIC_EAT, UseAnim.EAT));

    public static final Supplier<Item> DARK_CANDY = registerWithTab("dark_candy",
            () -> new CDConsumableItem(new Item.Properties().stacksTo(3)
                    .food(new FoodProperties.Builder().nutrition(5).saturationModifier(1f).fast().build()),
                    SoundEvents.GENERIC_EAT, UseAnim.EAT));

    public static final Supplier<Item> APPLE_CAKE_SLICE = registerWithTab("apple_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast().build())));
    public static final Supplier<Item> BLUE_CAKE_SLICE = registerWithTab("blue_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast().effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 150, 0), 1).build())));
    public static final Supplier<Item> COLD_CAKE_SLICE = registerWithTab("cold_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast()
                    .effect(() -> new MobEffectInstance(MobEffects.WEAKNESS, 200, 0), 1)
                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 0), 1)
                    .build())));

    public static final Supplier<Item> RED_CAKE_SLICE = registerWithTab("red_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast().build())));

    public static final Supplier<Item> HOT_CAKE_SLICE = registerWithTab("hot_cake_slice",
            () -> new HotCakeSliceItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast().build())));

    public static final Supplier<Item> REVERSE_CAKE_SLICE = registerWithTab("reverse_cake_slice",
            () -> new HotCakeSliceItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast().build())));

    public static final Supplier<Item> FUCHSIA_CAKE_SLICE = registerWithTab("fuchsia_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(3).saturationModifier(0.25F).fast()
                    .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 350, 1),1)
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 150, 0),1)
                    .build())));

    public static final Supplier<Item> NEGATIVE_CAKE_SLICE = registerWithTab("negative_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast()
                    .effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 300, 0),1)
                    .effect(() -> new MobEffectInstance(MobEffects.INVISIBILITY, 250, 0),1)
                    .build())));

    public static final Supplier<Item> CARROT_CAKE_SLICE = registerWithTab("carrot_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast()
                    .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 200, 0),1)
                    .build())));

    public static final Supplier<Item> MOON_CAKE_SLICE = registerWithTab("moon_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast().build())));

    public static final Supplier<Item> CHOCOLATEY_CAKE_SLICE = registerWithTab("chocolatey_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast().build())));

    public static final Supplier<Item> PAN_CAKE_SLICE = registerWithTab("pan_cake_slice",
            () -> new ConsumableItem(foodItem(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1F).fast().build())));

    //BlockItems
    public static final Supplier<Item> BREATH_CABINET = registerCabinet("breath_cabinet",
            () -> new BlockItem(CDBlocks.BREATH_CABINET.get(), basicItem()));
    public static final Supplier<Item> LIFE_CABINET = registerCabinet("life_cabinet",
            () -> new BlockItem(CDBlocks.LIFE_CABINET.get(), basicItem()));
    public static final Supplier<Item> LIGHT_CABINET = registerCabinet("light_cabinet",
            () -> new BlockItem(CDBlocks.LIGHT_CABINET.get(), basicItem()));
    public static final Supplier<Item> TIME_CABINET = registerCabinet("time_cabinet",
            () -> new BlockItem(CDBlocks.TIME_CABINET.get(), basicItem()));
    public static final Supplier<Item> HEART_CABINET = registerCabinet("heart_cabinet",
            () -> new BlockItem(CDBlocks.HEART_CABINET.get(), basicItem()));
    public static final Supplier<Item> RAGE_CABINET = registerCabinet("rage_cabinet",
            () -> new BlockItem(CDBlocks.RAGE_CABINET.get(), basicItem()));
    public static final Supplier<Item> BLOOD_CABINET = registerCabinet("blood_cabinet",
            () -> new BlockItem(CDBlocks.BLOOD_CABINET.get(), basicItem()));
    public static final Supplier<Item> DOOM_CABINET = registerCabinet("doom_cabinet",
            () -> new BlockItem(CDBlocks.DOOM_CABINET.get(), basicItem()));
    public static final Supplier<Item> VOID_CABINET = registerWithTab("void_cabinet",
            () -> new BlockItem(CDBlocks.VOID_CABINET.get(), basicItem()));
    public static final Supplier<Item> SPACE_CABINET = registerCabinet("space_cabinet",
            () -> new BlockItem(CDBlocks.SPACE_CABINET.get(), basicItem()));
    public static final Supplier<Item> MIND_CABINET = registerCabinet("mind_cabinet",
            () -> new BlockItem(CDBlocks.MIND_CABINET.get(), basicItem()));
    public static final Supplier<Item> HOPE_CABINET = registerCabinet("hope_cabinet",
            () -> new BlockItem(CDBlocks.HOPE_CABINET.get(), basicItem()));
    public static final Supplier<Item> CARVED_CABINET = registerCabinet("carved_cabinet",
            () -> new BlockItem(CDBlocks.CARVED_CABINET.get(), basicItem()));
    public static final Supplier<Item> TREATED_CABINET = registerCabinet("treated_cabinet",
            () -> new BlockItem(CDBlocks.TREATED_CABINET.get(), basicItem()));
    public static final Supplier<Item> LACQUERED_CABINET = registerCabinet("lacquered_cabinet",
            () -> new BlockItem(CDBlocks.LACQUERED_CABINET.get(), basicItem()));
    public static final Supplier<Item> GLOWING_CABINET = registerCabinet("glowing_cabinet",
            () -> new BlockItem(CDBlocks.GLOWING_CABINET.get(), basicItem()));
    public static final Supplier<Item> FROST_CABINET = registerCabinet("frost_cabinet",
            () -> new BlockItem(CDBlocks.FROST_CABINET.get(), basicItem()));
    public static final Supplier<Item> RAINBOW_CABINET = registerCabinet("rainbow_cabinet",
            () -> new BlockItem(CDBlocks.RAINBOW_CABINET.get(), basicItem()));
    public static final Supplier<Item> END_CABINET = registerCabinet("end_cabinet",
            () -> new BlockItem(CDBlocks.END_CABINET.get(), basicItem()));
    public static final Supplier<Item> DEAD_CABINET = registerCabinet("dead_cabinet",
            () -> new BlockItem(CDBlocks.DEAD_CABINET.get(), basicItem()));
    public static final Supplier<Item> CINDERED_CABINET = registerCabinet("cindered_cabinet",
            () -> new BlockItem(CDBlocks.CINDERED_CABINET.get(), basicItem()));
    public static final Supplier<Item> SHADEWOOD_CABINET = registerCabinet("shadewood_cabinet",
            () -> new BlockItem(CDBlocks.SHADEWOOD_CABINET.get(), basicItem()));

    public static Supplier<Item> registerCabinet(final String name, final Supplier<Item> supplier){
        Supplier<Item> block = REGISTER.register(name, supplier);
        CABINET_ITEMS.add(block);
        CREATIVE_TAB_ITEMS.add(block);
        return block;
    }

    public static Supplier<Item> registerWithTab(final String name, final Supplier<Item> supplier) {
        Supplier<Item> block = REGISTER.register(name, supplier);
        CREATIVE_TAB_ITEMS.add(block);
        return block;
    }

}
