package com.qekkk.tbcitwhalloween.entity;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;

public class BrickArrow extends Arrow {
    int flyTicks = 0;
    static int dieTicks = 20 * 20;

    public BrickArrow(Level level, LivingEntity livingEntity) {
        super(level, livingEntity);
    }

    @Override
    public void tick() {
        flyTicks++;

        AABB aabb = this.getBoundingBox().inflate(2); // expand area slightly
        BlockPos.betweenClosedStream(aabb).forEach(pos -> {

            BlockState state = level().getBlockState(pos);

            if (!state.isAir() && !state.getBlock().equals(Blocks.BEDROCK)) {
                level().destroyBlock(pos, false); // destroy block with drops
            }

        });

        List<Entity> entities = level().getEntities(null, aabb);

        for (Entity e : entities) {
            if (e == this || e == this.getOwner()) {
                continue;
            }

            if (e instanceof ServerPlayer player) {
                player.setGameMode(GameType.SPECTATOR);
            } else {
                e.kill();
            }
        }

        if (flyTicks >= dieTicks) {
            this.discard();
        }

        super.tick();
    }

    @Override
    public void onHitEntity(EntityHitResult hit) {
        Entity entity = hit.getEntity();

        entity.kill();
        if (entity instanceof ServerPlayer player) {
            player.setGameMode(GameType.SPECTATOR);
            player.playSound(
                    SoundEvents.TNT_PRIMED,
                    2.0f, // volume
                    1.0f // pitch
            );
        }

        AABB aabb = this.getBoundingBox().inflate(10); // expand area slightly

        BlockPos.betweenClosedStream(aabb).forEach(pos -> {

            BlockState state = level().getBlockState(pos);

            if (!state.isAir() && !state.getBlock().equals(Blocks.BEDROCK)) {
                level().setBlock(pos, Blocks.LAVA.defaultBlockState(), 3); // destroy block with drops
            }

        });

        List<Entity> entities = level().getEntities(null, aabb);

        for (Entity e : entities) {
            e.kill();
            if (e instanceof ServerPlayer player) {
                player.setGameMode(GameType.SPECTATOR);
            }
        }

        this.discard();
    }
}
