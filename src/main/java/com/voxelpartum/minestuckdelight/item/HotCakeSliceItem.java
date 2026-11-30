package com.voxelpartum.minestuckdelight.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public class HotCakeSliceItem extends ConsumableItem {

    public HotCakeSliceItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity consumer){

        if(consumer instanceof ServerPlayer player){
            CriteriaTriggers.CONSUME_ITEM.trigger(player, stack);
            player.awardStat(Stats.ITEM_USED.get(this));
        }

        if(!level.isClientSide && ((level.getRandom().nextInt(7) == 7))){
            consumer.setRemainingFireTicks(100);
        }
        return super.finishUsingItem(stack, level, consumer);
    }

}
