package com.voxelpartum.minestuckdelight.block;

import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

@EventBusSubscriber(modid = CrockercorpDelight.MOD_ID)
public class CDBlocks {

    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(CrockercorpDelight.MOD_ID);

    public static final DeferredBlock<CabinetBlock> BREATH_CABINET = REGISTER.register("breath_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> LIFE_CABINET = REGISTER.register("life_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> LIGHT_CABINET = REGISTER.register("light_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> TIME_CABINET = REGISTER.register("time_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> HEART_CABINET = REGISTER.register("heart_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> RAGE_CABINET = REGISTER.register("rage_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> BLOOD_CABINET = REGISTER.register("blood_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> DOOM_CABINET = REGISTER.register("doom_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> VOID_CABINET = REGISTER.register("void_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> SPACE_CABINET = REGISTER.register("space_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> MIND_CABINET = REGISTER.register("mind_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> HOPE_CABINET = REGISTER.register("hope_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> CARVED_CABINET = REGISTER.register("carved_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> TREATED_CABINET = REGISTER.register("treated_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> LACQUERED_CABINET = REGISTER.register("lacquered_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> GLOWING_CABINET = REGISTER.register("glowing_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> FROST_CABINET = REGISTER.register("frost_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> RAINBOW_CABINET = REGISTER.register("rainbow_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> END_CABINET = REGISTER.register("end_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> DEAD_CABINET = REGISTER.register("dead_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> CINDERED_CABINET = REGISTER.register("cindered_cabinet",
            CDBlocks::createCabinetBlock);
    public static final DeferredBlock<CabinetBlock> SHADEWOOD_CABINET = REGISTER.register("shadewood_cabinet",
            CDBlocks::createCabinetBlock);



    @SubscribeEvent
    public static void addCabinetBlockEntites(BlockEntityTypeAddBlocksEvent event){
        event.modify(ModBlockEntityTypes.CABINET.get(),
                BREATH_CABINET.get(),
                LIFE_CABINET.get(),
                LIGHT_CABINET.get(),
                TIME_CABINET.get(),
                HEART_CABINET.get(),
                RAGE_CABINET.get(),
                BLOOD_CABINET.get(),
                DOOM_CABINET.get(),
                VOID_CABINET.get(),
                SPACE_CABINET.get(),
                MIND_CABINET.get(),
                HOPE_CABINET.get(),
                CARVED_CABINET.get(),
                TREATED_CABINET.get(),
                LACQUERED_CABINET.get(),
                GLOWING_CABINET.get(),
                FROST_CABINET.get(),
                RAINBOW_CABINET.get(),
                END_CABINET.get(),
                DEAD_CABINET.get(),
                CINDERED_CABINET.get(),
                SHADEWOOD_CABINET.get());
    }

    public static CabinetBlock createCabinetBlock(){
        return new CabinetBlock(Block.Properties.ofFullCopy(Blocks.BARREL));
    }

}
