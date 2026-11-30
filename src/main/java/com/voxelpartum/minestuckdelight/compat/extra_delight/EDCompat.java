package com.voxelpartum.minestuckdelight.compat.extra_delight;

import com.lance5057.extradelight.ExtraDelightBlockEntities;
import com.lance5057.extradelight.blocks.countercabinet.CounterCabinetBlock;
import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@EventBusSubscriber(modid = CrockercorpDelight.MOD_ID)
public class EDCompat {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CrockercorpDelight.MOD_ID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CrockercorpDelight.MOD_ID);

    public static enum MOST_ASPECT_WOODS{
        breath, life, light, time, heart, rage, blood, doom, space, mind, hope,
        carved, treated, lacquered, glowing, frost, rainbow, end, dead, cindered, shadewood
    };

    public static final List<DeferredBlock<Block>> COUNTERTOPS = new ArrayList<DeferredBlock<Block>>();
    public static final List<DeferredItem<Item>> COUNTERTOP_ITEMS = new ArrayList<DeferredItem<Item>>();


    public static void setup(){

        registerAllWood("counter_cabinet", CounterCabinetBlock::new, COUNTERTOPS, COUNTERTOP_ITEMS);

    }

    public static void registerAllWood(String name, Supplier<? extends Block> block, List<DeferredBlock<Block>> blocks,
                                       List<DeferredItem<Item>> items) {
        for (MOST_ASPECT_WOODS w : MOST_ASPECT_WOODS.values()) {
            DeferredBlock<Block> b = BLOCKS.register(w.toString() + "_" + name, block);
            DeferredItem<Item> t = ITEMS.register(w.toString() + "_" + name,
                    () -> new BlockItem(b.get(), new Item.Properties()));

            blocks.add(b);
            items.add(t);
        }
        //stupid reserved words.........
        DeferredBlock<Block> VOID_COUNTERTOP = BLOCKS.register("void_" + name, block);
        DeferredItem<Item> VOID_COUNTERTOP_ITEM = ITEMS.register("void_" + name,
                () -> new BlockItem(VOID_COUNTERTOP.get(), new Item.Properties()));

        blocks.add(VOID_COUNTERTOP);
        items.add(VOID_COUNTERTOP_ITEM);
    }

    @SubscribeEvent
    public static void addCounterCabinetBlockEntities(BlockEntityTypeAddBlocksEvent event){
        for(DeferredBlock<Block> counter : COUNTERTOPS){
            event.modify(ExtraDelightBlockEntities.COUNTER_CABINET_BLOCK.get(), counter.get());
        }
    }

}
