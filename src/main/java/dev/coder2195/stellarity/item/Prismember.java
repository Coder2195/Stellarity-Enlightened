package dev.coder2195.stellarity.item;

import dev.coder2195.stellarity.registry.StellarityDamageTypes;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class Prismember extends Item {

	public static final Properties PROPERTIES = new Item.Properties().sword(ToolMaterial.NETHERITE, 3.0F, -2.4F)
		.delayedComponent(DataComponents.DAMAGE_TYPE, context -> context.getOrThrow(StellarityDamageTypes.PRISMEMBER));

	public Prismember(Properties properties) {
		super(properties);
	}
}
