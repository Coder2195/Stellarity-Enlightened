package dev.coder2195.stellarity.effect;

import dev.coder2195.stellarity.registry.StellarityDataAttachments;
import dev.coder2195.stellarity.registry.StellarityParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.GameType;

public class CreativeShockEffect extends MobEffect {
	public CreativeShockEffect() {
		super(MobEffectCategory.HARMFUL, 0xFD3DB5, StellarityParticleTypes.CREATIVE_SHOCK);
	}

	@Override
	public void onEffectAdded(MobEffectInstance effectInstance, LivingEntity entity) {
		super.onEffectAdded(effectInstance, entity);

		if (!(entity instanceof ServerPlayer player)) return;

		var type = player.gameMode();
		if (type == GameType.SPECTATOR) return;

		if (!player.hasAttached(StellarityDataAttachments.LAST_GAMEMODE)) player.setAttached(StellarityDataAttachments.LAST_GAMEMODE, type);
		player.setGameMode(GameType.ADVENTURE);
	}

	@Override
	public void onEffectRemoved(MobEffectInstance effectInstance, LivingEntity entity) {
		super.onEffectRemoved(effectInstance, entity);

		if (!(entity instanceof ServerPlayer player)) return;

		var lastGamemode = player.getAttached(StellarityDataAttachments.LAST_GAMEMODE);
		if (lastGamemode == null) lastGamemode = GameType.SURVIVAL;

		player.setGameMode(lastGamemode);
		player.removeAttached(StellarityDataAttachments.LAST_GAMEMODE);
	}
}

