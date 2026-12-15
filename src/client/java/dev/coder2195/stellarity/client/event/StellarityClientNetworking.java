package dev.coder2195.stellarity.client.event;

import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.client.gui.screen.ConfigScreen;
import dev.coder2195.stellarity.networking.*;
import dev.coder2195.stellarity.registry.StellaritySoundEvents;
import dev.coder2195.stellarity.util.VectorUtil;
import dev.coder2195.stellarity.util.tuple.Tuple2;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.core.particles.*;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.phys.Vec3;

import java.util.List;

@SuppressWarnings("DuplicatedCode")
public interface StellarityClientNetworking {
	RandomSource random = RandomSource.create();

	static void init() {
		ClientPlayNetworking.registerGlobalReceiver(ClientboundVoidArrowHitPayload.TYPE, StellarityClientNetworking::voidArrowHit);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundConfigScreenPayload.TYPE, StellarityClientNetworking::configScreen);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundElectricDashPayload.TYPE, StellarityClientNetworking::electricDash);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundSpellbookCastPayload.TYPE, StellarityClientNetworking::spellbookCast);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundHolyProtectionDodgePayload.TYPE, StellarityClientNetworking::holyProtectionDodge);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundFloralBloomBloomPayload.TYPE, StellarityClientNetworking::floralBloomBloom);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundConsecrationCraftPayload.TYPE, StellarityClientNetworking::consecrationCraft);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundCauldronCraftPayload.TYPE, StellarityClientNetworking::cauldronCraft);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundSpiritSlashPayload.TYPE, StellarityClientNetworking::spiritSlash);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundAltarOfTheSacredBlessPayload.TYPE, StellarityClientNetworking::altarOfTheSacredBless);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundAltarOfTheSacredRejectPayload.TYPE, StellarityClientNetworking::altarOfTheSacredReject);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundSpiritDespawnPayload.TYPE, StellarityClientNetworking::spiritDespawn);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundDragonbladeSpawnPayload.TYPE, StellarityClientNetworking::dragonbladeSpawn);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundDragonbladePunchPayload.TYPE, StellarityClientNetworking::dragonbladePunch);
		ClientPlayNetworking.registerGlobalReceiver(ClientboundStarlessScytheSweepPayload.TYPE, StellarityClientNetworking::starlessScytheSweep);

		Stellarity.LOGGER.info("Registering Stellarity Client Networking");
	}

	static void starlessScytheSweep(ClientboundStarlessScytheSweepPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;
		var player = client.player;
		if (level == null) return;

		var position = packet.position();
		var rotation = packet.rotation();

		for (int i = -5; i <= 5; i++) {
			var particlePos = position.add(new Vec3(0, 0, 1.5).yRot(-rotation + i * Mth.HALF_PI / 5f));
			level.addAlwaysVisibleParticle(ParticleTypes.SWEEP_ATTACK, particlePos.x, particlePos.y, particlePos.z, 0, 0, 0);
		}

		level.playSound(player, position.x, position.y, position.z, SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 3, 0.6f);

	}

	static void dragonbladePunch(ClientboundDragonbladePunchPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;
		var player = client.player;
		if (level == null) return;

		var originalPosition = packet.originalPosition();
		var targetPosition = packet.targetPosition();
		var secondaryPositions = packet.secondaryPositions();
		var wallPunch = packet.wallPunch();


		level.playSound(player, originalPosition.x, originalPosition.y, originalPosition.z, StellaritySoundEvents.DRAGONBLADE_PUNCH, SoundSource.PLAYERS, 1, 1);
		level.playSound(player, targetPosition.x, targetPosition.y, targetPosition.z, wallPunch ? StellaritySoundEvents.DRAGONBLADE_DAMAGE_WALL : StellaritySoundEvents.DRAGONBLADE_DAMAGE, SoundSource.PLAYERS, 1, 1);


		for (var secondaryPosition : secondaryPositions) {

		}

	}

	static void dragonbladeSpawn(ClientboundDragonbladeSpawnPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;
		var player = client.player;
		if (level == null || player == null) return;

		player.playSound(StellaritySoundEvents.ALTAR_OF_THE_ACCURSED_SPAWN_DRAGONBLADE, 1, 1);


		var position = packet.position();
		if ((client.options.getEffectiveRenderDistance() + 1) * 16 < position.distanceTo(player.position())) return;

		level.addAlwaysVisibleParticle(ParticleTypes.EXPLOSION_EMITTER, true, position.x, position.y, position.z, random.nextGaussian(), random.nextGaussian(), random.nextGaussian());
		for (int i = 0; i < 80; i++) level.addAlwaysVisibleParticle(ParticleTypes.SCULK_SOUL, true, position.x, position.y, position.z, random.nextGaussian() * 0.66, random.nextGaussian() * 0.66, random.nextGaussian() * 0.66);
		var dragonBreath = PowerParticleOption.create(ParticleTypes.DRAGON_BREATH, 1);
		for (int i = 0; i < 240; i++) {
			level.addAlwaysVisibleParticle(dragonBreath, true, position.x, position.y, position.z, random.nextGaussian() * 0.66, random.nextGaussian() * 0.66, random.nextGaussian() * 0.66);
			level.addAlwaysVisibleParticle(ParticleTypes.END_ROD, true, position.x, position.y, position.z, random.nextGaussian() * 0.66, random.nextGaussian() * 0.66, random.nextGaussian() * 0.66);
		}

		for (float f = 0; f < Mth.TWO_PI; f += Mth.TWO_PI / 360) {
			var velocity = new Vec3(30, 0, 0).yRot(f);

			level.addAlwaysVisibleParticle(ParticleTypes.END_ROD, true, position.x, position.y, position.z, velocity.x, velocity.y, velocity.z);
		}
	}

	static void spiritDespawn(ClientboundSpiritDespawnPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;
		if (level == null) return;
		var position = packet.position();

		for (int i = 0; i < 25; i++) {
			level.addAlwaysVisibleParticle(ParticleTypes.FIREWORK, true, position.x, position.y + 1, position.z, random.nextGaussian() * 0.1, random.nextGaussian() * 0.1, random.nextGaussian() * 0.5);
		}
		level.addAlwaysVisibleParticle(ParticleTypes.EXPLOSION, true, position.x, position.y, position.z, 0, 0, 0);
	}

	static void altarOfTheSacredReject(ClientboundAltarOfTheSacredRejectPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;
		var player = client.player;

		if (level == null) return;

		var position = packet.position();
		var x = position.x;
		var y = position.y;
		var z = position.z;

		for (int i = 0; i < 25; i++)
			level.addAlwaysVisibleParticle(ParticleTypes.ANGRY_VILLAGER, true, x + random.nextGaussian() * 0.5, y + random.nextGaussian() * 0.5, z + random.nextGaussian() * 0.5, 0, 0, 0);

		level.playSound(player, x, y, z, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.BLOCKS, 3f, 1f);
	}

	static void altarOfTheSacredBless(ClientboundAltarOfTheSacredBlessPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;
		var player = client.player;

		if (level == null) return;

		var position = packet.position();
		var x = position.x;
		var y = position.y;
		var z = position.z;


		level.addAlwaysVisibleParticle(ColorParticleOption.create(ParticleTypes.FLASH, 0xFFEBC64E), true, x, y, z, 0, 0, 0);
		level.addAlwaysVisibleParticle(ParticleTypes.EXPLOSION, true, x, y, z, 0, 0, 0);

		for (int i = 0; i < 25; i++)
			level.addAlwaysVisibleParticle(ParticleTypes.HAPPY_VILLAGER, true, x + random.nextGaussian() * 0.5, y + random.nextGaussian() * 0.5, z + random.nextGaussian() * 0.5, 0, 0, 0);

		for (int i = 0; i < 30; i++)
			level.addAlwaysVisibleParticle(ParticleTypes.END_ROD, true, x + random.nextGaussian() * 0.2, y + random.nextGaussian() * 0.5, z + random.nextGaussian() * 0.2, random.nextGaussian() * 0.15, random.nextDouble() * 0.15, random.nextGaussian() * 0.15);

		for (int i = 0; i < 40; i++)
			level.addAlwaysVisibleParticle(ParticleTypes.TOTEM_OF_UNDYING, true, x + random.nextGaussian() * 0.3, y + random.nextGaussian() * 0.6, z + random.nextGaussian() * 0.3, random.nextGaussian() * 0.35, random.nextDouble() * 0.35, random.nextGaussian() * 0.35);

		level.playSound(player, x, y, z, StellaritySoundEvents.ALTAR_OF_THE_SACRED_BLESS, SoundSource.BLOCKS);

	}


	static void spiritSlash(ClientboundSpiritSlashPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;

		if (level == null) return;

		var fromPosition = packet.fromPosition();
		var toPosition = packet.toPosition();
		var deltaVector = toPosition.subtract(fromPosition);
		var hasFire = packet.hasFire();

		ParticleOptions[] SPIRIT_COLORS = {new DustParticleOptions(0x97e1e4, 1.2f), new DustParticleOptions(0xc156cf, 1.2f), new DustParticleOptions(0xffe70c, 1.2f)};

		for (ParticleOptions particle : List.of(ColorParticleOption.create(ParticleTypes.FLASH, 0xffffffff), ParticleTypes.EXPLOSION))
			level.addAlwaysVisibleParticle(particle, true, toPosition.x, toPosition.y, toPosition.z, 0, 0, 0);

		for (int i = 0; i < 10; i++) {
			var particlePos = toPosition.add(new Vec3(0, 0, 1.75).yRot(i * Mth.PI / 5f));
			level.addAlwaysVisibleParticle(ParticleTypes.SWEEP_ATTACK, true, particlePos.x, particlePos.y, particlePos.z, 0, 0, 1);
		}

		for (ParticleOptions particle : List.of(ParticleTypes.END_ROD, PowerParticleOption.create(ParticleTypes.DRAGON_BREATH, 1)))
			for (int i = 0; i < 16; i++) {
				level.addAlwaysVisibleParticle(particle, true, toPosition.x, toPosition.y, toPosition.z, random.nextGaussian() * 0.1, random.nextGaussian() * 0.1, random.nextGaussian() * 0.1);
			}

		if (hasFire) for (int i = 0; i < 21; i++) {
			var particlePos = toPosition.add(new Vec3(random.nextGaussian() * 1.5, 0, random.nextGaussian() * 1.5));
			level.addAlwaysVisibleParticle(ParticleTypes.FLAME, true, particlePos.x, particlePos.y, particlePos.z, 0, 0, 0);
		}

		double distance = 1 / fromPosition.distanceTo(toPosition);


		for (double d = 0; d <= 1; d += distance) {
			double originX = fromPosition.x + deltaVector.x * d;
			double originY = fromPosition.y + deltaVector.y * d;
			double originZ = fromPosition.z + deltaVector.z * d;
			for (int i = 0; i < 20; i++) {
				var particle = SPIRIT_COLORS[random.nextInt(SPIRIT_COLORS.length)];
				var box = VectorUtil.relativeToNormalPlane(deltaVector, new Vec3(random.nextDouble() * 2 - 1, random.nextDouble() * 2 - 1, random.nextDouble() * 2 - 1));


				level.addAlwaysVisibleParticle(particle, true,
					originX + box.x,
					originY + box.y,
					originZ + box.z,
					0, 0, 0
				);
			}
		}

		level.playLocalSound(toPosition.x, toPosition.y, toPosition.z, StellaritySoundEvents.SPIRIT_DAGGER_SLASH, SoundSource.PLAYERS, 1, 1, false);

		for (var slashedPosition : packet.slashedPositions()) {
			level.addAlwaysVisibleParticle(ParticleTypes.SWEEP_ATTACK, true, slashedPosition.x, slashedPosition.y, slashedPosition.z, 0, 0, 1);
		}
	}

	static void cauldronCraft(ClientboundCauldronCraftPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;


		if (level == null) return;

		var resultPosition = packet.resultPosition();
		var fromEntries = packet.fromEntries();

		for (Tuple2<ItemStackTemplate, Vec3> fromEntry : fromEntries) {
			var itemStackTemplate = fromEntry._1();
			var position = fromEntry._2();

			var itemParticle = new ItemParticleOption(ParticleTypes.ITEM, itemStackTemplate);
			for (int i = 0; i < 50; i++) {
				level.addAlwaysVisibleParticle(itemParticle, true, position.x + random.nextGaussian() * 0.2, position.y + random.nextGaussian() * 0.2, position.z + random.nextGaussian() * 0.2, 0, 0, 0);
			}

			var delta = resultPosition.subtract(position);

			for (int i = 0; i < 32; i++) {
				level.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, true,
					position.x + delta.x * i / 32d, position.y + delta.y * i / 32d, position.z + delta.z * i / 32d, 0, 0, 0);
			}

			level.playLocalSound(position.x, position.y, position.z, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1, 1, false);
		}
	}

	static void consecrationCraft(ClientboundConsecrationCraftPayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var level = client.level;
		var player = client.player;

		if (level == null) return;
		var position = packet.position();
		double x = position.x;
		double y = position.y;
		double z = position.z;
		var itemStack = ItemStackTemplate.fromStack(packet.result());

		RandomSource random = RandomSource.create();

		level.addParticle(ColorParticleOption.create(ParticleTypes.FLASH, 0xffffffff), x, y, z, 0, 0, 0);
		level.playSound(player, x, y, z, SoundEvents.FIREWORK_ROCKET_TWINKLE, SoundSource.NEUTRAL, 1.5f, 1.5f);
		for (double speed = 0.3f; speed < 0.6; speed += 0.05)
			for (int i = 0; i < 30; i++)
				level.addAlwaysVisibleParticle(new ItemParticleOption(ParticleTypes.ITEM, itemStack),
					x, y + 0.2, z, random.nextGaussian() * speed, speed + random.nextDouble() * speed, random.nextGaussian() * speed);

	}

	static void floralBloomBloom(ClientboundFloralBloomBloomPayload packet, ClientPlayNetworking.Context context) {
		var level = context.client().level;

		if (level == null) return;

		var position = packet.position();

		for (int i = 0; i < 360; i++) {
			float angle = i * Mth.TWO_PI / 360;
			Vec3 baseSpeed = new Vec3(10, 0, 0).yRot(angle);
			level.addParticle(ParticleTypes.SPORE_BLOSSOM_AIR, true, true, position.x, position.y, position.z, baseSpeed.x, 0, baseSpeed.z);
		}
	}


	static void holyProtectionDodge(ClientboundHolyProtectionDodgePayload packet, ClientPlayNetworking.Context context) {
		var client = context.client();
		var player = client.player;
		var level = client.level;

		if (level == null) return;


		var position = packet.position();

		for (int i = 0; i < 11; i++) {
			level.addParticle(ParticleTypes.END_ROD, true, true, position.x, position.y, position.z, random.nextGaussian() * 0.11, random.nextGaussian() * 0.11, random.nextGaussian() * 0.11);
			level.addParticle(ParticleTypes.FIREWORK, true, true, position.x, position.y, position.z, random.nextGaussian() * 0.11, random.nextGaussian() * 0.11, random.nextGaussian() * 0.11);
		}
		for (int i = 0; i < 22; i++) {
			level.addParticle(ParticleTypes.POOF, true, true, position.x + random.nextGaussian() * 0.3, position.y + random.nextGaussian() * 0.5, position.z + random.nextGaussian() * 0.3, 0, 0, 0);
		}

		level.addParticle(ColorParticleOption.create(ParticleTypes.FLASH, 0xffffffff), true, true, position.x, position.y, position.z, 0, 0, 0);
		level.playSound(player, position.x, position.y, position.z, StellaritySoundEvents.HALLOWED_ARMOR_DODGE, packet.source());
	}

	static void voidArrowHit(ClientboundVoidArrowHitPayload packet, ClientPlayNetworking.Context context) {
		var level = context.client().level;
		if (level == null) return;

		var position = packet.position();
		var shrapnel = packet.shrapnel();


		shrapnel.forEach(vec -> {
			double length = vec.length();
			double chunks = length / 0.2;
			for (int i = 0; i < chunks; i++) {
				double progress = i / chunks;
				level.addParticle(ParticleTypes.ELECTRIC_SPARK, vec.x * progress + position.x, vec.y * progress + position.y, vec.z * progress + position.z, 0, 0, 0);
			}
		});
	}

	static void configScreen(ClientboundConfigScreenPayload packet, ClientPlayNetworking.Context context) {
		var minecraft = context.client();
		var config = packet.config();

		ConfigScreen.show(minecraft, config, packet.canEdit());
	}

	static void electricDash(ClientboundElectricDashPayload packet, ClientPlayNetworking.Context context) {
		var from = packet.from();
		var to = packet.to();
		var creeperPositions = packet.creeperPositions();

		var level = context.player().level();


		var displacement = to.subtract(from);
		var particles = Math.floor(displacement.length() / 0.05);


		for (int i = 0; i < particles; i++) {
			var progress = i / particles;

			level.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, true,
				from.x + displacement.x * progress + random.nextGaussian() * 0.25,
				from.y + displacement.y * progress + random.nextGaussian() * 0.25,
				from.z + displacement.z * progress + random.nextGaussian() * 0.25,
				random.nextGaussian() * 1.1, random.nextGaussian() * 1.1, random.nextGaussian() * 1.1
			);

			level.addAlwaysVisibleParticle(new DustParticleOptions(0xf4f4f4, 1), true,
				from.x + displacement.x * progress + random.nextGaussian() * 0.4,
				from.y + displacement.y * progress + random.nextGaussian() * 0.4,
				from.z + displacement.z * progress + random.nextGaussian() * 0.4,
				random.nextGaussian() * 1.1, random.nextGaussian() * 1.1, random.nextGaussian() * 1.1
			);

			level.addAlwaysVisibleParticle(new DustParticleOptions(0x4dc3ff, 1), true,
				from.x + displacement.x * progress + random.nextGaussian() * 0.4,
				from.y + displacement.y * progress + random.nextGaussian() * 0.4,
				from.z + displacement.z * progress + random.nextGaussian() * 0.4,
				random.nextGaussian() * 1.1, random.nextGaussian() * 1.1, random.nextGaussian() * 1.1
			);
		}

		for (var creeperPosition : creeperPositions) {
			level.playLocalSound(creeperPosition.x, creeperPosition.y, creeperPosition.z, SoundEvents.TRIDENT_THUNDER.value(), SoundSource.PLAYERS, 2, 1, false);
		}

		level.playLocalSound(to.x, to.y, to.z, StellaritySoundEvents.COPPER_ELEKTRA_SHIELD_DASH, SoundSource.PLAYERS, 1, 1, false);

	}

	static void spellbookCast(ClientboundSpellbookCastPayload packet, ClientPlayNetworking.Context context) {
		var position = packet.position();
		var level = context.player().level();


		double x = position.x;
		double y = position.y;
		double z = position.z;
		level.playLocalSound(x, y, z, StellaritySoundEvents.SPELLBOOK_CAST, SoundSource.PLAYERS, 1, 0.5f, false);
		for (int i = 0; i < 30; i++) {
			level.addParticle(ParticleTypes.ENCHANT, x + random.nextDouble() * 0.44 - 0.22, y + random.nextDouble() * 0.56 - 0.28, z + random.nextDouble() * 0.44 - 0.22, random.nextGaussian(), random.nextGaussian(), random.nextGaussian());
		}
	}
}
