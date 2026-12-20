package dev.coder2195.stellarity.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public interface EntityUtil {
	static boolean isShifting(Entity entity) {
		return entity instanceof Player player ? player.isShiftKeyDown() : entity.isCrouching();
	}
}
