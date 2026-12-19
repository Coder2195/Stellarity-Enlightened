package dev.coder2195.stellarity.registry;

import com.mojang.datafixers.util.Pair;
import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.util.tuple.Tuple2;
import dev.coder2195.stellarity.util.tuple.Tuple3;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.data.worldgen.placement.VillagePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.pools.EmptyPoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;

import java.util.List;
import java.util.stream.Stream;

import static net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement.feature;
import static net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement.single;

public interface StellarityTemplatePools {
	ResourceKey<StructureTemplatePool> CAMPSITE = id("campsite");
	ResourceKey<StructureTemplatePool> FLOATING_TREASURE = id("floating_treasure");
	ResourceKey<StructureTemplatePool> END_VILLAGE_ANIMALS = id("end_village/animals");
	ResourceKey<StructureTemplatePool> END_VILLAGE_BEES = id("end_village/bees");
	ResourceKey<StructureTemplatePool> END_VILLAGE_DECORATIONS = id("end_village/decorations");
	ResourceKey<StructureTemplatePool> END_VILLAGE_DECORATIONS_ROAD = id("end_village/decorations_road");
	ResourceKey<StructureTemplatePool> END_VILLAGE_GOLEMS = id("end_village/golems");
	ResourceKey<StructureTemplatePool> END_VILLAGE_LARGE_BUILDINGS = id("end_village/large_buildings");
	ResourceKey<StructureTemplatePool> END_VILLAGE_LAYOUTS = id("end_village/layouts");
	ResourceKey<StructureTemplatePool> END_VILLAGE_RESPAWN_ANCHORS = id("end_village/respawn_anchors");
	ResourceKey<StructureTemplatePool> END_VILLAGE_SHEEP = id("end_village/sheep");
	ResourceKey<StructureTemplatePool> END_VILLAGE_SMALL_BUILDINGS = id("end_village/small_buildings");
	ResourceKey<StructureTemplatePool> END_VILLAGE_TOWN_CENTERS = id("end_village/town_centers");
	ResourceKey<StructureTemplatePool> END_VILLAGE_VILLAGERS_JOBLESS = id("end_village/villagers_jobless");
	ResourceKey<StructureTemplatePool> END_SHIPWRECK = id("end_shipwreck");
	ResourceKey<StructureTemplatePool> END_SHIPWRECK_DUNES = id("end_shipwreck_dunes");
	ResourceKey<StructureTemplatePool> CHAPEL_OF_LIGHT_CENTER = id("chapel_of_light/center");
	ResourceKey<StructureTemplatePool> CHAPEL_OF_LIGHT_CORNER = id("chapel_of_light/corner");
	ResourceKey<StructureTemplatePool> CHAPEL_OF_LIGHT_DECORATIONS = id("chapel_of_light/decorations");
	ResourceKey<StructureTemplatePool> CHAPEL_OF_LIGHT_SIDE = id("chapel_of_light/side");
	ResourceKey<StructureTemplatePool> CHAPEL_OF_LIGHT_TREES = id("chapel_of_light/trees");
	ResourceKey<StructureTemplatePool> FISHING_HUT_HUTS = id("fishing_hut/huts");
	ResourceKey<StructureTemplatePool> FISHING_HUT_BASEPLATE = id("fishing_hut/baseplate");
	ResourceKey<StructureTemplatePool> FISHING_HUT_HOLES = id("fishing_hut/holes");
	ResourceKey<StructureTemplatePool> STRONGHOLD_HEADQUARTERS_CARPET = id("stronghold/headquarters/carpet");
	ResourceKey<StructureTemplatePool> STRONGHOLD_HEADQUARTERS_TABLE = id("stronghold/headquarters/table");
	ResourceKey<StructureTemplatePool> STRONGHOLD_CONFERENCE_TABLE_LARGE = id("stronghold/conference_table_large");
	ResourceKey<StructureTemplatePool> STRONGHOLD_CONFERENCE_TABLE_SMALL = id("stronghold/conference_table_small");
	ResourceKey<StructureTemplatePool> STRONGHOLD_CORRIDORS_FULL = id("stronghold/corridors_full");
	ResourceKey<StructureTemplatePool> STRONGHOLD_CORRIDORS_MORE_ROOMS = id("stronghold/corridors_more_rooms");
	ResourceKey<StructureTemplatePool> STRONGHOLD_CORRIDORS_NO_STAIRS = id("stronghold/corridors_no_stairs");
	ResourceKey<StructureTemplatePool> STRONGHOLD_CORRIDORS_ONLY = id("stronghold/corridors_only");
	ResourceKey<StructureTemplatePool> STRONGHOLD_FALLBACK_END = id("stronghold/fallback_end");
	ResourceKey<StructureTemplatePool> STRONGHOLD_ILLAGERS = id("stronghold/illagers");
	ResourceKey<StructureTemplatePool> STRONGHOLD_PORTAL_ROOM = id("stronghold/portal_room");
	ResourceKey<StructureTemplatePool> STRONGHOLD_PORTAL_ROOM_IMAGE = id("stronghold/portal_room_image");
	ResourceKey<StructureTemplatePool> STRONGHOLD_PORTAL_ROOM_NETHER_PORTAL = id("stronghold/portal_room_nether_portal");
	ResourceKey<StructureTemplatePool> STRONGHOLD_START = id("stronghold/start");
	ResourceKey<StructureTemplatePool> STRONGHOLD_STORAGE_PILES = id("stronghold/storage_piles");


	static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
		final var templatePools = context.lookup(Registries.TEMPLATE_POOL);
		final var processorLists = context.lookup(Registries.PROCESSOR_LIST);
		final var EMPTY = templatePools.getOrThrow(Pools.EMPTY);
		final var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

		var campsiteProcessor = processorLists.getOrThrow(StellarityProcessorLists.CAMPSITE);
		var emptyProcessor = processorLists.getOrThrow(ProcessorLists.EMPTY);
		context.register(FLOATING_TREASURE, new StructureTemplatePool(EMPTY, List.of(new Pair<>(
			single("stellarity:floating_treasure").apply(StructureTemplatePool.Projection.RIGID), 1
		))));
		context.register(CAMPSITE, new StructureTemplatePool(EMPTY, Stream.of(
			new Tuple2<>("1", 3), new Tuple2<>("2", 2)
		).map(tuple -> new Pair<StructurePoolElement, Integer>(
			single("stellarity:campsite/" + tuple._1(), campsiteProcessor).apply(StructureTemplatePool.Projection.RIGID), tuple._2()
		)).toList()));

		context.register(END_VILLAGE_ANIMALS, new StructureTemplatePool(EMPTY, Stream.of(
			new Tuple2<>("cows", 6), new Tuple2<>("pigs", 6), new Tuple2<>("sheep", 4), new Tuple2<>("mooshrooms", 1)
		).map(tuple -> new Pair<StructurePoolElement, Integer>(
			single("stellarity:end_village/entity/" + tuple._1(), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), tuple._2()
		)).toList()));


		var villageFloweringAzaleaLeavesProcessor = processorLists.getOrThrow(StellarityProcessorLists.END_VILLAGE_FLOWERING_AZALEA_LEAVES);
		context.register(END_VILLAGE_BEES, new StructureTemplatePool(EMPTY, Stream.of(
			new Tuple2<>("1_bee", 5), new Tuple2<>("2_bees", 3), new Tuple2<>("3_bees", 1)
		).map(tuple -> new Pair<StructurePoolElement, Integer>(single(
			"stellarity:end_village/entity/" + tuple._1(), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), tuple._2()
		)).toList()));

		context.register(END_VILLAGE_DECORATIONS, new StructureTemplatePool(EMPTY, Stream.concat(
			Stream.of(
				new Tuple2<>("lamp_1", 1), new Tuple2<>("lamp_2", 1), new Tuple2<>("lamp_3", 1), new Tuple2<>("lamp_4", 1),
				new Tuple2<>("lamp_5", 1), new Tuple2<>("lamp_6", 1), new Tuple2<>("lamp_7", 1)
			).map(tuple -> new Pair<StructurePoolElement, Integer>(
				single("stellarity:end_village/decoration/" + tuple._1(), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), tuple._2())),
			Stream.of(
				new Tuple2<>(VillagePlacements.OAK_VILLAGE, 4), new Tuple2<>(VillagePlacements.PILE_HAY_VILLAGE, 3), new Tuple2<>(VillagePlacements.PILE_MELON_VILLAGE, 3), new Tuple2<>(VillagePlacements.PILE_PUMPKIN_VILLAGE, 3)
			).map(feature -> new Pair<>((StructurePoolElement) feature(placedFeatures.getOrThrow(feature._1())).apply(StructureTemplatePool.Projection.RIGID), feature._2()))
		).toList()));

		context.register(END_VILLAGE_DECORATIONS_ROAD, new StructureTemplatePool(EMPTY, Stream.of(
			new Tuple3<>("campfire_1", emptyProcessor, 1), new Tuple3<>("campfire_2", emptyProcessor, 1),
			new Tuple3<>("lamp_1", emptyProcessor, 1), new Tuple3<>("lamp_2", emptyProcessor, 1), new Tuple3<>("lamp_3", emptyProcessor, 1), new Tuple3<>("lamp_4", emptyProcessor, 1),
			new Tuple3<>("lamp_5", emptyProcessor, 1), new Tuple3<>("lamp_6", emptyProcessor, 1), new Tuple3<>("lamp_7", emptyProcessor, 1),
			new Tuple3<>("planter_box_1", villageFloweringAzaleaLeavesProcessor, 1), new Tuple3<>("planter_box_2", emptyProcessor, 1), new Tuple3<>("planter_box_3", emptyProcessor, 1),
			new Tuple3<>("planter_box_4", emptyProcessor, 1), new Tuple3<>("planter_box_5", villageFloweringAzaleaLeavesProcessor, 1),
			new Tuple3<>("planter_box_6", emptyProcessor, 1), new Tuple3<>("planter_box_7", emptyProcessor, 1)

		).map(decoration -> new Pair<StructurePoolElement, Integer>(
			single("stellarity:end_village/decoration/" + decoration._1(), decoration._2(), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), decoration._3()
		)).toList()));

		context.register(END_VILLAGE_GOLEMS, new StructureTemplatePool(EMPTY, List.of(new Pair<>(
			single("stellarity:end_village/entity/golem", LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1
		))));

		context.register(END_VILLAGE_LARGE_BUILDINGS, new StructureTemplatePool(EMPTY, Stream.of(
			"butcher_big", "cartographer_big", "fletcher_big", "farm_big", "temple_big", "shepherd_big", "market_1", "market_2"
		).map(building -> new Pair<StructurePoolElement, Integer>(
			single("stellarity:end_village/" + building, LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1
		)).toList()));

		context.register(END_VILLAGE_LAYOUTS, new StructureTemplatePool(EMPTY, List.of(new Pair<>(
			single("stellarity:end_village/layout/1", LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1)
		)));

		context.register(END_VILLAGE_RESPAWN_ANCHORS, new StructureTemplatePool(EMPTY, Stream.of(
			new Tuple2<>("0", 1), new Tuple2<>("1", 2), new Tuple2<>("2", 3), new Tuple2<>("3", 3), new Tuple2<>("4", 1)
		).map(level -> new Pair<>(
			(StructurePoolElement) single("stellarity:end_village/respawn_anchor/" + level._1(), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), level._2()
		)).toList()));

		context.register(END_VILLAGE_SHEEP, new StructureTemplatePool(EMPTY, List.of(new Pair<>(
			single("stellarity:end_village/entity/sheep", LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1))));

		context.register(END_VILLAGE_SMALL_BUILDINGS, new StructureTemplatePool(EMPTY, Stream.of(
			new Tuple2<>("animal_pen_1", 1), new Tuple2<>("animal_pen_2", 1),
			new Tuple2<>("archer_tower_1", 1), new Tuple2<>("archer_tower_2", 1), new Tuple2<>("archer_tower_3", 1),
			new Tuple2<>("armorer_1", 3), new Tuple2<>("butcher_1", 3), new Tuple2<>("cartographer_1", 3),
			new Tuple2<>("farm_1", 3), new Tuple2<>("farm_2", 1), new Tuple2<>("farm_3", 1), new Tuple2<>("farm_4", 1), new Tuple2<>("farm_5", 1),
			new Tuple2<>("fisherman_1", 3), new Tuple2<>("garden_1", 1), new Tuple2<>("library_1", 3), new Tuple2<>("mason_1", 3), new Tuple2<>("shepherd_1", 3),
			new Tuple2<>("small_house_1", 4), new Tuple2<>("small_house_2", 4), new Tuple2<>("small_house_3", 4), new Tuple2<>("small_house_4", 4), new Tuple2<>("small_house_5", 4),
			new Tuple2<>("tannery_1", 3), new Tuple2<>("temple_1", 3), new Tuple2<>("toolsmith_1", 3), new Tuple2<>("weaponsmith_1", 3)
		).map(level -> new Pair<StructurePoolElement, Integer>(
			single("stellarity:end_village/" + level._1(), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), level._2()
		)).toList()));

		context.register(END_VILLAGE_TOWN_CENTERS, new StructureTemplatePool(EMPTY, Stream.of(
			"town_center_1", "town_center_2", "town_center_3"
		).map(building -> new Pair<StructurePoolElement, Integer>(
			single("stellarity:end_village/" + building, LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1
		)).toList()));

		context.register(END_VILLAGE_VILLAGERS_JOBLESS, new StructureTemplatePool(EMPTY, Stream.of(
			new Tuple2<>("1_villager", 2), new Tuple2<>("2_villagers", 3), new Tuple2<>("3_villagers", 1)
		).map(level -> new Pair<StructurePoolElement, Integer>(
			single("stellarity:end_village/entity/" + level._1(), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), level._2()
		)).toList()));

		for (var variant : List.of(
			new Tuple2<>(END_SHIPWRECK, StellarityProcessorLists.END_SHIPWRECK),
			new Tuple2<>(END_SHIPWRECK_DUNES, StellarityProcessorLists.END_SHIPWRECK_DUNES)
		))
			context.register(variant._1(), new StructureTemplatePool(EMPTY, Stream.of(1, 2, 3, 4, 5, 6, 7, 8).map(index -> new Pair<StructurePoolElement, Integer>(
				single("stellarity:end_shipwreck/" + index, processorLists.getOrThrow(variant._2())).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()
			));

		for (var chapelPart : List.of(
			new Tuple2<>(CHAPEL_OF_LIGHT_CENTER, "chapel_of_light/center"),
			new Tuple2<>(CHAPEL_OF_LIGHT_CORNER, "chapel_of_light/corner"),
			new Tuple2<>(CHAPEL_OF_LIGHT_SIDE, "chapel_of_light/side")

		))
			context.register(chapelPart._1(), new StructureTemplatePool(EMPTY, List.of(new Pair<>(
				single("stellarity:" + chapelPart._2(), processorLists.getOrThrow(StellarityProcessorLists.CHAPEL_OF_LIGHT_FLOWERS), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1
			))));

		context.register(CHAPEL_OF_LIGHT_DECORATIONS, new StructureTemplatePool(EMPTY, Stream.of(
			new Tuple2<>("lamp_1", 13),
			new Tuple2<>("lamp_2", 11),
			new Tuple2<>("lamp_3", 9),
			new Tuple2<>("rock_1", 3),
			new Tuple2<>("rock_2", 2),
			new Tuple2<>("fountain", 7),
			new Tuple2<>("pots_1", 10),
			new Tuple2<>("pots_2", 10),
			new Tuple2<>("pots_3", 9),
			new Tuple2<>("pots_4", 9)
		).map(c -> new Pair<>((StructurePoolElement) single(
			"stellarity:chapel/decoration/" + c._1(), processorLists.getOrThrow(StellarityProcessorLists.IGNORE_STRUCTURE_BLOCKS), LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), c._2()
		)).toList()));

		context.register(CHAPEL_OF_LIGHT_TREES, new StructureTemplatePool(EMPTY, Stream.concat(
			Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9).map(n -> new Pair<>(
				(StructurePoolElement) single(
					"stellarity:chapel/tree/" + n, processorLists.getOrThrow(StellarityProcessorLists.IGNORE_STRUCTURE_BLOCKS),
					LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1)),
			Stream.of(new Pair<>((StructurePoolElement) EmptyPoolElement.INSTANCE, 12))
		).toList()));

		// TODO: Give them chains on the edges down the line
		context.register(FISHING_HUT_HOLES, new StructureTemplatePool(EMPTY, List.of(
			new Pair<>(single("stellarity:fishing_hut/hole/large", LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1)
		)));

		context.register(FISHING_HUT_HUTS, new StructureTemplatePool(EMPTY, Stream.of(1, 2, 3, 4).map(n -> new Pair<>(
			(StructurePoolElement) single("stellarity:fishing_hut/hut/" + n, LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1
		)).toList()));

		context.register(FISHING_HUT_BASEPLATE, new StructureTemplatePool(EMPTY, List.of(new Pair<>(
			single("stellarity:fishing_hut/baseplate", LiquidSettings.IGNORE_WATERLOGGING).apply(StructureTemplatePool.Projection.RIGID), 1
		))));
		var strongholdProcessor = processorLists.getOrThrow(StellarityProcessorLists.STRONGHOLD);

		var strongholdFallbackEnd = context.register(STRONGHOLD_FALLBACK_END, new StructureTemplatePool(EMPTY, List.of(
			new Pair<>(single("stellarity:stronghold/corridors/dead_end", strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)
		)));

		context.register(STRONGHOLD_HEADQUARTERS_CARPET, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			"basalt_deltas", "chorus_plants", "derpy_creeper", "desert", "light_gray", "light_gray_border", "nether", "warped_forest"
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/headquarters/carpet/" + s, strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()));

		context.register(STRONGHOLD_HEADQUARTERS_TABLE, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			1, 2, 3
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/headquarters/table/" + s, strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()));

		context.register(STRONGHOLD_CONFERENCE_TABLE_LARGE, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			1, 2, 3, 4
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/conference_room/table_large_" + s, strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()));

		context.register(STRONGHOLD_CONFERENCE_TABLE_SMALL, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			1, 2, 3, 4, 5, 6
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/conference_room/table_small_" + s, strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()));

		context.register(STRONGHOLD_CORRIDORS_FULL, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			new Tuple2<>("corridors/3_way_crossing", 17), new Tuple2<>("corridors/3_way_crossing_treasure", 6), new Tuple2<>("corridors/4_way_crossing", 15), new Tuple2<>("corridors/4_way_crossing_treasure", 5),
			new Tuple2<>("corridors/ambush_crossing", 7), new Tuple2<>("corridors/fountains_crossing", 7), new Tuple2<>("corridors/library_crossing", 7), new Tuple2<>("corridors/lush_crossing", 7),
			new Tuple2<>("corridors/sniffer_crossing", 7), new Tuple2<>("corridors/rascal_crossing", 7), new Tuple2<>("corridors/tuff_golem_crossing", 7), new Tuple2<>("corridors/ritual_crossing", 7),
			new Tuple2<>("corridors/sculk_crossing", 7), new Tuple2<>("corridors/spider_crossing", 7), new Tuple2<>("corridors/stairs_round", 27), new Tuple2<>("corridors/stairs_round_trap", 5),
			new Tuple2<>("corridors/stairs_straight", 15), new Tuple2<>("corridors/stairs_straight_secret", 3), new Tuple2<>("corridors/straight", 16), new Tuple2<>("corridors/straight_binary", 2),
			new Tuple2<>("corridors/straight_binary_alt", 2), new Tuple2<>("corridors/straight_binary_alt_alt", 2), new Tuple2<>("vision", 2), new Tuple2<>("vision_alt", 2),
			new Tuple2<>("corridors/straight_morse", 3), new Tuple2<>("corridors/3_way_crossing_treasure_alt", 9), new Tuple2<>("corridors/straight_alt", 12), new Tuple2<>("corridors/straight_alt_treasure", 9),
			new Tuple2<>("corridors/turn_1", 10), new Tuple2<>("corridors/turn_1_alt", 3), new Tuple2<>("corridors/turn_1_treasure", 7), new Tuple2<>("corridors/turn_2", 10),
			new Tuple2<>("corridors/turn_2_alt", 3), new Tuple2<>("corridors/turn_2_treasure", 6), new Tuple2<>("library_big", 6), new Tuple2<>("library_small", 15),
			new Tuple2<>("prison", 12), new Tuple2<>("headquarters", 8), new Tuple2<>("conference_room", 8), new Tuple2<>("small_storage", 7),
			new Tuple2<>("farm", 6), new Tuple2<>("storage_large", 4), new Tuple2<>("sculk_lab", 4), new Tuple2<>("workshop", 5),
			new Tuple2<>("crypt_small", 6), new Tuple2<>("amethyst_enchantery", 5), new Tuple2<>("amethyst_enchantery_alt", 5)
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/" + s._1(), strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), s._2())).toList()));

		context.register(STRONGHOLD_CORRIDORS_MORE_ROOMS, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			new Tuple2<>("corridors/3_way_crossing", 17), new Tuple2<>("corridors/3_way_crossing_treasure", 6), new Tuple2<>("corridors/4_way_crossing", 15), new Tuple2<>("corridors/4_way_crossing_treasure", 5),
			new Tuple2<>("corridors/3_way_crossing", 17), new Tuple2<>("corridors/3_way_crossing_treasure", 6), new Tuple2<>("corridors/4_way_crossing", 15), new Tuple2<>("corridors/4_way_crossing_treasure", 5),
			new Tuple2<>("corridors/ambush_crossing", 7), new Tuple2<>("corridors/fountains_crossing", 7), new Tuple2<>("corridors/library_crossing", 7), new Tuple2<>("corridors/lush_crossing", 7),
			new Tuple2<>("corridors/sniffer_crossing", 7), new Tuple2<>("corridors/rascal_crossing", 7), new Tuple2<>("corridors/tuff_golem_crossing", 7), new Tuple2<>("corridors/ritual_crossing", 7),
			new Tuple2<>("corridors/sculk_crossing", 7), new Tuple2<>("corridors/spider_crossing", 7), new Tuple2<>("corridors/stairs_round", 27), new Tuple2<>("corridors/stairs_round_trap", 5),
			new Tuple2<>("corridors/stairs_straight", 15), new Tuple2<>("corridors/stairs_straight_secret", 3), new Tuple2<>("corridors/straight", 20), new Tuple2<>("corridors/straight_treasure", 7),
			new Tuple2<>("corridors/straight_alt", 14), new Tuple2<>("corridors/straight_alt_treasure", 5), new Tuple2<>("corridors/straight_binary", 2), new Tuple2<>("corridors/straight_binary_alt", 2),
			new Tuple2<>("corridors/3_way_crossing_treasure_alt", 3), new Tuple2<>("corridors/turn_1_alt", 3), new Tuple2<>("corridors/turn_2_alt", 3), new Tuple2<>("corridors/turn_1", 12),
			new Tuple2<>("corridors/turn_1_treasure", 5), new Tuple2<>("corridors/turn_2", 12), new Tuple2<>("corridors/turn_2_treasure", 5), new Tuple2<>("library_big", 8),
			new Tuple2<>("library_small", 17), new Tuple2<>("prison", 15), new Tuple2<>("headquarters", 12), new Tuple2<>("conference_room", 10),
			new Tuple2<>("small_storage", 8), new Tuple2<>("farm", 8), new Tuple2<>("storage_large", 5), new Tuple2<>("sculk_lab", 4),
			new Tuple2<>("workshop", 6), new Tuple2<>("crypt_small", 7), new Tuple2<>("amethyst_enchantery", 6)
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/" + s._1(), strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), s._2())).toList()));

		context.register(STRONGHOLD_CORRIDORS_NO_STAIRS, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			new Tuple2<>("corridors/3_way_crossing", 17), new Tuple2<>("corridors/3_way_crossing_treasure", 6), new Tuple2<>("corridors/4_way_crossing", 15), new Tuple2<>("corridors/4_way_crossing_treasure", 5),
			new Tuple2<>("corridors/ambush_crossing", 7), new Tuple2<>("corridors/fountains_crossing", 7), new Tuple2<>("corridors/library_crossing", 7), new Tuple2<>("corridors/lush_crossing", 7),
			new Tuple2<>("corridors/sniffer_crossing", 7), new Tuple2<>("corridors/rascal_crossing", 7), new Tuple2<>("corridors/tuff_golem_crossing", 7), new Tuple2<>("corridors/ritual_crossing", 7),
			new Tuple2<>("corridors/sculk_crossing", 7), new Tuple2<>("corridors/spider_crossing", 7), new Tuple2<>("corridors/straight", 20), new Tuple2<>("corridors/straight_treasure", 7),
			new Tuple2<>("corridors/straight_alt", 14), new Tuple2<>("corridors/straight_alt_treasure", 5), new Tuple2<>("corridors/straight_binary", 2), new Tuple2<>("corridors/straight_binary_alt", 2),
			new Tuple2<>("corridors/3_way_crossing_treasure_alt", 3), new Tuple2<>("corridors/turn_1_alt", 3), new Tuple2<>("corridors/turn_2_alt", 3), new Tuple2<>("corridors/turn_1", 12),
			new Tuple2<>("corridors/turn_1_treasure", 4), new Tuple2<>("corridors/turn_2", 12), new Tuple2<>("corridors/turn_2_treasure", 4), new Tuple2<>("library_big", 6),
			new Tuple2<>("library_small", 15), new Tuple2<>("prison", 12), new Tuple2<>("headquarters", 10), new Tuple2<>("conference_room", 10),
			new Tuple2<>("small_storage", 10), new Tuple2<>("farm", 10), new Tuple2<>("storage_large", 4), new Tuple2<>("sculk_lab", 3),
			new Tuple2<>("workshop", 5), new Tuple2<>("crypt_small", 6), new Tuple2<>("amethyst_enchantery", 5)
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/" + s._1(), strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), s._2())).toList()));

		context.register(STRONGHOLD_CORRIDORS_ONLY, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			new Tuple2<>("3_way_crossing", 15), new Tuple2<>("3_way_crossing_treasure", 5), new Tuple2<>("4_way_crossing", 15), new Tuple2<>("4_way_crossing_treasure", 5),
			new Tuple2<>("ambush_crossing", 7), new Tuple2<>("fountains_crossing", 7), new Tuple2<>("library_crossing", 7), new Tuple2<>("lush_crossing", 5),
			new Tuple2<>("sniffer_crossing", 5), new Tuple2<>("rascal_crossing", 5), new Tuple2<>("tuff_golem_crossing", 5), new Tuple2<>("ritual_crossing", 7),
			new Tuple2<>("sculk_crossing", 5), new Tuple2<>("spider_crossing", 5), new Tuple2<>("stairs_round", 27), new Tuple2<>("stairs_round_trap", 3),
			new Tuple2<>("stairs_straight", 15), new Tuple2<>("stairs_straight_secret", 3), new Tuple2<>("straight", 9), new Tuple2<>("straight", 25),
			new Tuple2<>("straight_treasure", 8), new Tuple2<>("straight_alt", 14), new Tuple2<>("straight_alt_treasure", 5), new Tuple2<>("straight_binary", 2),
			new Tuple2<>("straight_binary_alt", 2), new Tuple2<>("3_way_crossing_treasure_alt", 3), new Tuple2<>("turn_1_alt", 3), new Tuple2<>("turn_2_alt", 3),
			new Tuple2<>("turn_1", 14), new Tuple2<>("turn_1_treasure", 5), new Tuple2<>("turn_2", 14), new Tuple2<>("turn_2_treasure", 5)
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/corridors/" + s._1(), strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), s._2())).toList()));

		context.register(STRONGHOLD_PORTAL_ROOM, new StructureTemplatePool(EMPTY, Stream.of(
			"", "_alt", "_alt_2"
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/portal_room" + s, strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()));

		context.register(STRONGHOLD_PORTAL_ROOM_IMAGE, new StructureTemplatePool(EMPTY, Stream.of(
			"enderman", "skeleton", "slime", "zombie"
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/portal_room_image/" + s, strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()));

		context.register(STRONGHOLD_PORTAL_ROOM_NETHER_PORTAL, new StructureTemplatePool(strongholdFallbackEnd, Stream.of(
			1, 2, 3, 4
		).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/portal_room_nether_portal/" + s, strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()));


		context.register(STRONGHOLD_START, new StructureTemplatePool(EMPTY, List.of(new Pair<>(
			single("stellarity:stronghold/start_crossing", strongholdProcessor).apply(StructureTemplatePool.Projection.RIGID), 1
		))));

		context.register(STRONGHOLD_STORAGE_PILES, new StructureTemplatePool(EMPTY, Stream.of(
			VillagePlacements.PILE_HAY_VILLAGE, VillagePlacements.PILE_MELON_VILLAGE, VillagePlacements.PILE_PUMPKIN_VILLAGE
		).map(f -> new Pair<>((StructurePoolElement) feature(placedFeatures.getOrThrow(f)).apply(StructureTemplatePool.Projection.RIGID), 1)).toList()));

		context.register(STRONGHOLD_ILLAGERS, new StructureTemplatePool(EMPTY, Stream.concat(
			Stream.of(
				"2_pillagers", "2_pillagers_2_vindicators", "2_vindicators", "3_witches", "evoker", "evoker_2_vindicators",
				"illusioner", "illusioner_evoker", "vindicator", "evoker_2_vindicators_pillager", "witch"
			).map(s -> new Pair<>((StructurePoolElement) single("stellarity:stronghold/illagers/" + s, emptyProcessor).apply(StructureTemplatePool.Projection.RIGID), 1)),
			Stream.of(new Pair<>((StructurePoolElement) EmptyPoolElement.INSTANCE, 7))
		).toList()));

	}

	private static ResourceKey<StructureTemplatePool> id(String id) {
		return Stellarity.key(Registries.TEMPLATE_POOL, id);
	}
}
