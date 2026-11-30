package com.voxelpartum.minestuckdelight.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class ContinueItem extends CDConsumableItem{
    public ContinueItem(Properties properties, SoundEvent consumeSound, UseAnim anim) {
        super(properties, consumeSound, anim);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity consumer) {

        int randomIndex = level.getRandom().nextInt(20);
        if(consumer instanceof Player && !consumer.level().isClientSide) {
            if (((8 <= randomIndex) && (randomIndex <= 13)))
                consumer.sendSystemMessage(Component.translatable("item.continue_random_phrase_"+randomIndex).withStyle(ChatFormatting.BLUE));
            else if (randomIndex == 14)
                consumer.sendSystemMessage(Component.translatable("item.continue_random_phrase_"+randomIndex).append(Component.literal(consumer.getName().getString() + ".")).withStyle(ChatFormatting.BLUE));
            else
                consumer.sendSystemMessage(Component.literal(consumer.getName().getString() + ": ").append(Component.translatable("item.continue_random_phrase_"+randomIndex)).withStyle(ChatFormatting.BLUE));
        }

        return super.finishUsingItem(stack, level, consumer);
    }

}
