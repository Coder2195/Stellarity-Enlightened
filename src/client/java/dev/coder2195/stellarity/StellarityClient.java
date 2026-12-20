package dev.coder2195.stellarity;

import dev.coder2195.stellarity.client.event.StellarityClientNetworking;
import dev.coder2195.stellarity.client.registry.*;
import net.fabricmc.api.ClientModInitializer;

public class StellarityClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		Stellarity.LOGGER.info("Stellarity Client Initializing");

		StellarityModelLayers.init();
		StellarityBlockTintSources.init();
		StellarityClientParticles.init();
		StellarityEntityRenderers.init();
		StellarityClientNetworking.init();
		StellarityHUDs.init();
	}
}
