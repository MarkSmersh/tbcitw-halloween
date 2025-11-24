package com.qekkk.tbcitwhalloween.entity;

import javax.annotation.Nullable;

import com.qekkk.tbcitwhalloween.registry.ItemRegistry;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.mcreator.mahoragamod.init.MahoragaModModGameRules;
import net.mcreator.mahoragamod.init.MahoragaModModItems;

public class Mahoraga extends Warden {
    public Mahoraga(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);

        this.setCustomName(Component.translatable("entity.tbcitwhalloween.mahoraga.title"));
        this.setCustomNameVisible(true);
    }

    public SpawnGroupData finalizeSpawn(ServerLevelAccessor server, DifficultyInstance difficulty, MobSpawnType type,
            @Nullable SpawnGroupData pdata, @Nullable CompoundTag tag) {

        this.level().getGameRules().getRule(MahoragaModModGameRules.CAN_ADAPT_UNARMED_DAMAGE).set(true,
                this.level().getServer());

        this.level().getGameRules().getRule(MahoragaModModGameRules.MAX_ADAPT_LEVEL).set(3,
                this.level().getServer());

        this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(MahoragaModModItems.WHEEL_HELMET.get()));
        return super.finalizeSpawn(server, difficulty, type, pdata, tag);
    }

    @Override
    public void tick() {
        super.tick();
        AABB aabb = this.getBoundingBox().inflate(0.5); // expand area slightly
        BlockPos.betweenClosedStream(aabb).forEach(pos -> {
            // Skip the block under feet
            if (pos.equals(this.blockPosition().below())
                    || pos.getY() <= (int) Math.round(
                            this.position().y()))
                return;

            BlockState state = level().getBlockState(pos);
            if (!state.isAir() && !state.getBlock().equals(Blocks.BEDROCK) && this.getAngerLevel().isAngry()) {
                level().destroyBlock(pos, true); // destroy block with drops
            }
        });
    }

    @Override
    public void die(DamageSource arg0) {
        this.level().getGameRules().getRule(MahoragaModModGameRules.MAX_ADAPT_LEVEL).set(5,
                this.level().getServer());

        super.die(arg0);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster
                .createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.1f)
                .add(Attributes.KNOCKBACK_RESISTANCE, 5.0)
                .add(Attributes.ATTACK_KNOCKBACK, 5)
                .add(Attributes.ATTACK_DAMAGE, 1.0)
                .add(Attributes.JUMP_STRENGTH, 2.5);
    }
}
