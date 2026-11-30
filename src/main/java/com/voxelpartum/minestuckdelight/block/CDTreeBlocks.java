package com.voxelpartum.minestuckdelight.block;

import com.mraof.minestuck.block.plant.FlammableLeavesBlock;
import com.mraof.minestuck.block.plant.FlammableLogBlock;
import com.mraof.minestuck.block.plant.StrippableFlammableLogBlock;
import com.voxelpartum.minestuckdelight.CrockercorpDelight;

import com.voxelpartum.minestuckdelight.world.CDFeatures;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Optional;

import static net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy;

public class CDTreeBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CrockercorpDelight.MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CrockercorpDelight.MOD_ID);

    public static final DeferredBlock<Block> STRIPPED_DARK_LOG = BLOCKS.register("stripped_dark_log", () -> new FlammableLogBlock(Block.Properties.of().mapColor(MapColor.COLOR_RED).ignitedByLava().instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredItem<Item> STRIPPED_DARK_LOG_ITEM = ITEMS.register("stripped_dark_log", () -> new BlockItem(STRIPPED_DARK_LOG.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredBlock<Block> STRIPPED_DARK_WOOD = BLOCKS.register("stripped_dark_wood", () -> new FlammableLogBlock(Block.Properties.of().mapColor(MapColor.COLOR_RED).ignitedByLava().instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredItem<Item> STRIPPED_DARK_WOOD_ITEM = ITEMS.register("stripped_dark_wood", () -> new BlockItem(STRIPPED_DARK_WOOD.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredBlock<Block> DARK_LOG = BLOCKS.register("dark_log", () -> new StrippableFlammableLogBlock(Block.Properties.of().mapColor(MapColor.WOOD).ignitedByLava().instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD), () -> STRIPPED_DARK_LOG.get().defaultBlockState()));
    public static final DeferredItem<Item> DARK_LOG_ITEM = ITEMS.register("dark_log", () -> new BlockItem(DARK_LOG.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredBlock<Block> DARK_WOOD = BLOCKS.register("dark_wood", () -> new StrippableFlammableLogBlock(Block.Properties.of().mapColor(MapColor.WOOD).ignitedByLava().instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD), () -> STRIPPED_DARK_WOOD.get().defaultBlockState()));
    public static final DeferredItem<Item> DARK_WOOD_ITEM = ITEMS.register("dark_wood", () -> new BlockItem(DARK_WOOD.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredBlock<Block> DARK_LEAVES = BLOCKS.register("dark_leaves", () -> new FlammableLeavesBlock(ofFullCopy(Blocks.AZALEA_LEAVES).mapColor(MapColor.COLOR_RED)));
    public static final DeferredItem<Item> DARK_LEAVES_ITEM = ITEMS.register("dark_leaves", () -> new BlockItem(DARK_LEAVES.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredBlock<Block> DARK_SAPLING = BLOCKS.register("dark_sapling",
            () -> new SaplingBlock(new TreeGrower(ResourceLocation.fromNamespaceAndPath(CrockercorpDelight.MOD_ID, "dark_leaves").toString(), Optional.empty(), Optional.of(CDFeatures.DARK_TREE), Optional.empty()), Block.Properties.of().mapColor(MapColor.PLANT).pushReaction(PushReaction.DESTROY).noCollission().randomTicks().strength(0).sound(SoundType.GRASS)));
    public static final DeferredItem<Item> DARK_SAPLING_ITEM = ITEMS.register("dark_sapling", () -> new BlockItem(DARK_SAPLING.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredBlock<Block> DARK_PLANKS = BLOCKS.register("dark_planks", () -> new Block(ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final DeferredItem<Item> DARK_PLANKS_ITEM = ITEMS.register("dark_planks", () -> new BlockItem(DARK_PLANKS.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredBlock<SlabBlock> DARK_PLANKS_SLAB = BLOCKS.register("dark_planks_slab", () -> new SlabBlock(ofFullCopy(Blocks.CRIMSON_SLAB)));
    public static final DeferredItem<Item> DARK_PLANKS_SLAB_ITEM = ITEMS.register("dark_planks_slab", () -> new BlockItem(DARK_PLANKS_SLAB.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredBlock<StairBlock> DARK_PLANKS_STAIR = BLOCKS.register("dark_planks_stairs", () -> new StairBlock(DARK_PLANKS.get().defaultBlockState(), ofFullCopy(Blocks.CRIMSON_STAIRS)));
    public static final DeferredItem<Item> DARK_PLANKS_STAIR_ITEM = ITEMS.register("dark_planks_stairs", () -> new BlockItem(DARK_PLANKS_STAIR.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredBlock<FenceBlock> DARK_PLANKS_FENCE = BLOCKS.register("dark_planks_fence", () -> new FenceBlock(ofFullCopy(Blocks.CRIMSON_FENCE)));
    public static final DeferredItem<Item> DARK_PLANKS_FENCE_ITEM = ITEMS.register("dark_planks_fence", () -> new BlockItem(DARK_PLANKS_FENCE.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredBlock<FenceGateBlock> DARK_PLANKS_FENCE_GATE = BLOCKS.register("dark_planks_fence_gate", () -> new FenceGateBlock(WoodType.CRIMSON, ofFullCopy(Blocks.CRIMSON_FENCE_GATE)));
    public static final DeferredItem<Item> DARK_PLANKS_FENCE_GATE_ITEM = ITEMS.register("dark_planks_fence_gate", () -> new BlockItem(DARK_PLANKS_FENCE_GATE.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredBlock<DoorBlock> DARK_PLANKS_DOOR = BLOCKS.register("dark_planks_door", () -> new DoorBlock(BlockSetType.CRIMSON, ofFullCopy(Blocks.CRIMSON_DOOR)));
    public static final DeferredItem<Item> DARK_PLANKS_DOOR_ITEM = ITEMS.register("dark_planks_door", () -> new BlockItem(DARK_PLANKS_DOOR.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredBlock<TrapDoorBlock> DARK_PLANKS_TRAPDOOR = BLOCKS.register("dark_planks_trapdoor", () -> new TrapDoorBlock(BlockSetType.CRIMSON, ofFullCopy(Blocks.CRIMSON_DOOR)));
    public static final DeferredItem<Item> DARK_PLANKS_TRAPDOOR_ITEM = ITEMS.register("dark_planks_trapdoor", () -> new BlockItem(DARK_PLANKS_TRAPDOOR.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));

}
