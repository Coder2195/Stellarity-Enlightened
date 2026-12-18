package dev.coder2195.stellarity.mixin.damage_type;

import com.llamalad7.mixinextras.sugar.Local;
import dev.coder2195.stellarity.mixin.accessor.LivingEntityAccessor;
import dev.coder2195.stellarity.registry.StellarityDamageTypes;
import dev.coder2195.stellarity.registry.StellarityMobEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {
	// not an enchant but most useful place to pull this shit :wilted:
	@Inject(method = "doPostAttackEffectsWithItemSourceOnBreak", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;runIterationOnEquipment(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/enchantment/EnchantmentHelper$EnchantmentInSlotVisitor;)V"))
	private static void damageTypeEffects(ServerLevel serverLevel, Entity victim, DamageSource damageSource, @Nullable ItemStack source, @Nullable Consumer<ItemStack> attackerlessOnBreak, CallbackInfo ci, @Local(name = "livingVictim") LivingEntity livingVictim) {
		if (damageSource.is(StellarityDamageTypes.PRISMEMBER) && ((LivingEntityAccessor) livingVictim).stellarity$lastHurt() > 1) {

			var fireAspect = source == null ? 0 : EnchantmentHelper.getItemEnchantmentLevel(serverLevel.registryAccess().getOrThrow(Enchantments.FIRE_ASPECT), source);

			livingVictim.addEffect(new MobEffectInstance(StellarityMobEffects.PRISMATIC_INFERNO, (3 + fireAspect) * 20), damageSource.getEntity());
		}
	}
}
