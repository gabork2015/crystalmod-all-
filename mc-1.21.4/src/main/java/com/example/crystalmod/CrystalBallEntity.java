package com.example.crystalmod;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** The flying crystal ball. */
public class CrystalBallEntity extends ThrowableItemProjectile {
    private static final float DAMAGE = 2.0F;

    public CrystalBallEntity(EntityType<? extends CrystalBallEntity> type, Level level) {
        super(type, level);
    }

    public CrystalBallEntity(Level level, LivingEntity owner, ItemStack stack) {
        super(ModEntities.CRYSTAL_BALL.get(), owner, level, stack);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.CRYSTAL_BALL.get();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (this.level() instanceof ServerLevel serverLevel) {
            result.getEntity().hurtServer(serverLevel, this.damageSources().thrown(this, this.getOwner()), DAMAGE);
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.END_ROD, this.getX(), this.getY(), this.getZ(),
                    14, 0.2, 0.2, 0.2, 0.1);
            serverLevel.playSound(null, this.blockPosition(), SoundEvents.AMETHYST_BLOCK_BREAK,
                    SoundSource.NEUTRAL, 1.0F, 1.0F);
            this.discard();
        }
    }
}
