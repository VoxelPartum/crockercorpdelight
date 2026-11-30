package com.voxelpartum.minestuckdelight.item;

import com.mraof.minestuck.item.MSItems;
import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import com.voxelpartum.minestuckdelight.block.CDTreeBlocks;
import com.voxelpartum.minestuckdelight.compat.CDCompatUtils;
import com.voxelpartum.minestuckdelight.compat.extra_delight.EDCompat;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CDCreativeTab {

    public static DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CrockercorpDelight.MOD_ID);

    public static final Supplier<CreativeModeTab> MAIN = REGISTER.register("main", ()-> CreativeModeTab.builder()
            .title(Component.translatable("crockercorpdelight.item_group_main")).icon(() -> new ItemStack(MSItems.CROCKER_SPOON.get())).displayItems(CDCreativeTab::buildMain).build());

    private static void buildMain(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output){

        for(Supplier<Item> item : CDItems.CREATIVE_TAB_ITEMS){
            output.accept(item.get());
        }

        output.accept(CDTreeBlocks.DARK_LOG_ITEM.get());
        output.accept(CDTreeBlocks.DARK_WOOD_ITEM.get());
        output.accept(CDTreeBlocks.STRIPPED_DARK_LOG_ITEM.get());
        output.accept(CDTreeBlocks.STRIPPED_DARK_WOOD_ITEM.get());
        output.accept(CDTreeBlocks.DARK_PLANKS_ITEM.get());
        output.accept(CDTreeBlocks.DARK_PLANKS_SLAB_ITEM.get());
        output.accept(CDTreeBlocks.DARK_PLANKS_STAIR_ITEM.get());
        output.accept(CDTreeBlocks.DARK_PLANKS_FENCE_ITEM.get());
        output.accept(CDTreeBlocks.DARK_PLANKS_FENCE_GATE_ITEM.get());
        output.accept(CDTreeBlocks.DARK_PLANKS_DOOR_ITEM.get());
        output.accept(CDTreeBlocks.DARK_PLANKS_TRAPDOOR_ITEM.get());
        output.accept(CDTreeBlocks.DARK_LEAVES_ITEM.get());
        output.accept(CDTreeBlocks.DARK_SAPLING_ITEM.get());

        if (CDCompatUtils.isLoaded("extradelight")){
            for(DeferredItem<Item> cabinetItem : EDCompat.COUNTERTOP_ITEMS){
                output.accept(cabinetItem);
            }
        }

    }

}
