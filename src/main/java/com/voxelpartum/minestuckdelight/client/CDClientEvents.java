package com.voxelpartum.minestuckdelight.client;

import com.voxelpartum.minestuckdelight.item.CDItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;

public class CDClientEvents {

    public static void setup(){

        ItemProperties.register(CDItems.CHESS_PIECE.get(), ResourceLocation.parse("shape"),
                (stack, world, entity, s) -> stack.getCount() % 12 /11f);

    }

}
