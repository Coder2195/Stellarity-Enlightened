package dev.coder2195.stellarity.mixin.starless_scythe;

import com.llamalad7.mixinextras.sugar.Local;
import dev.coder2195.stellarity.item.StarlessScythe;
import dev.coder2195.stellarity.registry.StellarityItems;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin extends Avatar {

	protected PlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
		super(type, level);
	}

	@Inject(method = "attack", at=@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;causeExtraKnockback(Lnet/minecraft/world/entity/Entity;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/damagesource/DamageSource;FZ)V"))
	private void starlessScytheSweep(Entity entity, CallbackInfo ci, @Local(name = "attackingItemStack") ItemStack attackingItemStack, @Local(name = "fullStrengthAttack") boolean fullStrengthAttack, @Local(name = "criticalAttack") boolean criticalAttack, @Local(name = "knockbackAttack") boolean knockbackAttack) {

		if (level().isClientSide() || !attackingItemStack.is(StellarityItems.STARLESS_SCYTHE) || !(entity instanceof LivingEntity livingVictim) || !fullStrengthAttack || criticalAttack || knockbackAttack || !this.onGround()) return;

		StarlessScythe.performCustomSweep(attackingItemStack, livingVictim, this);
	}
}
