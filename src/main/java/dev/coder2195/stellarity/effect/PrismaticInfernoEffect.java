package dev.coder2195.stellarity.effect;

import dev.coder2195.stellarity.registry.StellarityMobEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class PrismaticInfernoEffect extends MobEffect {
	public PrismaticInfernoEffect() {
		super(MobEffectCategory.HARMFUL, 0xff4d00);
	}


	@Override

	public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity livingEntity, int amplifier) {

		Level level = livingEntity.level();
		if (level.isClientSide()) return false;
		boolean isInDaylight = level.canSeeSky(livingEntity.blockPosition()) &&
			level.dimension() == Level.OVERWORLD &&
			(!level.isRaining() && !level.isThundering() && level.isBrightOutside());

		boolean isUndead = livingEntity.is(EntityTypeTags.UNDEAD);

		float damage = 1f;
		if (isUndead) damage *= 2;
		if (isInDaylight) damage *= 2;

		livingEntity.hurtServer(serverLevel, livingEntity.damageSources().inFire(), damage);
		var effect =  livingEntity.getEffect(StellarityMobEffects.PRISMATIC_INFERNO);
		if (effect == null) return true;
		var duration = effect.getDuration();
		if (livingEntity.getRemainingFireTicks() < duration) livingEntity.setRemainingFireTicks(duration);
		return true;
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return duration % 20 == 0;
	}
}