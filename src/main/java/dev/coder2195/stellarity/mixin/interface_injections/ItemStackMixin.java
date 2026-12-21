package dev.coder2195.stellarity.mixin.interface_injections;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
	@Shadow
	public abstract Item getItem();

	@Inject(method = "inventoryTick", at = @At(value = "TAIL"))
	private void addHeldTickCallback(Level level, Entity owner, @Nullable EquipmentSlot slot, CallbackInfo ci) {
		if (slot == null || !EquipmentSlotGroup.HAND.test(slot)) return;
		var item = this.getItem();
		var castedThis = (ItemStack) (Object) this;
		if (level instanceof ServerLevel serverLevel) item.stellarity$serverHeldTick(castedThis, serverLevel, owner, slot);
		else {
			item.stellarity$clientHeldTick(castedThis, level, owner, slot);
			if (owner instanceof Player player) item.stellarity$playerClientHeldTick(castedThis, level, player, slot);
		}
	}
}
