package dev.coder2195.stellarity.item;

import dev.coder2195.stellarity.networking.ClientboundStarlessScytheSweepPayload;
import dev.coder2195.stellarity.registry.StellarityDamageTypes;
import dev.coder2195.stellarity.registry.StellarityToolMaterials;
import dev.coder2195.stellarity.util.NetworkingUtil;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;

public class StarlessScythe extends Item {
	public StarlessScythe(Properties properties) {
		super(properties);
	}

	public static final Properties PROPERTIES = new Properties().hoe(StellarityToolMaterials.STARLESS_SCYTHE, 9, -3.1f).delayedComponent(DataComponents.DAMAGE_TYPE, context -> context.getOrThrow(StellarityDamageTypes.STARLESS_SCYTHE)).component(DataComponents.WEAPON, new Weapon(10));

	@Override
	public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
		super.hurtEnemy(itemStack, mob, attacker);

		if (attacker instanceof Player) return;
		performCustomSweep(itemStack, mob, attacker);
	}

	public static void performCustomSweep(ItemStack itemStack, LivingEntity victim, LivingEntity attacker) {
		if (!(attacker.level() instanceof ServerLevel level)) return;


		var damageSource = itemStack.getDamageSource(attacker);
		float damage = (float) (attacker.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.6f);
		var position = attacker.position();
		var rotation = (float) Math.toRadians(attacker.getYHeadRot());

		for (var entity: level.getEntitiesOfClass(LivingEntity.class, attacker.getBoundingBox().inflate(2, 0, 2), e->!(
			e.equals(victim) || e.equals(attacker) || e.isInvulnerableTo(level, damageSource) || e.isAlliedTo(attacker)
		) && isWithinView(position, e.position(), rotation, Mth.HALF_PI))) {
			if (entity.hurtServer(level, damageSource, damage)) {
				entity.knockback(0.4F, Math.sin(attacker.getYRot() * (Math.PI / 180.0)), -Math.cos(attacker.getYRot() * (Math.PI / 180.0)), damageSource, damage);
				EnchantmentHelper.doPostAttackEffects(level, entity, damageSource);
			}
		}

		NetworkingUtil.sendTrackingPlayers(level, attacker, new ClientboundStarlessScytheSweepPayload(position.with(Direction.Axis.Y, attacker.getBbHeight() / 2 + position.y), rotation));
	}


	public static boolean isWithinView(Vec3 original, Vec3 target, float lookRotation, float maxRotDelta) {
		if (target.x == original.x && target.z == original.z) return true;
		Vec3 delta = target.subtract(original);

		var targetRot = (float) Math.toRadians(delta.rotation().y);
		var positiveRot = Mth.positiveModulo(targetRot - lookRotation, Mth.TWO_PI);
		return positiveRot < maxRotDelta || positiveRot > Mth.TWO_PI - maxRotDelta;
	}
}
