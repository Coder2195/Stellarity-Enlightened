package dev.coder2195.stellarity.item;

import dev.coder2195.stellarity.registry.StellarityDamageTypes;
import dev.coder2195.stellarity.registry.StellarityDataAttachments;
import dev.coder2195.stellarity.registry.StellaritySoundEvents;
import dev.coder2195.stellarity.util.EntityUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;

public class Tamaris extends Item {
	public Tamaris(Properties properties) {
		super(properties);
	}

	public static final Properties PROPERTIES = new Item.Properties().stacksTo(1).durability(1561).rarity(Rarity.RARE).sword(ToolMaterial.NETHERITE, 2, -2.4F);

	public static boolean tamarisDisabled(ItemStack itemStack, Level level, Entity entity) {
		var attached = entity.getAttached(StellarityDataAttachments.TAMARIS_DISABLED_UNTIL);
		if (attached != null && attached < level.getGameTime()) {
			entity.removeAttached(StellarityDataAttachments.TAMARIS_DISABLED_UNTIL);
			attached = null;
		}
		return entity instanceof Player player && player.getCooldowns().isOnCooldown(itemStack) || attached != null;
	}

	@Override
	public void stellarity$playerClientHeldTick(ItemStack itemStack, Level level, Player player, EquipmentSlot equipmentSlot) {
		var nearbyEntities = level.getEntitiesOfClass(
			LivingEntity.class, player.getBoundingBox().inflate(10),
			e -> !e.equals(player) && e.isAlive() && e.getHealth() / e.getMaxHealth() < 0.25f
		);

		for (var nearbyEntity : nearbyEntities) {
			var particlePos = nearbyEntity.position().add(0, nearbyEntity.getBbHeight() + 0.5, 0);
			level.addParticle(ParticleTypes.SMOKE, particlePos.x, particlePos.y, particlePos.z, 0, 0, 0);
		}
	}

	@Override
	public void stellarity$serverHeldTick(ItemStack itemStack, ServerLevel serverLevel, Entity entity, EquipmentSlot equipmentSlot) {
		if (tamarisDisabled(itemStack, serverLevel, entity) || !EntityUtil.isShifting(entity) || !(entity instanceof LivingEntity livingEntity)) return;

		Vec3 position = entity.position();

		var nearbyEntities = serverLevel.getEntitiesOfClass(
			LivingEntity.class,
			new AABB(position.subtract(10, 10, 10), position.add(10, 10, 10)),
			e -> !e.equals(entity) && e.isAlive() && e.getHealth() / e.getMaxHealth() < 0.25f
		);

		nearbyEntities.sort(Comparator.comparingDouble((e) -> e.distanceTo(entity)));

		for (var nearby : nearbyEntities) {
			boolean failed = false;
			for (InteractionHand interactionHand : InteractionHand.values()) {
				ItemStack itemStack2 = nearby.getItemInHand(interactionHand);
				if (itemStack2.is(Items.TOTEM_OF_UNDYING)) {
					failed = true;
					break;
				}
			}

			if (!nearby.hurtServer(serverLevel, nearby.damageSources().source(StellarityDamageTypes.TAMARIS_EXECUTE, entity), 999f))
				continue;

			var nearestPos = nearby.position();

			entity.teleportTo(nearestPos.x, nearestPos.y, nearestPos.z);
			itemStack.hurtAndBreak(1, livingEntity, EquipmentSlot.MAINHAND);

			nearby.playSound(StellaritySoundEvents.TAMARIS_EXECUTE);

			if (failed) {
				entity.setAttached(StellarityDataAttachments.TAMARIS_DISABLED_UNTIL, serverLevel.getGameTime() + 11 * 20);
				if (entity instanceof Player player) player.getCooldowns().addCooldown(itemStack, 11 * 20);
				break;
			}
		}

	}

}
