package dev.coder2195.stellarity.registry;

import dev.coder2195.stellarity.networking.ClientboundConfigScreenPayload;
import dev.coder2195.stellarity.networking.ClientboundElectricDashPayload;
import dev.coder2195.stellarity.networking.ClientboundVoidArrowHitPayload;
import dev.coder2195.stellarity.networking.ServerboundConfigUpdatePayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.networking.*;

public interface StellarityNetworking {
	static void init() {
		var clientbound = PayloadTypeRegistry.clientboundPlay();
		var serverbound = PayloadTypeRegistry.serverboundPlay();
		clientbound.register(ClientboundVoidArrowHitPayload.TYPE, ClientboundVoidArrowHitPayload.STREAM_CODEC);
		clientbound.register(ClientboundConfigScreenPayload.TYPE, ClientboundConfigScreenPayload.STREAM_CODEC);
		clientbound.register(ClientboundElectricDashPayload.TYPE, ClientboundElectricDashPayload.STREAM_CODEC);
		serverbound.register(ServerboundConfigUpdatePayload.TYPE, ServerboundConfigUpdatePayload.STREAM_CODEC);
		clientbound.register(ClientboundSpellbookCastPayload.TYPE, ClientboundSpellbookCastPayload.STREAM_CODEC);
		clientbound.register(ClientboundHolyProtectionDodgePayload.TYPE, ClientboundHolyProtectionDodgePayload.STREAM_CODEC);
		clientbound.register(ClientboundFloralBloomBloomPayload.TYPE, ClientboundFloralBloomBloomPayload.STREAM_CODEC);
		clientbound.register(ClientboundConsecrationCraftPayload.TYPE, ClientboundConsecrationCraftPayload.STREAM_CODEC);
		clientbound.register(ClientboundCauldronCraftPayload.TYPE, ClientboundCauldronCraftPayload.STREAM_CODEC);
		clientbound.register(ClientboundSpiritSlashPayload.TYPE, ClientboundSpiritSlashPayload.STREAM_CODEC);
		clientbound.register(ClientboundAltarOfTheSacredBlessPayload.TYPE, ClientboundAltarOfTheSacredBlessPayload.STREAM_CODEC);
		clientbound.register(ClientboundAltarOfTheSacredRejectPayload.TYPE, ClientboundAltarOfTheSacredRejectPayload.STREAM_CODEC);
		clientbound.register(ClientboundSpiritDespawnPayload.TYPE, ClientboundSpiritDespawnPayload.STREAM_CODEC);
		clientbound.register(ClientboundDragonbladeSpawnPayload.TYPE, ClientboundDragonbladeSpawnPayload.STREAM_CODEC);
		clientbound.register(ClientboundDragonbladePunchPayload.TYPE, ClientboundDragonbladePunchPayload.STREAM_CODEC);
		clientbound.register(ClientboundStarlessScytheSweepPayload.TYPE, ClientboundStarlessScytheSweepPayload.STREAM_CODEC);

		Stellarity.LOGGER.info("Registering Stellarity Common Networking");
	}
}
