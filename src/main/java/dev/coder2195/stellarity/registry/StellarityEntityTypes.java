package dev.coder2195.stellarity.registry;

import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.entity.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.monster.illager.Evoker;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.entity.monster.illager.Vindicator;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;


public interface StellarityEntityTypes {
	EntityType<PhantomItemFrame> PHANTOM_ITEM_FRAME = register(StellarityEntityTypeIds.PHANTOM_ITEM_FRAME, EntityType.Builder.of(PhantomItemFrame::new, MobCategory.MISC));

	EntityType<ThrownPrismaticPearl> PRISMATIC_PEARL = register(StellarityEntityTypeIds.PRISMATIC_PEARL, EntityType.Builder.<ThrownPrismaticPearl>of(ThrownPrismaticPearl::new, MobCategory.MISC).noLootTable().sized(0.25F, 0.25F));

	EntityType<VoidedZombie> VOIDED_ZOMBIE = register(StellarityEntityTypeIds.VOIDED_ZOMBIE, EntityType.Builder.<VoidedZombie>of(VoidedZombie::new, MobCategory.MONSTER).sized(0.6F, 1.95F).eyeHeight(1.74F).passengerAttachments(2.0125F).ridingOffset(-0.7F).clientTrackingRange(8).notInPeaceful());

	EntityType<VoidedSkeleton> VOIDED_SKELETON = register(StellarityEntityTypeIds.VOIDED_SKELETON, EntityType.Builder.of(VoidedSkeleton::new, MobCategory.MONSTER).sized(0.6F, 1.99F).eyeHeight(1.74F).ridingOffset(-0.7F).clientTrackingRange(8).notInPeaceful());

	EntityType<VoidedSilverfish> VOIDED_SILVERFISH = register(StellarityEntityTypeIds.VOIDED_SILVERFISH, EntityType.Builder.<VoidedSilverfish>of(VoidedSilverfish::new, MobCategory.MONSTER).sized(0.4F, 0.3F).eyeHeight(0.13F).passengerAttachments(0.2375F).clientTrackingRange(8).notInPeaceful());

	EntityType<VoidedSlime> VOIDED_SLIME = register(StellarityEntityTypeIds.VOIDED_SLIME, EntityType.Builder.<VoidedSlime>of(VoidedSlime::new, MobCategory.MONSTER).sized(0.52F, 0.52F).eyeHeight(0.325F).spawnDimensionsScale(4.0F).clientTrackingRange(10).notInPeaceful());

	EntityType<FleshPiglin> FLESH_PIGLIN = register(StellarityEntityTypeIds.FLESH_PIGLIN, EntityType.Builder.of(FleshPiglin::new, MobCategory.MONSTER).sized(0.6F, 1.95F).eyeHeight(1.74F).passengerAttachments(2.0125F).ridingOffset(-0.7F).clientTrackingRange(8).notInPeaceful());

	EntityType<Pixie> PIXIE = register(StellarityEntityTypeIds.PIXIE, EntityType.Builder.of(Pixie::new, MobCategory.AMBIENT).sized(0.5f, 0.5f).eyeHeight(0.25f).passengerAttachments(0.4f).clientTrackingRange(8));

	EntityType<VoidArrow> VOID_ARROW = register(StellarityEntityTypeIds.VOID_ARROW, EntityType.Builder.<VoidArrow>of(VoidArrow::new, MobCategory.MISC).sized(0.5F, 0.5F)
		.eyeHeight(0.13F)
		.clientTrackingRange(4)
		.updateInterval(20).noLootTable());

	EntityType<SatchelSigil> SATCHEL_SIGIL = register(StellarityEntityTypeIds.SATCHEL_SIGIL, EntityType.Builder.<SatchelSigil>of(SatchelSigil::new, MobCategory.MISC).sized(2, 0.125F).noLootTable());

	EntityType<SpectralBolt> SPECTRAL_BOLT = register(StellarityEntityTypeIds.SPECTRAL_BOLT, EntityType.Builder.<SpectralBolt>of(SpectralBolt::new, MobCategory.MISC).sized(0.5F, 0.5F)
		.eyeHeight(0.13F)
		.clientTrackingRange(4)
		.updateInterval(20).noLootTable());

	EntityType<SpectralWisp> SPECTRAL_WISP = register(StellarityEntityTypeIds.SPECTRAL_WISP, EntityType.Builder.<SpectralWisp>of(SpectralWisp::new, MobCategory.MISC).sized(0.5F, 0.5F)
		.eyeHeight(0.13F)
		.clientTrackingRange(4)
		.updateInterval(2).noLootTable());
	EntityType<StrikerStar> STRIKER_STAR = register(StellarityEntityTypeIds.STRIKER_STAR, EntityType.Builder.<StrikerStar>of(StrikerStar::new, MobCategory.MISC).sized(0.3F, 0.3F)
		.eyeHeight(0.13F)
		.clientTrackingRange(4)
		.updateInterval(20).noLootTable());
	EntityType<ObstructSpellBlock> OBSTRUCT_SPELL_BLOCK = register(StellarityEntityTypeIds.OBSTRUCT_SPELL_BLOCK, EntityType.Builder.of(ObstructSpellBlock::new, MobCategory.MISC).sized(1, 1).eyeHeight(0.5f).clientTrackingRange(4).noLootTable());
	EntityType<ConveyanceSpark> CONVEYANCE_SPARK = register(StellarityEntityTypeIds.CONVEYANCE_SPARK, EntityType.Builder.<ConveyanceSpark>of(ConveyanceSpark::new, MobCategory.MISC).sized(0.3f, 0.3f).eyeHeight(0.5f).clientTrackingRange(4).noLootTable());
	EntityType<LightAura> LIGHT_AURA = register(StellarityEntityTypeIds.LIGHT_AURA, EntityType.Builder.of(LightAura::new, MobCategory.MISC).sized(0, 0).eyeHeight(0.5f).clientTrackingRange(4).noLootTable());
	EntityType<SizedMovingAreaEffectCloud> SIZED_MOVING_AREA_EFFECT_CLOUD = register(StellarityEntityTypeIds.SIZED_MOVING_AREA_EFFECT_CLOUD, EntityType.Builder.of(SizedMovingAreaEffectCloud::new, MobCategory.MISC).sized(0, 0).eyeHeight(0.5f).clientTrackingRange(4).noLootTable());
	EntityType<DragonBreathCauldronIngredient> DRAGON_BREATH_CAULDRON_INGREDIENT = register(StellarityEntityTypeIds.DRAGON_BREATH_CAULDRON_INGREDIENT, EntityType.Builder.<DragonBreathCauldronIngredient>of(DragonBreathCauldronIngredient::new, MobCategory.MISC).sized(0.5f, 0.5f).eyeHeight(0.125f).clientTrackingRange(4).noLootTable());

	EntityType<Spirit> SPIRIT = register(StellarityEntityTypeIds.SPIRIT, EntityType.Builder.of(Spirit::new, MobCategory.MISC).sized(1, 1).eyeHeight(0.325f).noLootTable());

	EntityType<RemovableItemDisplay> REMOVABLE_ITEM_DISPLAY = register(StellarityEntityTypeIds.REMOVABLE_ITEM_DISPLAY, EntityType.Builder.<RemovableItemDisplay>of(RemovableItemDisplay::new, MobCategory.MISC).sized(0, 0).eyeHeight(0).noLootTable());

	EntityType<EndIllusioner> END_ILLUSIONER = register(
		StellarityEntityTypeIds.END_ILLUSIONER,
		EntityType.Builder.of(EndIllusioner::new, MobCategory.MONSTER)
			.sized(0.6F, 1.95F)
			.passengerAttachments(2.0F)
			.ridingOffset(-0.6F)
			.clientTrackingRange(8)
			.notInPeaceful()
	);

	//todo: implement all end variants
	EntityType<Evoker> END_EVOKER = register(
		StellarityEntityTypeIds.END_EVOKER,
		EntityType.Builder.of(Evoker::new, MobCategory.MONSTER)
			.sized(0.6F, 1.95F)
			.passengerAttachments(2.0F)
			.ridingOffset(-0.6F)
			.clientTrackingRange(8)
			.notInPeaceful()
	);
	EntityType<Pillager> END_PILLAGER = register(
		StellarityEntityTypeIds.END_PILLAGER,
		EntityType.Builder.of(Pillager::new, MobCategory.MONSTER)
			.canSpawnFarFromPlayer()
			.sized(0.6F, 1.95F)
			.passengerAttachments(2.0F)
			.ridingOffset(-0.6F)
			.clientTrackingRange(8)
			.notInPeaceful()
	);
	EntityType<Ravager> END_RAVAGER = register(
		StellarityEntityTypeIds.END_RAVAGER,
		EntityType.Builder.of(Ravager::new, MobCategory.MONSTER)
			.sized(1.95F, 2.2F)
			.passengerAttachments(new Vec3(0.0, 2.2625, -0.0625))
			.clientTrackingRange(10)
			.notInPeaceful()
	);
	EntityType<Witch> END_WITCH = register(
		StellarityEntityTypeIds.END_WITCH,
		EntityType.Builder.of(Witch::new, MobCategory.MONSTER)
			.sized(0.6F, 1.95F)
			.eyeHeight(1.62F)
			.passengerAttachments(2.2625F)
			.clientTrackingRange(8)
			.notInPeaceful()
	);
	EntityType<Vindicator> END_VINDICATOR = register(
		StellarityEntityTypeIds.END_VINDICATOR,
		EntityType.Builder.of(Vindicator::new, MobCategory.MONSTER)
			.sized(0.6F, 1.95F)
			.passengerAttachments(2.0F)
			.ridingOffset(-0.6F)
			.clientTrackingRange(8)
			.notInPeaceful()
	);

	EntityType<Boat> ASHEN_BOAT = registerBoat(StellarityEntityTypeIds.ASHEN_BOAT, StellarityItems.ASHEN_BOAT);
	EntityType<Boat> AMETHYII_BOAT = registerBoat(StellarityEntityTypeIds.AMETHYII_BOAT, StellarityItems.AMETHYII_BOAT);
	EntityType<Boat> HALLOWED_BOAT = registerBoat(StellarityEntityTypeIds.HALLOWED_BOAT, StellarityItems.HALLOWED_BOAT);
	EntityType<Boat> SHRUBBED_BOAT = registerBoat(StellarityEntityTypeIds.SHRUBBED_BOAT, StellarityItems.SHRUBBED_BOAT);
	EntityType<Boat> PRISMATIC_BOAT = registerBoat(StellarityEntityTypeIds.PRISMATIC_BOAT, StellarityItems.PRISMATIC_BOAT);
	EntityType<Boat> INFERNO_BOAT = registerBoat(StellarityEntityTypeIds.INFERNO_BOAT, StellarityItems.INFERNO_BOAT);
	EntityType<ChestBoat> ASHEN_CHEST_BOAT = registerChestBoat(StellarityEntityTypeIds.ASHEN_CHEST_BOAT, StellarityItems.ASHEN_CHEST_BOAT);
	EntityType<ChestBoat> AMETHYII_CHEST_BOAT = registerChestBoat(StellarityEntityTypeIds.AMETHYII_CHEST_BOAT, StellarityItems.AMETHYII_CHEST_BOAT);
	EntityType<ChestBoat> HALLOWED_CHEST_BOAT = registerChestBoat(StellarityEntityTypeIds.HALLOWED_CHEST_BOAT, StellarityItems.HALLOWED_CHEST_BOAT);
	EntityType<ChestBoat> SHRUBBED_CHEST_BOAT = registerChestBoat(StellarityEntityTypeIds.SHRUBBED_CHEST_BOAT, StellarityItems.SHRUBBED_CHEST_BOAT);
	EntityType<ChestBoat> PRISMATIC_CHEST_BOAT = registerChestBoat(StellarityEntityTypeIds.PRISMATIC_CHEST_BOAT, StellarityItems.PRISMATIC_CHEST_BOAT);
	EntityType<ChestBoat> INFERNO_CHEST_BOAT = registerChestBoat(StellarityEntityTypeIds.INFERNO_CHEST_BOAT, StellarityItems.INFERNO_CHEST_BOAT);

	// jspecifcy really doesn't wanna cooperate cuz the T in EntityType<T> will somehow be null like fuck off
	private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<? extends @Nullable Entity>> id, EntityType.Builder<T> builder) {
		//noinspection NullableProblems
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, id, builder.build(id));
	}

	static EntityType<Boat> registerBoat(ResourceKey<EntityType<?>> key, Item boatItem) {
		return register(
			key,
			EntityType.Builder.of((EntityType.EntityFactory<Boat>) (entityType, level) -> new Boat(entityType, level, () -> boatItem), MobCategory.MISC)
				.noLootTable()
				.sized(1.375F, 0.5625F)
				.eyeHeight(0.5625F)
				.clientTrackingRange(10)
		);
	}
	static EntityType<ChestBoat> registerChestBoat(ResourceKey<EntityType<?>> key, Item boatItem) {
		return register(
			key,
			EntityType.Builder.of((EntityType.EntityFactory<ChestBoat>) (entityType, level) -> new ChestBoat(entityType, level, () -> boatItem), MobCategory.MISC)
				.noLootTable()
				.sized(1.375F, 0.5625F)
				.eyeHeight(0.5625F)
				.clientTrackingRange(10)
		);
	}

	static void init() {
		Stellarity.LOGGER.info("Registering Stellarity Entity Types");

		//noinspection DataFlowIssue: fabric bug
		FabricDefaultAttributeRegistry.register(VOIDED_ZOMBIE, VoidedZombie.createAttributes());
		FabricDefaultAttributeRegistry.register(VOIDED_SKELETON, VoidedSkeleton.createAttributes());
		FabricDefaultAttributeRegistry.register(VOIDED_SILVERFISH, VoidedSilverfish.createAttributes());
		FabricDefaultAttributeRegistry.register(VOIDED_SLIME, VoidedSlime.createAttributes());
		FabricDefaultAttributeRegistry.register(FLESH_PIGLIN, FleshPiglin.createAttributes());
		FabricDefaultAttributeRegistry.register(PIXIE, Pixie.createAttributes());

		FabricDefaultAttributeRegistry.register(END_ILLUSIONER, EndIllusioner.createAttributes());
		FabricDefaultAttributeRegistry.register(END_EVOKER, Evoker.createAttributes());
		FabricDefaultAttributeRegistry.register(END_PILLAGER, Pillager.createAttributes());
		FabricDefaultAttributeRegistry.register(END_RAVAGER, Ravager.createAttributes());
		FabricDefaultAttributeRegistry.register(END_VINDICATOR, Vindicator.createAttributes());
		FabricDefaultAttributeRegistry.register(END_WITCH, Witch.createAttributes());

		SpawnPlacements.register(VOIDED_ZOMBIE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VoidedZombie::checkMonsterSpawnRules);
		SpawnPlacements.register(VOIDED_SKELETON, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VoidedSkeleton::checkMonsterSpawnRules);
		SpawnPlacements.register(VOIDED_SILVERFISH, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VoidedSilverfish::checkMonsterSpawnRules);
		SpawnPlacements.register(VOIDED_SLIME, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VoidedSlime::checkSpawnRules);
		SpawnPlacements.register(FLESH_PIGLIN, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, FleshPiglin::checkMonsterSpawnRules);
		SpawnPlacements.register(PIXIE, SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Pixie::checkPixieSpawnRules);
	}
}
