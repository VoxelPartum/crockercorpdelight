package com.voxelpartum.minestuckdelight.compat.extra_delight;

import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import com.voxelpartum.minestuckdelight.block.CDBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@EventBusSubscriber(modid = CrockercorpDelight.MOD_ID)
public class EDMissingItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CrockercorpDelight.MOD_ID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CrockercorpDelight.MOD_ID);

    public static final List<DeferredBlock<CabinetBlock>> COUNTERTOPS = new ArrayList<DeferredBlock<CabinetBlock>>();
    public static final List<DeferredItem<Item>> COUNTERTOP_ITEMS = new ArrayList<DeferredItem<Item>>();


    public static void setup(){

        registerAllWood("counter_cabinet", CDBlocks::createCabinetBlock, COUNTERTOPS, COUNTERTOP_ITEMS);

    }

    public static void registerAllWood(String name, Supplier<? extends Block> block, List<DeferredBlock<CabinetBlock>> blocks,
                                       List<DeferredItem<Item>> items) {
        for (EDCompat.MOST_ASPECT_WOODS w : EDCompat.MOST_ASPECT_WOODS.values()) {
            DeferredBlock<CabinetBlock> b = BLOCKS.register(w.toString() + "_" + name, CDBlocks::createCabinetBlock);
            DeferredItem<Item> t = ITEMS.register(w.toString() + "_" + name,
                    () -> new BlockItem(b.get(), new Item.Properties()));

            blocks.add(b);
            items.add(t);
        }
        //stupid reserved words.........
        DeferredBlock<CabinetBlock> VOID_COUNTERTOP = BLOCKS.register("void_" + name, CDBlocks::createCabinetBlock);
        DeferredItem<Item> VOID_COUNTERTOP_ITEM = ITEMS.register("void_" + name,
                () -> new BlockItem(VOID_COUNTERTOP.get(), new Item.Properties()));

        blocks.add(VOID_COUNTERTOP);
        items.add(VOID_COUNTERTOP_ITEM);
    }

    @SubscribeEvent
    public static void addCounterCabinetBlockEntities(BlockEntityTypeAddBlocksEvent event){
        for(DeferredBlock<CabinetBlock> counter : COUNTERTOPS){
            event.modify(ModBlockEntityTypes.CABINET.get(), counter.get());
        }
    }

}
