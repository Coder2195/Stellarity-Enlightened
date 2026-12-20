package dev.coder2195.stellarity.mixin.starless_scythe;

import dev.coder2195.stellarity.registry.StellarityItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
	@Shadow
	public abstract boolean addEffect(MobEffectInstance newEffect, @Nullable Entity source);

	public LivingEntityMixin(EntityType<?> type, Level level) {
		super(type, level);
	}

	@Inject(method = "hurtServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;setLastDamageSource(Lnet/minecraft/world/damagesource/DamageSource;)V"))
	private void applyBuffs(ServerLevel level, DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
		var attacker = source.getDirectEntity();
		if (!(attacker instanceof LivingEntity livingEntity)) return;
		var weapon = attacker.getWeaponItem();
		if (!weapon.is(StellarityItems.STARLESS_SCYTHE)) return;

		var enchantments = level.holderLookup(Registries.ENCHANTMENT);
		var efficiency = EnchantmentHelper.getItemEnchantmentLevel(enchantments.getOrThrow(Enchantments.EFFICIENCY), weapon);
		var fortune = EnchantmentHelper.getItemEnchantmentLevel(enchantments.getOrThrow(Enchantments.FORTUNE), weapon);

		if (efficiency > 0) this.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 20 * efficiency, 2), this);

		livingEntity.heal((0.05f + fortune * 0.02f) * damage);
	}

	@Inject(method = "hurtServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;die(Lnet/minecraft/world/damagesource/DamageSource;)V"))
	private void applyBuffSilkTouch(ServerLevel level, DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
		var attacker = source.getDirectEntity();
		if (!(attacker instanceof LivingEntity livingEntity)) return;
		var weapon = attacker.getWeaponItem();
		if (!weapon.is(StellarityItems.STARLESS_SCYTHE)) return;

		var enchantments = level.holderLookup(Registries.ENCHANTMENT);
		var silkTouch = EnchantmentHelper.getItemEnchantmentLevel(enchantments.getOrThrow(Enchantments.SILK_TOUCH), weapon);
		if (silkTouch > 0) {
			var currentRegen = livingEntity.getEffect(MobEffects.REGENERATION);
			livingEntity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, currentRegen == null || currentRegen.endsWithin(2 * 20) ? 3 * 20: currentRegen.getDuration() + 20), this);
		}
	}


}
