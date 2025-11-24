package com.qekkk.tbcitwhalloween.item;

import com.qekkk.tbcitwhalloween.TBCITWHalloween;
import com.qekkk.tbcitwhalloween.entity.BrickArrow;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TheBrickOfSukuna extends BowItem {
    // 20 secs?
    public int timeToFullCharge = 20 * 20;
    public int inUseTicks = 0;

    public TheBrickOfSukuna(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canDisableShield(ItemStack stack, ItemStack shield, LivingEntity entity, LivingEntity attacker) {
        return true;
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeCharged) {

        if (inUseTicks >= timeToFullCharge && entity instanceof ServerPlayer player) {
            BrickArrow arrow = new BrickArrow(level, player);
            arrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 20.0f, 1.0F);
            arrow.setCritArrow(true);

            level.addFreshEntity(arrow);
            player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            player.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
        }
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        inUseTicks = 0;

        return super.use(level, player, hand);
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int n) {
        if (!level.isClientSide && entity instanceof Player player) {
            inUseTicks++;

            entity.addEffect(
                    new MobEffectInstance(
                            MobEffects.FIRE_RESISTANCE, 20, 4));

            entity.addEffect(
                    new MobEffectInstance(
                            MobEffects.GLOWING, 20, 4));

            if (entity instanceof ServerPlayer serverPlayer) {
                if (inUseTicks < timeToFullCharge) {
                    player.displayClientMessage(
                            Component.translatable("item.tbcitwhalloween.the_brick_of_sukuna.prepare",
                                    (timeToFullCharge - inUseTicks) / 20),
                            true);
                } else {
                    player.displayClientMessage(
                            Component.translatable("item.tbcitwhalloween.the_brick_of_sukuna.fire"),
                            true);
                }
            }

        }

        super.onUseTick(level, entity, stack, n);
    }
}
