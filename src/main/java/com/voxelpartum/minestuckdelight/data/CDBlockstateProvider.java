package com.voxelpartum.minestuckdelight.data;

import com.voxelpartum.minestuckdelight.block.CDBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import vectorwing.farmersdelight.common.block.CabinetBlock;


import static com.voxelpartum.minestuckdelight.CrockercorpDelight.MOD_ID;

public class CDBlockstateProvider extends BlockStateProvider {

    public CDBlockstateProvider(PackOutput output, ExistingFileHelper helper){
        super(output, MOD_ID, helper);

    }

    @Override
    protected void registerStatesAndModels() {

        cabinetBlock(CDBlocks.BREATH_CABINET.get(), "breath");
        cabinetBlock(CDBlocks.LIFE_CABINET.get(), "life");
        cabinetBlock(CDBlocks.LIGHT_CABINET.get(), "light");
        cabinetBlock(CDBlocks.TIME_CABINET.get(), "time");
        cabinetBlock(CDBlocks.HEART_CABINET.get(), "heart");
        cabinetBlock(CDBlocks.RAGE_CABINET.get(), "rage");
        cabinetBlock(CDBlocks.BLOOD_CABINET.get(), "blood");
        cabinetBlock(CDBlocks.DOOM_CABINET.get(), "doom");
        cabinetBlock(CDBlocks.VOID_CABINET.get(), "void");
        cabinetBlock(CDBlocks.SPACE_CABINET.get(), "space");
        cabinetBlock(CDBlocks.MIND_CABINET.get(), "mind");
        cabinetBlock(CDBlocks.HOPE_CABINET.get(), "hope");
        cabinetBlock(CDBlocks.CARVED_CABINET.get(), "carved");
        cabinetBlock(CDBlocks.TREATED_CABINET.get(), "treated");
        cabinetBlock(CDBlocks.LACQUERED_CABINET.get(), "lacquered");
        cabinetBlock(CDBlocks.GLOWING_CABINET.get(), "glowing");
        cabinetBlock(CDBlocks.FROST_CABINET.get(), "frost");
        cabinetBlock(CDBlocks.RAINBOW_CABINET.get(), "rainbow");
        cabinetBlock(CDBlocks.END_CABINET.get(), "end");
        cabinetBlock(CDBlocks.DEAD_CABINET.get(), "dead");
        cabinetBlock(CDBlocks.CINDERED_CABINET.get(), "cindered");
        cabinetBlock(CDBlocks.SHADEWOOD_CABINET.get(), "shadewood");

    }

    public void cabinetBlock(CabinetBlock block, String type) {
        this.horizontalBlock(block, state -> {
            String suffix = state.getValue(CabinetBlock.OPEN) ? "_open" : "";
            return models().orientable(blockName(block) + suffix,
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "block/" + (type + "_cabinet_side")),
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "block/" + (type + "_cabinet_front" + suffix)),
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "block/" + (type + "_cabinet_top")));
        });
    }

    private String blockName(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

}
