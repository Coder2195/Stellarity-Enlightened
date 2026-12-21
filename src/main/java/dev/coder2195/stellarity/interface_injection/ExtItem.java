package dev.coder2195.stellarity.interface_injection;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

@SuppressWarnings("unused")
public interface ExtItem {
	default void stellarity$serverHeldTick(ItemStack itemStack, ServerLevel serverLevel, Entity entity, EquipmentSlot equipmentSlot) {
	}

	default void stellarity$playerClientHeldTick(ItemStack itemStack, Level level, Player player, EquipmentSlot equipmentSlot) {
	}

	default void stellarity$clientHeldTick(ItemStack itemStack, Level serverLevel, Entity entity, EquipmentSlot equipmentSlot) {
	}


}
