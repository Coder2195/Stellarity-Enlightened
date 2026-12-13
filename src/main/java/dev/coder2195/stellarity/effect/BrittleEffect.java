package dev.coder2195.stellarity.effect;

import dev.coder2195.stellarity.registry.StellarityDamageTypes;
import dev.coder2195.stellarity.util.DamageUtility;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class BrittleEffect extends MobEffect {
	public BrittleEffect(MobEffectCategory category, int color) {
		super(category, color);
	}

	public BrittleEffect(MobEffectCategory category, int color, ParticleOptions particleOptions) {
		super(category, color, particleOptions);
	}

	@Override
	public void onMobHurt(ServerLevel level, LivingEntity mob, int amplifier, DamageSource source, float damage) {
		if (damage < 0.2 || source.is(StellarityDamageTypes.BRITTLE)) return;
		var sources = level.damageSources();
		mob.setTicksFrozen(150);
		DamageUtility.damageEntity(level, mob, sources.source(StellarityDamageTypes.BRITTLE), amplifier + 1, 0.4f, 0);
	}
}
