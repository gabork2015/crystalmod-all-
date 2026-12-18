package com.example.crystalmod;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ToolMaterial;

/** A sword that makes enemies glow, weakens them, and bursts into crystal sparkles on hit. */
public class CrystalSwordItem extends SwordItem {
    public CrystalSwordItem(ToolMaterial material, float damage, float speed, Properties properties) {
        super(material, damage, speed, properties);
    }

    @Override
    public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.postHurtEnemy(stack, target, attacker);
        target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
        target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0));
        if (target.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.END_ROD,
                    target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(),
                    12, 0.3, 0.4, 0.3, 0.05);
        }
    }
}
