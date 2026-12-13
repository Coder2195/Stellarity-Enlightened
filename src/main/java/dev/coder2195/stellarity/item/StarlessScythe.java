package dev.coder2195.stellarity.item;

import dev.coder2195.stellarity.registry.StellarityDamageTypes;
import dev.coder2195.stellarity.registry.StellarityToolMaterials;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Weapon;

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

	private void performCustomSweep(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
		var damageSource = itemStack.getDamageSource(attacker);
		var damage = attacker.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.6f;


	}
}
