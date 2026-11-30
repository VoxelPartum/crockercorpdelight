package com.voxelpartum.minestuckdelight;

import com.voxelpartum.minestuckdelight.block.CDBlocks;
import com.voxelpartum.minestuckdelight.block.CDTreeBlocks;
import com.voxelpartum.minestuckdelight.client.CDClientEvents;
import com.voxelpartum.minestuckdelight.compat.CDCompatUtils;
import com.voxelpartum.minestuckdelight.compat.extra_delight.EDCompat;
import com.voxelpartum.minestuckdelight.compat.extra_delight.EDMissingItems;
import com.voxelpartum.minestuckdelight.item.CDCreativeTab;
import com.voxelpartum.minestuckdelight.item.CDItems;
import com.voxelpartum.minestuckdelight.util.CDSoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;


@Mod(CrockercorpDelight.MOD_ID)
public class CrockercorpDelight {
    public static final String MOD_ID = "crockercorpdelight";

    public CrockercorpDelight(IEventBus modEventBus, ModContainer modContainer) {

        modEventBus.addListener(this::clientSetup);

        CDBlocks.REGISTER.register(modEventBus);
        CDTreeBlocks.BLOCKS.register(modEventBus);
        CDTreeBlocks.ITEMS.register(modEventBus);
        CDItems.REGISTER.register(modEventBus);
        CDSoundEvents.REGISTER.register(modEventBus);
        CDCreativeTab.REGISTER.register(modEventBus);

        if (CDCompatUtils.isLoaded("extradelight")){
            EDCompat.BLOCKS.register(modEventBus);
            EDCompat.ITEMS.register(modEventBus);
            EDCompat.setup();
        }
        else {
            EDMissingItems.BLOCKS.register(modEventBus);
            EDMissingItems.ITEMS.register(modEventBus);
            EDMissingItems.setup();
        }

    }

    private void clientSetup(final FMLClientSetupEvent event){
        event.enqueueWork(CDClientEvents::setup);
    }

}
