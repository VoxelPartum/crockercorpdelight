package com.voxelpartum.minestuckdelight.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public class CDConsumableItem extends ConsumableItem {

    private final SoundEvent consumeSound;
    private final UseAnim useAnim;

    public CDConsumableItem(Properties properties, SoundEvent consumeSound, UseAnim anim) {
        super(properties);
        this.consumeSound = consumeSound;
        this.useAnim = anim;
    }

    public CDConsumableItem(Properties properties, boolean hasFoodEffectTooltip, SoundEvent consumeSound, UseAnim anim) {
        super(properties, hasFoodEffectTooltip);
        this.consumeSound = consumeSound;
        this.useAnim = anim;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return this.useAnim;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 32;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack heldStack = player.getItemInHand(hand);
        if (heldStack.getFoodProperties(player) != null) {
            if (player.canEat(heldStack.getFoodProperties(player).canAlwaysEat())) {
                player.startUsingItem(hand);
                return InteractionResultHolder.consume(heldStack);
            } else {
                return InteractionResultHolder.fail(heldStack);
            }
        }
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public SoundEvent getDrinkingSound() {
        return this.consumeSound;
    }

    @Override
    public SoundEvent getEatingSound() {
        return this.consumeSound;
    }

}
