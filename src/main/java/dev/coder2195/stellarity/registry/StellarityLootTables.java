package dev.coder2195.stellarity.registry;

import dev.coder2195.stellarity.Stellarity;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraft.advancements.predicates.MobEffectsPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.minecraft.world.item.equipment.trim.TrimPatterns;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.function.BiFunction;

import static dev.coder2195.stellarity.registry.StellarityEntityTypeIds.*;
import static dev.coder2195.stellarity.registry.StellarityItems.*;
import static dev.coder2195.stellarity.registry.StellarityItems.PHANTOM_ITEM_FRAME;
import static dev.coder2195.stellarity.util.LootUtil.*;
import static dev.coder2195.stellarity.util.ValueUtil.*;
import static net.minecraft.world.item.Items.*;

@SuppressWarnings("DuplicatedCode")
public interface StellarityLootTables {
	ResourceKey<LootTable> DUNGEON = id("dungeon");
	ResourceKey<LootTable> EXIT_PORTAL = id("exit_portal");
	ResourceKey<LootTable> FLOATING_TREASURE = id("floating_treasure");

	ResourceKey<LootTable> CAMPSITE_TRASH = id("campsite/trash");
	ResourceKey<LootTable> CAMPSITE_FOOD = id("campsite/food");
	ResourceKey<LootTable> CAMPSITE_TENT = id("campsite/tent");
	ResourceKey<LootTable> CAMPSITE_TENT_2 = id("campsite/tent_2");

	ResourceKey<LootTable> VOID_FISHING_FISH = id("void_fishing/fish");
	ResourceKey<LootTable> VOID_FISHING_JUNK = id("void_fishing/junk");
	ResourceKey<LootTable> VOID_FISHING_TREASURE = id("void_fishing/treasure");
	ResourceKey<LootTable> VOID_FISHING_FISHER_OF_VOIDS = id("void_fishing/fisher_of_voids");
	ResourceKey<LootTable> VOID_FISHING_EVENT = id("void_fishing/event");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_AMETHYST_BIOMES = id("void_fishing/location/amethyst_biomes");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_FIERY_HILLS = id("void_fishing/location/fiery_hills");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_FLESH_TUNDRA = id("void_fishing/location/flesh_tundra");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_FROZEN_SPIKES = id("void_fishing/location/frozen_spikes");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_VANILLA_BIOMES = id("void_fishing/location/vanilla_biomes");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_PRISMARINE_FOREST = id("void_fishing/location/prismarine_forest");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_THE_HALLOW = id("void_fishing/location/the_hallow");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_WARPED_MARSH = id("void_fishing/location/warped_marsh");
	ResourceKey<LootTable> VOID_FISHING_LOCATION_ENDLESS_DUNES = id("void_fishing/location/endless_dunes");

	ResourceKey<LootTable> END_VILLAGE_APIARY = id("end_village/apiary");
	ResourceKey<LootTable> END_VILLAGE_ARCHER_TOWER = id("end_village/archer_tower");
	ResourceKey<LootTable> END_VILLAGE_ARMORER = id("end_village/armorer");
	ResourceKey<LootTable> END_VILLAGE_BUTCHER = id("end_village/butcher");
	ResourceKey<LootTable> END_VILLAGE_CARTOGRAPHER = id("end_village/cartographer");
	ResourceKey<LootTable> END_VILLAGE_CARTOGRAPHER_SHULKER_BOX = id("end_village/cartographer_shulker_box");
	ResourceKey<LootTable> END_VILLAGE_CLERIC = id("end_village/cleric");
	ResourceKey<LootTable> END_VILLAGE_FISHERMAN = id("end_village/fisherman");
	ResourceKey<LootTable> END_VILLAGE_FISHERMAN_SHULKER_BOX = id("end_village/fisherman_shulker_box");
	ResourceKey<LootTable> END_VILLAGE_FLETCHER = id("end_village/fletcher");
	ResourceKey<LootTable> END_VILLAGE_FLETCHER_SHULKER_BOX = id("end_village/fletcher_shulker_box");
	ResourceKey<LootTable> END_VILLAGE_LEATHERWORKER = id("end_village/leatherworker");
	ResourceKey<LootTable> END_VILLAGE_LIBRARIAN = id("end_village/librarian");
	ResourceKey<LootTable> END_VILLAGE_MARKET = id("end_village/market");
	ResourceKey<LootTable> END_VILLAGE_MASON = id("end_village/mason");
	ResourceKey<LootTable> END_VILLAGE_SHEPHERD = id("end_village/shepherd");
	ResourceKey<LootTable> END_VILLAGE_SHEPHERD_SHULKER_BOX = id("end_village/shepherd_shulker_box");
	ResourceKey<LootTable> END_VILLAGE_TOOLSMITH = id("end_village/toolsmith");
	ResourceKey<LootTable> END_VILLAGE_TREE_FARM_1 = id("end_village/tree_farm_1");
	ResourceKey<LootTable> END_VILLAGE_TREE_FARM_2 = id("end_village/tree_farm_2");
	ResourceKey<LootTable> END_VILLAGE_WEAPONSMITH = id("end_village/weaponsmith");
	ResourceKey<LootTable> END_VILLAGE_HOUSE_BOOKWORM = id("end_village/house/bookworm");
	ResourceKey<LootTable> END_VILLAGE_HOUSE_COMMON = id("end_village/house/common");
	ResourceKey<LootTable> END_VILLAGE_HOUSE_LUSH = id("end_village/house/lush");
	ResourceKey<LootTable> END_VILLAGE_HOUSE_MUSIC = id("end_village/house/music");
	ResourceKey<LootTable> END_VILLAGE_HOUSE_REGULAR = id("end_village/house/regular");
	ResourceKey<LootTable> END_VILLAGE_HOUSE_REGULAR_SHULKER_BOX = id("end_village/house/regular_shulker_box");
	ResourceKey<LootTable> END_VILLAGE_HOUSE_WARPED = id("end_village/house/warped");
	ResourceKey<LootTable> END_VILLAGE_CENTER_AETHER = id("end_village/center/aether");
	ResourceKey<LootTable> END_VILLAGE_CENTER_TOWN_HALL = id("end_village/center/town_hall");
	ResourceKey<LootTable> END_VILLAGE_CENTER_MARKET_BAKER = id("end_village/center/market/baker");
	ResourceKey<LootTable> END_VILLAGE_CENTER_MARKET_ENCHANTS = id("end_village/center/market/enchants");
	ResourceKey<LootTable> END_VILLAGE_CENTER_MARKET_EXPLORER = id("end_village/center/market/explorer");

	ResourceKey<LootTable> END_SHIPWRECK_MAPS = id("end_shipwreck/maps");
	ResourceKey<LootTable> END_SHIPWRECK_SUPPLIES = id("end_shipwreck/supplies");
	ResourceKey<LootTable> END_SHIPWRECK_TREASURE = id("end_shipwreck/treasure");
	ResourceKey<LootTable> END_SHIPWRECK_ARCHAEOLOGY_DUNES_COMMON = id("end_shipwreck/archaeology/dunes_common");
	ResourceKey<LootTable> END_SHIPWRECK_ARCHAEOLOGY_DUNES_RARE = id("end_shipwreck/archaeology/dunes_rare");
	ResourceKey<LootTable> END_SHIPWRECK_ARCHAEOLOGY_COMMON = id("end_shipwreck/archaeology/common");
	ResourceKey<LootTable> END_SHIPWRECK_ARCHAEOLOGY_RARE = id("end_shipwreck/archaeology/rare");

	ResourceKey<LootTable> CHAPEL_OF_LIGHT_EQUIPMENT = id("chapel_of_light/equipment");
	ResourceKey<LootTable> CHAPEL_OF_LIGHT_GARDEN = id("chapel_of_light/garden");
	ResourceKey<LootTable> CHAPEL_OF_LIGHT_POT = id("chapel_of_light/pot");

	ResourceKey<LootTable> FISHING_HUT_BARREL = id("fishing_hut/barrel");
	ResourceKey<LootTable> FISHING_HUT_TREASURE = id("fishing_hut/treasure");

	ResourceKey<LootTable> STRONGHOLD_PORTAL_ROOM_BREWING = id("stronghold/portal_room/brewing");
	ResourceKey<LootTable> STRONGHOLD_PORTAL_ROOM_FRAME = id("stronghold/portal_room/frame");
	ResourceKey<LootTable> STRONGHOLD_PORTAL_ROOM_LIBRARY = id("stronghold/portal_room/library");
	ResourceKey<LootTable> STRONGHOLD_PORTAL_ROOM_TREASURE = id("stronghold/portal_room/treasure");
	ResourceKey<LootTable> STRONGHOLD_PRISON_ALLAY = id("stronghold/prison/allay");
	ResourceKey<LootTable> STRONGHOLD_PRISON_REGULAR = id("stronghold/prison/regular");
	ResourceKey<LootTable> STRONGHOLD_COFFIN = id("stronghold/coffin");
	ResourceKey<LootTable> STRONGHOLD_CORRIDOR = id("stronghold/corridor");
	ResourceKey<LootTable> STRONGHOLD_FARM = id("stronghold/farm");
	ResourceKey<LootTable> STRONGHOLD_JUNK = id("stronghold/junk");
	ResourceKey<LootTable> STRONGHOLD_LIBRARY = id("stronghold/library");
	ResourceKey<LootTable> STRONGHOLD_RANDOM_POTION = id("stronghold/random_potion");
	ResourceKey<LootTable> STRONGHOLD_RASCAL_CROSSING = id("stronghold/rascal_crossing");
	ResourceKey<LootTable> STRONGHOLD_RITUAL_CROSSING = id("stronghold/ritual_crossing");
	ResourceKey<LootTable> STRONGHOLD_SCULK_CROSSING = id("stronghold/sculk_crossing");
	ResourceKey<LootTable> STRONGHOLD_SECRET_COFFIN = id("stronghold/secret_coffin");
	ResourceKey<LootTable> STRONGHOLD_SPIDER_CROSSING = id("stronghold/spider_crossing");
	ResourceKey<LootTable> STRONGHOLD_STORAGE = id("stronghold/storage");
	ResourceKey<LootTable> STRONGHOLD_WORKSHOP_LOOT = id("stronghold/workshop_loot");
	ResourceKey<LootTable> STRONGHOLD_WORKSHOP_MATERIALS = id("stronghold/workshop_materials");


	static ResourceKey<LootTable> id(String id) {
		return Stellarity.key(Registries.LOOT_TABLE, id);
	}

	interface BasicLootAdd extends BiFunction<ResourceKey<LootTable>, LootTable.Builder, Holder.Reference<LootTable>> {
	}

	interface TypeLootAdd<T> extends BiFunction<ResourceKey<T>, LootTable.Builder, Holder.Reference<LootTable>> {
	}

	static void bootstrap(BootstrapContext<LootTable> context) {
		var enchantments = context.lookup(Registries.ENCHANTMENT);
		var biomes = context.lookup(Registries.BIOME);
		var trimMaterials = context.lookup(Registries.TRIM_MATERIAL);
		var trimPatterns = context.lookup(Registries.TRIM_PATTERN);
		var modifiers = context.lookup(Registries.ITEM_MODIFIER);

		BasicLootAdd archaeology = (key, lootTable) -> context.register(key, lootTable.setParamSet(LootContextParamSets.ARCHAEOLOGY).build());
		BasicLootAdd fishing = (key, lootTable) -> context.register(key, lootTable.setParamSet(LootContextParamSets.FISHING).build());
		BasicLootAdd chest = (key, lootTable) -> context.register(key, lootTable.setParamSet(LootContextParamSets.CHEST).build());
		TypeLootAdd<EntityType<?>> entity = (key, lootTable) -> {
			var id = key.identifier();
			return context.register(Stellarity.key(Registries.LOOT_TABLE, id.getNamespace(), "entities/" + id.getPath()), lootTable.setParamSet(LootContextParamSets.ENTITY).build());
		};
		BasicLootAdd generic = (key, lootTable) -> context.register(key, lootTable.setParamSet(LootContextParamSets.ALL_PARAMS).build());


		archaeology.apply(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_DUNES_COMMON, lootTable().withPool(pool()
			.add(item(GOLD_INGOT).setWeight(2))
			.add(item(CHORUS_FRUIT).setWeight(2))
			.add(item(DYE.magenta()).setWeight(2))
			.add(item(DYE.purple()).setWeight(2))
			.add(item(DYE.black()).setWeight(2))
			.add(item(DYE.white()).setWeight(2))
			.add(item(DYE.pink()).setWeight(2))
			.add(item(DYED_CANDLE.magenta()).setWeight(2))
			.add(item(DYED_CANDLE.purple()).setWeight(2))
			.add(item(DYED_CANDLE.pink()).setWeight(2))
			.add(item(DYED_CANDLE.black()).setWeight(2))
			.add(item(COAL))
			.add(item(PITCHER_POD))
			.add(item(DEAD_BUSH))
			.add(item(FLOWER_POT))
			.add(item(STRING))
			.add(item(LEAD))
			.add(item(AZALEA))
			.add(item(TERRACOTTA))
			.add(item(ENDERITE_SHARD).setWeight(5))
		));

		archaeology.apply(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_DUNES_RARE, lootTable().withPool(pool()
			.add(item(SKULL_POTTERY_SHERD).setWeight(2))
			.add(item(PRIZE_POTTERY_SHERD).setWeight(2))
			.add(item(EXPLORER_POTTERY_SHERD).setWeight(2))
			.add(item(FRIEND_POTTERY_SHERD).setWeight(2))
			.add(item(ENDERITE_UPGRADE_SMITHING_TEMPLATE).setWeight(2))
			.add(item(MUSIC_DISC_FIRES_OF_HOKKAI).setWeight(2))
			// todo: add void pendant
			.add(item(BOOK).apply(enchant(enchantments, StellarityEnchantments.DUNE_SPEED)))
		));

		archaeology.apply(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_COMMON, lootTable().withPool(pool()
			.add(item(EMERALD).setWeight(2))
			.add(item(CHORUS_FRUIT).setWeight(2))
			.add(item(DYE.magenta()).setWeight(2))
			.add(item(DYE.purple()).setWeight(2))
			.add(item(DYE.black()).setWeight(2))
			.add(item(DYE.white()).setWeight(2))
			.add(item(DYE.pink()).setWeight(2))
			.add(item(DYED_CANDLE.magenta()).setWeight(2))
			.add(item(DYED_CANDLE.purple()).setWeight(2))
			.add(item(DYED_CANDLE.pink()).setWeight(2))
			.add(item(DYED_CANDLE.black()).setWeight(2))
			.add(item(STAINED_GLASS_PANE.magenta()))
			.add(item(STAINED_GLASS_PANE.white()))
			.add(item(STAINED_GLASS_PANE.purple()))
			.add(item(STAINED_GLASS_PANE.magenta()))
			.add(item(STAINED_GLASS_PANE.black()))
			.add(item(STAINED_GLASS_PANE.pink()))
			.add(item(GLASS_PANE))
			.add(item(WARPED_HANGING_SIGN))
			.add(item(CRIMSON_HANGING_SIGN))
			.add(item(GOLD_NUGGET))
			.add(item(COAL))
			.add(item(TORCHFLOWER_SEEDS))
			.add(item(PITCHER_POD))
			.add(item(DEAD_BUSH))
			.add(item(FLOWER_POT))
			.add(item(STRING))
			.add(item(LEAD))
			.add(item(ENDERITE_SHARD).setWeight(4))
		));

		archaeology.apply(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_RARE, lootTable().withPool(pool()
				.add(item(SKULL_POTTERY_SHERD).setWeight(2))
				.add(item(PRIZE_POTTERY_SHERD).setWeight(2))
				.add(item(EXPLORER_POTTERY_SHERD).setWeight(2))
				.add(item(FRIEND_POTTERY_SHERD).setWeight(2))
				.add(item(ENDERITE_UPGRADE_SMITHING_TEMPLATE).setWeight(2))
				.add(item(MUSIC_DISC_FIRES_OF_HOKKAI).setWeight(2))
			// todo: add void pendant
		));


		var voidFishingJunk = fishing.apply(VOID_FISHING_JUNK, lootTable().withPool(pool()
			.add(item(CRYING_OBSIDIAN).apply(count(1, 3)))
			.add(item(OBSIDIAN).apply(count(1, 4)))
			.add(item(END_STONE).apply(count(3, 9)))
			.add(item(CHORUS_FRUIT).apply(count(1, 5)))
			.add(item(POPPED_CHORUS_FRUIT).setWeight(2).apply(count(2, 5)))
			.add(item(PURPUR_BLOCK).apply(count(6, 12)))
			.add(item(PHANTOM_MEMBRANE).setWeight(3).apply(count(1, 3)))
			.add(item(ENDER_PEARL).setWeight(3).apply(count(1, 2)))
			.add(item(SHULKER_SHELL).setWeight(5).apply(count(1, 2)))
			.add(item(FIREWORK_STAR).apply(
				component(DataComponents.FIREWORK_EXPLOSION, new FireworkExplosion(
					FireworkExplosion.Shape.SMALL_BALL, new IntArrayList(new int[]{8073150}), new IntArrayList(new int[]{12801229}), false, false
				))
			))
			.add(item(FIREWORK_STAR).apply(component(DataComponents.FIREWORK_EXPLOSION, new FireworkExplosion(
				FireworkExplosion.Shape.SMALL_BALL, new IntArrayList(new int[]{8073150}), new IntArrayList(new int[]{12801229}), false, true
			))))
			.add(item(FIREWORK_STAR).apply(component(DataComponents.FIREWORK_EXPLOSION, new FireworkExplosion(
				FireworkExplosion.Shape.SMALL_BALL, new IntArrayList(new int[]{12801229}), new IntArrayList(new int[]{8073150}), true, false
			))))
			.add(item(PAPER).setWeight(3).apply(count(1, 5)))
			.add(item(END_ROD).setWeight(3).apply(count(1, 5)))
			.add(item(DYE.magenta()))
			.add(item(DYE.purple()))
			.add(item(DYE.black()))
		));

		var voidFishingTreasure = fishing.apply(VOID_FISHING_TREASURE, lootTable().withPool(pool()
			.add(item(EYE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(7).apply(count(1, 2)))
			.add(item(SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(7).apply(count(1, 2)))
			.add(item(END_CRYSTAL).setWeight(5).apply(count(1, 2)))
			.add(item(END_CRYSTAL).setWeight(3).apply(count(2, 3)))
			.add(item(ENDERITE_UPGRADE_SMITHING_TEMPLATE).setWeight(11))
			.add(item(WINGED_KEY).setWeight(11))
			.add(item(BOOK).setWeight(2).apply(enchant(enchantments, 30, 40).withOptions(enchantments.getOrThrow(EnchantmentTags.ON_RANDOM_LOOT))
			))
			.add(item(BOOK).setWeight(5).apply(enchant(enchantments, 17, 29).withOptions(enchantments.getOrThrow(EnchantmentTags.ON_RANDOM_LOOT))
			))
		));

		fishing.apply(VOID_FISHING_FISHER_OF_VOIDS, lootTable().withPool(pool().add(item(FISHER_OF_VOIDS)
			.apply(damage(0.15f, 0.75f))
		)));

		var voidFishingAmethystBiomes = fishing.apply(VOID_FISHING_LOCATION_AMETHYST_BIOMES, lootTable().withPool(pool()
			.add(item(AMETHYST_BUDFISH).setWeight(16))
			.add(item(AMETHYST_SHARD).setWeight(5).apply(count(2, 4)))
			.add(item(QUARTZ).setWeight(5).apply(count(3, 6)))
			.add(item(AMETHYST_BLOCK).setWeight(3).apply(count(2, 3)))
			.add(item(BUDDING_AMETHYST).setWeight(1))
		));

		var voidFishingFieryHills = fishing.apply(VOID_FISHING_LOCATION_FIERY_HILLS, lootTable().withPool(pool()
			.add(item(FLAREFIN_KOI).setWeight(20))
			.add(item(BLAZE_ROD).setWeight(3).apply(count(1, 2)))
			.add(item(MAGMA_BLOCK).setWeight(6).apply(count(2, 4)))
			.add(item(GLOWSTONE_DUST).setWeight(7).apply(count(3, 7)))
			.add(item(GHAST_TEAR))
		));

		var voidFishingFleshTundra = fishing.apply(VOID_FISHING_LOCATION_FLESH_TUNDRA, lootTable().withPool(pool()
			.add(item(CRIMSON_TIGERFISH).setWeight(27))
			.add(item(FLESHY_PIRANHA).setWeight(19))
			.add(item(ROTTEN_FLESH).setWeight(16).apply(count(3, 6)))
			.add(item(NETHER_WART_BLOCK).setWeight(12).apply(count(2, 3)))
			.add(item(GUNPOWDER).setWeight(12).apply(count(1, 5)))
			.add(item(BONE).setWeight(14).apply(count(1, 4)))
		));

		var voidFishingFrozenSpikes = fishing.apply(VOID_FISHING_LOCATION_FROZEN_SPIKES, lootTable().withPool(pool()
			.add(item(FROST_MINNOW).setWeight(7))
			.add(item(ICE).apply(count(2, 4)))
			.add(item(PACKED_ICE).apply(count(2, 4)))
			.add(item(BLUE_ICE).apply(count(2, 3)))
			.add(item(SNOW_BLOCK).apply(count(2, 4)))
			.add(item(SNOWBALL).apply(count(3, 8)))
		));

		var voidFishingVanillaBiomes = fishing.apply(VOID_FISHING_LOCATION_VANILLA_BIOMES, lootTable().withPool(pool()
			.add(item(OVERGROWN_COD).setWeight(8))
			.add(item(CHORUS_FLOWER).setWeight(3).apply(count(1, 2)))
			.add(item(ENDER_EYE).setWeight(2).apply(count(1, 2)))
			.add(item(CHORUS_PLANT).setWeight(4).apply(count(3, 8)))
		));

		var voidFishingPrismarineForest = fishing.apply(VOID_FISHING_LOCATION_PRISMARINE_FOREST, lootTable().withPool(pool()
			.add(item(BUBBLEFISH).setWeight(12))
			.add(item(PRISMARINE).setWeight(6).apply(count(3, 5)))
			.add(item(PRISMARINE_CRYSTALS).setWeight(5).apply(count(2, 6)))
			.add(item(GLOW_INK_SAC).setWeight(5).apply(count(1, 2)))
		));

		var voidFishingTheHallow = fishing.apply(VOID_FISHING_LOCATION_THE_HALLOW, lootTable().withPool(pool()
			.add(item(PRISMITE).setWeight(25))
			.add(item(STARLIGHT_SOOT).setWeight(9).apply(count(2, 4)))
			.add(item(CHERRY_LEAVES).setWeight(6).apply(count(2, 5)))
			.add(item(PINK_PETALS).setWeight(6).apply(count(3, 6)))
		));

		var voidFishingWarpedMarsh = fishing.apply(VOID_FISHING_LOCATION_WARPED_MARSH, lootTable().withPool(pool()
			.add(item(GOOSH).setWeight(20))
			.add(item(MOSS_BLOCK).setWeight(3).apply(count(3, 5)))
			.add(item(VERDANT_FROGLIGHT).setWeight(6).apply(count(1, 2)))
			// extra
			.add(item(ASHEN_FROGLIGHT).setWeight(6).apply(count(1, 2)))
		));

		var voidFishingEndlessDunes = fishing.apply(VOID_FISHING_LOCATION_ENDLESS_DUNES, lootTable().withPool(pool()
			.add(item(POTASSIFISH).setWeight(4))
			.add(item(CACTUS_FLOWER).setWeight(5).apply(count(1, 2)))
			.add(item(CACTUS).setWeight(5).apply(count(2, 3)))
			.add(item(SAND).setWeight(3).apply(count(2, 3)))
			.add(item(DEAD_BUSH).setWeight(2))
			.add(item(DRY_SHORT_GRASS).apply(count(2, 3)))
			.add(item(DRY_TALL_GRASS).apply(count(1, 2)))
		));

		var voidFishingFish = fishing.apply(VOID_FISHING_FISH, lootTable().withPool(pool()
			.add(item(ENDER_KOI).setWeight(15).apply(count(2, 4)))
			.add(item(CRYSTAL_HEARTFISH).setWeight(4))
			.add(lootTable(voidFishingTheHallow).setWeight(30).when(biome(biomes.getOrThrow(StellarityBiomes.THE_HALLOW))))
			.add(lootTable(voidFishingFleshTundra).setWeight(30).when(biome(biomes.getOrThrow(StellarityBiomes.FLESH_TUNDRA))))
			.add(lootTable(voidFishingWarpedMarsh).setWeight(30).when(biome(biomes.getOrThrow(StellarityBiomes.WARPED_MARSH))))
			.add(lootTable(voidFishingEndlessDunes).setWeight(30).when(biome(biomes.getOrThrow(StellarityBiomes.ENDLESS_DUNES))))
			.add(lootTable(voidFishingFrozenSpikes).setWeight(30).when(biome(biomes.getOrThrow(StellarityBiomes.FROZEN_SPIKES))))
			.add(lootTable(voidFishingVanillaBiomes).when(any(
				biome(biomes.getOrThrow(Biomes.END_BARRENS)),
				biome(biomes.getOrThrow(Biomes.END_HIGHLANDS)),
				biome(biomes.getOrThrow(Biomes.END_MIDLANDS)),
				biome(biomes.getOrThrow(Biomes.SMALL_END_ISLANDS))
			)))
			.add(lootTable(voidFishingFieryHills).setWeight(30).when(biome(biomes.getOrThrow(StellarityBiomes.FIERY_HILLS))))
			.add(lootTable(voidFishingAmethystBiomes).when(any(
				biome(biomes.getOrThrow(StellarityBiomes.AMETHYST_FOREST)),
				biome(biomes.getOrThrow(StellarityBiomes.CRYSTAL_CRAGS))
			)))
			.add(lootTable(voidFishingPrismarineForest).setWeight(30).when(biome(biomes.getOrThrow(StellarityBiomes.PRISMARINE_FOREST))))
		));

		fishing.apply(VOID_FISHING_EVENT, lootTable().withPool(pool()
			.add(lootTable(voidFishingJunk).setWeight(15).setQuality(-2))
			.add(lootTable(voidFishingTreasure).setWeight(4).setQuality(2))
			.add(lootTable(voidFishingFish).setWeight(70).setQuality(-1))
		));

		chest.apply(FLOATING_TREASURE, lootTable()
			.withPool(pool()
				.add(item(BOOK_OF_CONVEYANCE))
				.add(item(BOOK_OF_JINX))
				.add(item(BOOK_OF_LIGHT))
				.add(item(BOOK_OF_OBSTRUCT))
				.add(item(BOOK_OF_RETURN))
				.add(item(BOOK_OF_UPDRAFT))
				.when(chance(0.2f))
			).withPool(pool().add(item(GILDED_PURPUR_KEY).when(chance(0.5f))))
			.withPool(pool()
				.add(item(DIAMOND_AXE))
				.add(item(DIAMOND_HOE))
				.add(item(DIAMOND_HOE))
				.add(item(DIAMOND_PICKAXE))
				.add(item(DIAMOND_SHOVEL))
				.add(item(DIAMOND_SWORD))
				.add(item(DIAMOND_HELMET))
				.add(item(DIAMOND_CHESTPLATE))
				.add(item(DIAMOND_LEGGINGS))
				.add(item(DIAMOND_BOOTS))
				.apply(enchant(enchantments, 30, 60))
			).withPool(pool().setRolls(num(8))
				.add(item(ENDERITE_SHARD).apply(count(1, 5)))
				.add(item(HALLOWED_INGOT).apply(count(1, 4)))
				.add(item(LUCK_POTION))
				.add(item(ENDERMAN_HAND))
				.add(lootTable(voidFishingFish).apply(count(1, 3)))
				.add(item(PURPUR_BLOCK).apply(count(6, 12)))
				.add(item(PURPUR_PILLAR).apply(count(4, 8)))
				.add(item(FRIED_CHORUS_FRUIT).apply(count(3, 7)))
				.add(item(END_CRYSTAL))
				.add(item(ASHEN_FROGLIGHT).apply(count(2, 8)))
				.add(item(CHORUS_FRUIT).apply(count(4, 10)))
				.add(item(ENDER_PEARL).apply(count(1, 4)))
			)
		);

		chest.apply(EXIT_PORTAL, lootTable()
			.withPool(pool().add(item(END_CRYSTAL).apply(count(4))))
			.withPool(pool().add(item(BONE).apply(countAdd(num(2, 5)))))
			.withPool(pool().add(item(STRING).apply(countAdd(num(2, 5)))))
			.withPool(pool().add(item(GUNPOWDER).apply(countAdd(num(2, 5)))))
			.withPool(pool().setRolls(num(1, 2))
				.add(item(OBSIDIAN).setWeight(2).apply(countAdd(num(1, 3))))
				.add(item(CRYING_OBSIDIAN).setWeight(1).apply(countAdd(num(1, 3))))
			)
			.withPool(pool().add(item(ENCHANTED_BOOK)))
		);

		chest.apply(DUNGEON, lootTable()
			.withPool(pool().add(item(ENDERITE_SHARD).apply(count(1, 2))))
			.withPool(pool().setRolls(num(1, 2))
				.add(item(IRON_INGOT).setWeight(12).apply(count(1, 2)))
				.add(item(GOLD_INGOT).setWeight(9).apply(count(1, 2)))
			)
			.withPool(pool().setRolls(num(3))
				.add(item(END_CRYSTAL).setWeight(7))
				.add(item(ENDER_PEARL).setWeight(6).apply(count(1, 2)))
				.add(item(PHANTOM_ITEM_FRAME).setWeight(6).apply(count(1, 2)))
				.add(item(CHORUS_FRUIT).setWeight(8).apply(count(1, 2)))
				.add(item(BOOK).setWeight(5).apply(enchant(enchantments, 25, 35)))
				.add(empty().setWeight(2))
				.add(item(ENDER_EYE).setWeight(3).apply(count(1, 2)))
			)
			.withPool(pool().add(empty().setWeight(4)).add(item(SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE)))
			.withPool(pool().add(empty().setWeight(9)).add(item(ENDERITE_UPGRADE_SMITHING_TEMPLATE)))
		);

		chest.apply(CAMPSITE_TRASH, lootTable().withPool(pool().setRolls(num(4, 7))
			.add(item(STICK).apply(count(1, 2)))
			.add(item(PAPER).apply(count(1, 2)))
			.add(item(FEATHER).apply(count(2, 4)))
			.add(item(GOLD_NUGGET).apply(count(2, 4)))
			.add(item(COARSE_ENDER_DIRT).apply(count(1, 2)))
			.add(item(BONE_MEAL).apply(count(2, 5)))
			.add(item(PITCHER_PLANT))
			.add(item(TORCHFLOWER))
			.add(item(END_STONE))
			.add(item(POPPED_CHORUS_FRUIT))
		));
		chest.apply(CAMPSITE_FOOD, lootTable().withPool(pool().setRolls(num(4, 6))
			.add(item(WHEAT).setWeight(8).apply(count(1, 3)))
			.add(item(BEETROOT).setWeight(10).apply(count(1, 4)))
			.add(item(CARROT).setWeight(10).apply(count(1, 4)))
			.add(item(POTATO).setWeight(10).apply(count(1, 4)))
			.add(item(BREAD).setWeight(10).apply(count(1, 3)))
			.add(item(CHORUS_FRUIT).setWeight(8).apply(count(1, 3)))
		));
		final var vexTrim = trimPatterns.getOrThrow(TrimPatterns.VEX);
		final var campsiteTentEmeraldBooks = pool().setRolls(num(3, 4))
			.add(item(EMERALD_BLOCK).setQuality(1))
			.add(item(EMERALD).setWeight(8).apply(count(1, 2)))
			.add(item(BOOK).setWeight(10))
			.add(item(BOOK).setQuality(1).apply(enchant(enchantments, 30, 40)));
		final var campsiteTentArmor = pool().setRolls(num(1, 2))
			.add(item(IRON_HELMET))
			.add(item(IRON_CHESTPLATE))
			.add(item(IRON_LEGGINGS))
			.add(item(IRON_BOOTS))
			.apply(enchant(enchantments, 20, 32).when(randomChance(0.5f)))
			.apply(damage(0.4f, 0.88f))
			.apply(component(DataComponents.TRIM, new ArmorTrim(trimMaterials.getOrThrow(TrimMaterials.IRON), vexTrim)).when(randomChance(0.3333f)))
			.apply(component(DataComponents.TRIM, new ArmorTrim(trimMaterials.getOrThrow(TrimMaterials.GOLD), vexTrim)).when(randomChance(0.3333f)))
			.apply(component(DataComponents.TRIM, new ArmorTrim(trimMaterials.getOrThrow(TrimMaterials.EMERALD), vexTrim)).when(randomChance(0.3333f))
			);
		var campsiteTentTools = pool().setRolls(num(1, 2))
			.add(item(IRON_AXE))
			.add(item(IRON_SWORD))
			.add(item(IRON_SPEAR))
			.add(item(DIAMOND_AXE))
			.add(item(DIAMOND_SWORD))
			.add(item(DIAMOND_SPEAR))
			.add(item(CROSSBOW))
			.add(item(SHIELD))
			.apply(enchant(enchantments, 20, 32).when(randomChance(0.5f)))
			.apply(damage(0.4f, 0.88f));
		var campsiteTentArrows = pool().add(item(ARROW).apply(count(9, 18)));
		var campsiteTentFood = pool().setRolls(num(2, 3))
			.add(item(SPLASH_POTION).setWeight(8).apply(potion(Potions.LONG_REGENERATION)))
			.add(item(SPLASH_POTION).setWeight(8).apply(potion(Potions.STRONG_HEALING)))
			.add(item(CHORUS_PIE).setWeight(22).apply(count(1, 2)))
			.add(item(CHORUS_JUICE))
			.add(alternatives(
				item(ENCHANTED_GOLDEN_APPLE).when(randomChance(0.1f)),
				item(GOLDEN_APPLE).setWeight(3)
			));
		chest.apply(CAMPSITE_TENT, lootTable()
			.withPool(pool().add(item(ENDERITE_SHARD).apply(count(2, 5))))
			.withPool(campsiteTentEmeraldBooks)
			.withPool(campsiteTentArmor)
			.withPool(pool().add(item(END_VILLAGE_MAP)
				.apply(modifiers.getOrThrow(StellarityItemModifiers.END_VILLAGE_MAP))
			))
			.withPool(campsiteTentTools)
			.withPool(campsiteTentArrows)
			.withPool(campsiteTentFood)
		);
		chest.apply(CAMPSITE_TENT_2, lootTable()
			.withPool(pool().add(item(ENDERITE_SHARD).apply(count(1, 3))))
			.withPool(campsiteTentEmeraldBooks.setRolls(num(2)))
			.withPool(campsiteTentArmor.setRolls(num(1)))
			.withPool(campsiteTentTools)
			.withPool(campsiteTentArrows)
			.withPool(campsiteTentFood)
		);

		chest.apply(END_VILLAGE_APIARY, lootTable().withPool(pool().setRolls(num(4, 6))
			.add(item(HONEYCOMB_BLOCK).apply(count(1, 2)))
			.add(item(HONEYCOMB).setWeight(3).apply(count(2, 3)))
			.add(item(HONEY_BOTTLE).setWeight(2))
			.add(item(HONEY_BLOCK).apply(count(1, 2)))
		));
		chest.apply(END_VILLAGE_ARCHER_TOWER, lootTable()
			.withPool(pool().setRolls(num(2, 4)).add(item(ARROW).apply(count(binomial(14, 0.44f)))))
			.withPool(pool().add(item(BOW).apply(damage(0.1f, 0.77f)).apply(enchant(enchantments, 30, 30))))
		);
		chest.apply(END_VILLAGE_ARMORER, lootTable()
			.withPool(pool().setRolls(num(1, 2))
				.add(item(IRON_CHESTPLATE).apply(enchant(enchantments, 29, 39)))
				.add(item(IRON_HELMET).apply(enchant(enchantments, 29, 39)))
				.add(item(IRON_LEGGINGS).apply(enchant(enchantments, 29, 39)))
				.add(item(IRON_BOOTS).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_CHESTPLATE).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_HELMET).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_LEGGINGS).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_BOOTS).apply(enchant(enchantments, 29, 39)))
			).withPool(pool().setRolls(num(5, 7))
				.add(item(COAL).setWeight(10).apply(count(2, 3)))
				.add(group(item(GOLD_INGOT).setWeight(8), item(IRON_INGOT).setWeight(8)))
			)
		);
		chest.apply(END_VILLAGE_BUTCHER, lootTable()
			.withPool(pool().setRolls(num(5, 7)).add(item(BEEF)).add(item(MUTTON)).add(item(PORKCHOP)).add(item(RABBIT)))
			.withPool(pool().setRolls(num(7)).add(item(ICE)).add(item(SNOWBALL)).apply(count(1, 2)))
		);
		chest.apply(END_VILLAGE_CARTOGRAPHER, lootTable()
			.withPool(pool().setRolls(num(4, 6))
				.add(item(MAP).setWeight(7))
				.add(item(PAPER).setWeight(15).apply(count(2, 3)))
				.add(item(COMPASS).setWeight(2))
				.add(item(SHEARS))
				.add(item(GLASS_PANE).setWeight(4).apply(count(1, 2)))
			).withPool(pool().setRolls(num(-1, 1)).add(item(END_CITY_MAP).apply(modifiers.getOrThrow(StellarityItemModifiers.END_CITY_MAP))))
		);
		chest.apply(END_VILLAGE_CARTOGRAPHER_SHULKER_BOX, lootTable().withPool(pool().setRolls(num(2, 3))
			.add(item(PAPER).apply(count(1, 3))).add(item(GLASS_PANE).apply(count(1, 2)))
		));
		chest.apply(END_VILLAGE_CLERIC, lootTable().withPool(pool().setRolls(num(6, 7))
			.add(item(NETHER_WART).setWeight(6).apply(count(2, 4)))
			.add(item(BLAZE_POWDER).setWeight(6).apply(count(1, 2)))
			.add(item(POTION).setWeight(4).apply(potion(Potions.WATER)))
			.add(item(GOLD_INGOT).setWeight(2).apply(count(1, 2)))
			.add(item(ROTTEN_FLESH).setWeight(4).setQuality(-1).apply(count(2, 3)))
			.add(item(EXPERIENCE_BOTTLE).setQuality(1).setWeight(2).apply(count(1, 2)))
		));
		chest.apply(END_VILLAGE_FISHERMAN, lootTable()
			.withPool(pool().setRolls(num(5, 7)).add(item(SALMON)).add(item(COD)))
			.withPool(pool().setRolls(num(7)).add(group(item(ICE), item(SNOWBALL))).apply(count(1, 2)))
		);
		chest.apply(END_VILLAGE_FISHERMAN_SHULKER_BOX, lootTable()
			.withPool(pool().setRolls(num(-1, 1)).add(item(FISHING_ROD).apply(damage(0.2f, 0.85f))))
			.withPool(pool().setRolls(num(0, 1)).add(item(PRISMARINE_CRYSTALS).apply(count(2, 4))))
			.withPool(pool().setRolls(num(0, 2)).add(item(LILY_PAD)).add(item(STICK)).add(alternatives(
				item(GLOW_INK_SAC).when(randomChance(0.5f)),
				item(INK_SAC)
			)))
		);
		chest.apply(END_VILLAGE_FLETCHER, lootTable().withPool(pool().setRolls(num(5, 7))
			.add(item(ARROW).setWeight(9).apply(count(2, 5)))
			.add(item(FEATHER).setWeight(6).apply(count(1, 2)))
			.add(item(FLINT).setWeight(6).apply(count(1, 2)))
			.add(item(STICK).setWeight(6).apply(count(1, 2)))
			.add(item(BOW).setWeight(3).apply(damage(0.4f, 0.9f)))
			.add(item(BOOK).setQuality(1).setWeight(4).apply(
				enchant(enchantments, Enchantments.POWER, Enchantments.PUNCH, Enchantments.FLAME, Enchantments.INFINITY, Enchantments.MENDING)
			))
		));
		chest.apply(END_VILLAGE_FLETCHER_SHULKER_BOX, lootTable().withPool(pool().setRolls(num(2, 3))
			.add(item(FEATHER).setWeight(6).apply(count(1, 2)))
			.add(item(FLINT).setWeight(6).apply(count(1, 2)))
			.add(item(STICK).setWeight(6).apply(count(1, 2)))
		));
		chest.apply(END_VILLAGE_LEATHERWORKER, lootTable().withPool(pool().setRolls(num(3, 5))
			.add(item(LEATHER).setWeight(9).apply(count(4, 6)))
			.add(item(LEATHER_CHESTPLATE).setWeight(4).apply(enchant()))
			.add(item(LEATHER_BOOTS).setWeight(4).apply(enchant()))
			.add(item(LEATHER_HELMET).setWeight(4).apply(enchant()))
			.add(item(LEATHER_LEGGINGS).setWeight(4).apply(enchant()))
			.add(item(SADDLE).setWeight(3).setQuality(1))
			.add(item(LEATHER_HORSE_ARMOR))
		));
		chest.apply(END_VILLAGE_LIBRARIAN, lootTable()
			.withPool(pool().setRolls(num(5, 7))
				.add(item(BOOK).setQuality(-1).setWeight(7).apply(count(1, 2)))
				.add(item(PAPER).setWeight(6).setQuality(-1).apply(count(1, 2)))
				.add(item(BOOK).setWeight(5).setQuality(1).apply(enchant(enchantments, 25, 35)))
				.add(item(FEATHER).setQuality(-1).setWeight(4).apply(count(0, 2)))
				.add(item(INK_SAC).setWeight(3).setQuality(-1).apply(count(0, 2)))
			).withPool(pool().setRolls(num(0, 1)).add(item(COMPASS)))
		);
		chest.apply(END_VILLAGE_MARKET, lootTable().withPool(pool().setRolls(num(4, 6))
			.add(item(GOLD_NUGGET).apply(count(1, 3)))
			.add(item(IRON_NUGGET).apply(count(1, 3)))
			.add(item(COPPER_NUGGET).apply(count(1, 3)))
			.add(item(BOOK)).add(item(FEATHER)).add(item(STRING)).add(item(LANTERN)).add(item(EMERALD))
		));
		chest.apply(END_VILLAGE_MASON, lootTable().withPool(pool().setRolls(num(5, 7))
			.add(item(BRICK).setWeight(2).apply(count(2, 3)))
			.add(item(CLAY_BALL).setWeight(3).apply(count(2, 4)))
			.add(item(END_STONE).setWeight(2).apply(countAdd(2, 3)))
			.add(item(END_STONE_BRICKS).setWeight(4).apply(count(3, 4)))
			.add(item(GLAZED_TERRACOTTA.magenta())).add(item(GLAZED_TERRACOTTA.purple())).add(item(GLAZED_TERRACOTTA.pink()))
		));
		chest.apply(END_VILLAGE_SHEPHERD, lootTable().withPool(pool().setRolls(num(3, 5))
			.add(item(WOOL.white()).setWeight(6).apply(countAdd(1, 3)))
			.add(item(WOOL.purple()).setWeight(3).apply(countAdd(1, 3)))
			.add(item(WOOL.magenta()).setWeight(2).apply(countAdd(1, 3)))
			.add(item(WOOL.pink()).setWeight(2).apply(countAdd(1, 3)))
			.add(item(SHEARS).setQuality(1)).add(item(PAINTING).setWeight(4))
		));
		chest.apply(END_VILLAGE_SHEPHERD_SHULKER_BOX, lootTable().withPool(pool().setRolls(num(0, 2)).add(item(WHEAT).apply(count(1, 2)))));
		chest.apply(END_VILLAGE_TOOLSMITH, lootTable()
			.withPool(pool().setRolls(num(1, 2))
				.add(item(DIAMOND_AXE).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_PICKAXE).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_SHOVEL).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_HOE).apply(enchant(enchantments, 29, 39)))
				.add(item(IRON_AXE).apply(enchant(enchantments, 29, 39)))
				.add(item(IRON_PICKAXE).apply(enchant(enchantments, 29, 39)))
				.add(item(IRON_SHOVEL).apply(enchant(enchantments, 29, 39)))
				.add(item(IRON_HOE).apply(enchant(enchantments, 29, 39)))
			).withPool(pool().setRolls(num(5, 7))
				.add(item(COAL).setWeight(10).apply(count(2, 3)))
				.add(group(item(GOLD_INGOT).setWeight(8), item(IRON_INGOT).setWeight(8)))
			).apply(count(1, 2))
		);
		chest.apply(END_VILLAGE_TREE_FARM_1, lootTable()
			.withPool(pool().setRolls(num(1, 2))
				.add(item(OAK_LOG).apply(count(2, 3)))
				.add(item(OAK_SAPLING).apply(count(1, 2)))
				.add(item(OAK_LEAVES).apply(count(3, 5)))
			).withPool(pool().setRolls(num(1, 2))
				.add(item(BIRCH_LOG).apply(count(2, 3)))
				.add(item(BIRCH_SAPLING).apply(count(1, 2)))
				.add(item(BIRCH_LEAVES).apply(count(3, 5)))
			).withPool(pool().setRolls(num(1, 2))
				.add(item(DARK_OAK_LOG).apply(count(2, 3)))
				.add(item(DARK_OAK_SAPLING).apply(count(1, 2)))
				.add(item(DARK_OAK_LEAVES).apply(count(3, 5)))
			).withPool(pool().setRolls(num(1, 2))
				.add(item(PALE_OAK_LOG).apply(count(2, 3)))
				.add(item(PALE_OAK_SAPLING).apply(count(1, 2)))
				.add(item(PALE_OAK_LEAVES).apply(count(3, 5)))
			)
		);
		chest.apply(END_VILLAGE_TREE_FARM_2, lootTable()
			.withPool(pool().setRolls(num(1, 2))
				.add(item(ACACIA_LOG).apply(count(2, 3)))
				.add(item(ACACIA_SAPLING).apply(count(1, 2)))
				.add(item(ACACIA_LEAVES).apply(count(3, 5)))
			).withPool(pool().setRolls(num(1, 2))
				.add(item(SPRUCE_LOG).apply(count(2, 3)))
				.add(item(SPRUCE_SAPLING).apply(count(1, 2)))
				.add(item(SPRUCE_LEAVES).apply(count(3, 5)))
			).withPool(pool().setRolls(num(1, 2))
				.add(item(JUNGLE_LOG).apply(count(2, 3)))
				.add(item(JUNGLE_SAPLING).apply(count(1, 2)))
				.add(item(JUNGLE_LEAVES).apply(count(3, 5)))
				.add(item(COCOA_BEANS).apply(count(1, 2)))
			)
		);
		chest.apply(END_VILLAGE_WEAPONSMITH, lootTable()
			.withPool(pool().setRolls(num(1, 2))
				.add(item(IRON_SWORD).apply(enchant(enchantments, 29, 39)))
				.add(item(IRON_SPEAR).apply(enchant(enchantments, 29, 39)))
				.add(item(GOLDEN_SWORD).apply(enchant(enchantments, 29, 39)))
				.add(item(GOLDEN_SPEAR).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_SWORD).apply(enchant(enchantments, 29, 39)))
				.add(item(DIAMOND_SPEAR).apply(enchant(enchantments, 29, 39)))
			).withPool(pool().setRolls(num(5, 7))
				.add(item(COAL).setWeight(10).apply(count(2, 3)))
				.add(group(item(GOLD_INGOT).setWeight(8), item(IRON_INGOT).setWeight(8)))
				.apply(count(1, 3))
			)
		);


		var endVillageHouseCommon = chest.apply(END_VILLAGE_HOUSE_COMMON, lootTable().withPool(pool().setRolls(num(3, 4))
			.add(item(GOLD_NUGGET).apply(count(1, 3)))
			.add(item(DANDELION).setWeight(2)).add(item(POPPY))
			.add(item(POTATO).setWeight(10).apply(count(1, 3)))
			.add(item(BREAD).setWeight(10).apply(count(1, 4)))
			.add(item(APPLE).setWeight(10).apply(count(1, 3)))
			.add(item(BOOK)).add(item(FEATHER)).add(item(FEATHER).setWeight(2).apply(count(1, 3)))
		));

		chest.apply(END_VILLAGE_HOUSE_BOOKWORM, lootTable()
			.withPool(pool().setRolls(num(3)).add(item(BOOK).apply(count(1, 2))))
			.withPool(pool().setRolls(num(1)).add(lootTable(endVillageHouseCommon)))
		);

		chest.apply(END_VILLAGE_HOUSE_LUSH, lootTable()
			.withPool(pool().setRolls(num(3))
				.add(item(MOSS_BLOCK).apply(count(1, 2)))
				.add(item(PALE_MOSS_BLOCK).apply(count(1, 2)))
				.add(item(GLOW_BERRIES).apply(count(2, 3)))
			).withPool(pool().setRolls(num(1)).add(lootTable(endVillageHouseCommon)))
		);
		chest.apply(END_VILLAGE_HOUSE_MUSIC, lootTable()
			.withPool(pool().setRolls(num(3))
				.add(item(MUSIC_DISC_STRAD)).add(item(MUSIC_DISC_CAT)).add(item(MUSIC_DISC_WAIT)).add(item(MUSIC_DISC_MALL)).add(empty().setWeight(3))
			).withPool(pool().setRolls(num(1)).add(lootTable(endVillageHouseCommon)))
		);
		chest.apply(END_VILLAGE_HOUSE_REGULAR, lootTable().withPool(pool().setRolls(num(1)).add(lootTable(endVillageHouseCommon))));
		chest.apply(END_VILLAGE_HOUSE_REGULAR_SHULKER_BOX, lootTable().withPool(pool().setRolls(num(2))
			.add(lootTable(endVillageHouseCommon).setWeight(37))
			.add(item(EMERALD).setWeight(2).apply(count(1, 3)))
		));
		chest.apply(END_VILLAGE_HOUSE_WARPED, lootTable()
			.withPool(pool().setRolls(num(3))
				.add(item(WARPED_WART_BLOCK).apply(count(1, 2)))
				.add(item(WARPED_FUNGUS).apply(count(2, 3)))).withPool(pool().setRolls(num(1))
				.add(lootTable(endVillageHouseCommon)))
		);
		chest.apply(END_VILLAGE_CENTER_AETHER, lootTable()
			.withPool(pool().setRolls(num(4, 6)).add(item(WOOL.lightBlue()).apply(count(1, 3))).add(item(WARPED_FENCE)))
			.withPool(pool().setRolls(num(1)).add(item(GLOWSTONE).apply(count(2, 5))))
			.withPool(pool().setRolls(num(0, 1)).add(item(WATER_BUCKET)))
		);
		chest.apply(END_VILLAGE_CENTER_TOWN_HALL, lootTable()
			.withPool(pool().setRolls(num(3)).setBonusRolls(binomialf(1, 0.25f))
				.add(item(IRON_INGOT).setWeight(10).apply(count(1, 2)))
				.add(item(GOLD_INGOT).setWeight(7).apply(count(1, 2)))
				.add(item(DIAMOND).setWeight(2))
			).withPool(pool().setRolls(num(3))
				.add(item(WHEAT).apply(count(2)))
				.add(item(APPLE).apply(count(1, 2)))
				.add(item(BREAD).apply(count(2)))
			).withPool(pool().setRolls(num(0, 3))
				.add(item(LEATHER).apply(count(1, 3))).add(item(WOOL.white()).apply(count(1, 2)))
			).withPool(pool().setRolls(num(2))
				.add(item(IRON_NUGGET).apply(count(3, 6))).add(item(GOLD_NUGGET).apply(count(3, 6)))
			)
		);
		chest.apply(END_VILLAGE_CENTER_MARKET_BAKER, lootTable().withPool(pool().setRolls(num(5, 7))
			.add(item(BREAD).setWeight(2))
			.add(item(COOKIE).setWeight(1).apply(count(1, 2)))
			.add(item(CAKE).setQuality(1))
		));
		chest.apply(END_VILLAGE_CENTER_MARKET_ENCHANTS, lootTable().withPool(pool().setRolls(num(5, 7))
			.add(item(BOOK).setWeight(12).setQuality(-2).apply(countAdd(1, 2)))
			.add(item(PAPER).setQuality(-4).setWeight(9).apply(countAdd(num(1, 4))))
			.add(item(ENCHANTED_BOOK).setWeight(4).setQuality(3).apply(enchant(enchantments, 20, 30)))
			.add(item(OBSIDIAN).setWeight(5).apply(count(1, 3)))
			.add(item(AMETHYST_SHARD).setWeight(8).apply(count(2, 3)))
		));
		chest.apply(END_VILLAGE_CENTER_MARKET_EXPLORER, lootTable().withPool(pool().setRolls(num(5, 7))
			.add(item(MAP).setWeight(10).setQuality(-1).apply(count(1, 2)))
			.add(item(PAPER).setQuality(-2).setWeight(15).apply(count(1, 3)))
			.add(item(COMPASS).setWeight(5))
		));

		chest.apply(END_SHIPWRECK_MAPS, lootTable()
			.withPool(pool()
				.add(item(END_CITY_MAP).apply(modifiers.getOrThrow(StellarityItemModifiers.END_CITY_MAP)))
				.add(item(FLOATING_TREASURE_MAP).apply(modifiers.getOrThrow(StellarityItemModifiers.FLOATING_TREASURE_MAP)))
			).withPool(pool().setRolls(num(10))
				.add(item(MAP).setWeight(3))
				.add(item(PAPER).setWeight(18).apply(count(1, 3)))
				.add(item(FEATHER).setWeight(8).apply(count(1, 2)))
				.add(item(WRITTEN_BOOK).setWeight(3))
				.add(item(BOOK).setWeight(8).apply(count(1, 2)))
				.add(item(BOOK).setWeight(2).setQuality(1).apply(enchant(enchantments, 25, 35)))
			).withPool(pool().add(item(ENDER_EYE).apply(count(1, 4))))
		);

		chest.apply(END_SHIPWRECK_SUPPLIES, lootTable()
			.withPool(pool().setRolls(num(10))
				.add(item(MAP).setWeight(3))
				.add(item(PAPER).setWeight(18).apply(count(1, 3)))
				.add(item(FEATHER).setWeight(8).apply(count(1, 2)))
				.add(item(WRITTEN_BOOK).setWeight(3))
				.add(item(BOOK).setWeight(8).apply(count(1, 2)))
				.add(item(BOOK).setWeight(2).setQuality(1).apply(enchant(enchantments, 25, 35)))
			).withPool(pool().add(item(ENDER_EYE).apply(count(1, 4))))
		);

		chest.apply(END_SHIPWRECK_TREASURE, lootTable()
			.withPool(pool().setRolls(num(2, 4))
				.add(item(DRAGON_BREATH).setWeight(2).apply(count(1, 4)))
				.add(item(GOLD_INGOT).setWeight(3).apply(count(2, 4)))
				.add(item(EMERALD).setWeight(2).apply(count(1, 3)))
				.add(item(DIAMOND).setWeight(2).apply(count(1, 3)))
			).withPool(pool().setRolls(num(2, 3))
				.add(item(GOLD_NUGGET).setWeight(10).apply(count(4, 12)))
				.add(item(LAPIS_LAZULI).setWeight(30).apply(count(2, 6)))
			).withPool(pool().add(empty()).add(item(EYE_ARMOR_TRIM_SMITHING_TEMPLATE)))
			.withPool(pool().add(empty().setWeight(2)).add(item(ENDERITE_UPGRADE_SMITHING_TEMPLATE)))
		);

		var strongholdRandomPotion = chest.apply(STRONGHOLD_RANDOM_POTION, lootTable().withPool(pool()
			.add(item(ENDURANCE_POTION).setWeight(10))
			.add(item(LIFEFORCE_POTION).setWeight(10))
			.add(item(LUCK_POTION).setWeight(10))
			.add(item(AMARENE_POTION).setQuality(1))
		));

		chest.apply(STRONGHOLD_PORTAL_ROOM_BREWING, lootTable()
			.withPool(pool().add(item(EMERALD).apply(count(0, 5))))
			.withPool(pool().setRolls(num(5, 7))
				.add(item(MAGMA_CREAM).setWeight(6))
				.add(item(BLAZE_POWDER).setWeight(2))
				.add(item(NETHER_WART).setWeight(9).apply(count(1, 2)))
				.add(item(GLASS_BOTTLE).setWeight(6))
				.add(item(POTION).apply(potion(Potions.WATER)))
			).withPool(pool().setRolls(num(0, 1)).add(lootTable(strongholdRandomPotion)))
		);

		chest.apply(STRONGHOLD_PORTAL_ROOM_FRAME, lootTable().withPool(pool().setRolls(num(3))
			.add(item(ENDER_PEARL).setWeight(8))
			.add(item(ENDER_EYE).setWeight(4).setQuality(1))
			.add(item(BLAZE_POWDER).setWeight(3))
			.add(empty().setWeight(8))
		));

		chest.apply(STRONGHOLD_PORTAL_ROOM_LIBRARY, lootTable()
			.withPool(pool().add(item(EMERALD).apply(count(0, 5))))
			.withPool(pool().setRolls(num(4))
				.add(item(BOOK).setWeight(18).apply(count(1, 2)))
				.add(item(PAPER).setWeight(16).apply(count(2, 3)))
				.add(item(MAP).setWeight(6))
				.add(item(COMPASS).setWeight(2))
				.add(item(BOOK).setWeight(1).setQuality(1).apply(enchant(enchantments, 18, 28)))
			).withPool(pool().setRolls(num(-2, 1)).add(item(BOOK).apply(enchant(enchantments, 30, 30))))
			.withPool(pool()
				.add(empty().setWeight(3))
				.add(lootTable(lootTable().withPool(pool()
					.add(item(BOOK_OF_LIGHT))
					.add(item(BOOK_OF_UPDRAFT))
					.add(item(BOOK_OF_OBSTRUCT))
				)))
			)
		);

		chest.apply(STRONGHOLD_PORTAL_ROOM_TREASURE, lootTable().withPool(pool().setRolls(num(5))
			.add(item(DIAMOND).setWeight(3).setQuality(1).apply(count(1, 2)))
			.add(item(IRON_INGOT).setWeight(6).apply(count(2, 3)))
			.add(item(GOLD_INGOT).setWeight(7).apply(count(1, 3)))
			.add(item(EMERALD).setWeight(9).apply(count(3, 5)))
		));

		chest.apply(STRONGHOLD_PRISON_ALLAY, lootTable().withPool(pool().setRolls(num(0, 3))
			.add(item(BREAD).apply(count(0, 2)))
			.add(item(APPLE).setWeight(2).apply(count(1, 2)))
			.add(item(FEATHER).apply(count(0, 1)))
			.add(item(AMETHYST_SHARD).setQuality(1).apply(count(1, 2)))
			.add(item(SUGAR).apply(count(1, 2)))
		));

		chest.apply(STRONGHOLD_PRISON_REGULAR, lootTable().withPool(pool().setRolls(num(0, 3))
			.add(item(STRING).apply(count(1, 3)))
			.add(item(LEATHER_CHESTPLATE).apply(damage(0.2f, 0.6f)))
			.add(item(BREAD).apply(count(1, 2)))
			.add(item(PAPER).apply(count(1, 2)))
			.add(item(FEATHER))
			.add(item(STICK).apply(count(1, 2)))
			.add(item(FLINT))
		));

		chest.apply(STRONGHOLD_COFFIN, lootTable()
			.withPool(pool().add(item(GUNPOWDER).apply(count(binomial(5, 0.25f)))))
			.withPool(pool().add(item(BONE).apply(count(binomial(5, 0.5f)))))
			.withPool(pool().add(item(ROTTEN_FLESH).apply(count(binomial(5, 0.5f)))))
		);

		var strongholdArmorTrimModifier = modifiers.getOrThrow(StellarityItemModifiers.STRONGHOLD_ARMOR_TRIM);

		chest.apply(STRONGHOLD_CORRIDOR, lootTable()
			.withPool(pool().setRolls(num(5, 7))
				.add(item(CROSSBOW).setWeight(2).apply(enchant(enchantments, 15, 29)))
				.add(item(EMERALD).setWeight(10).apply(count(2, 3)))
				.add(item(IRON_INGOT).setWeight(8).apply(count(1, 3)))
				.add(item(GOLD_INGOT).setWeight(4).apply(count(1, 2)))
				.add(item(REDSTONE).setWeight(5).apply(count(3, 5)))
				.add(item(BREAD).setWeight(11).apply(count(1, 2)))
				.add(item(APPLE).setWeight(10).apply(count(1, 2)))
				.add(item(IRON_PICKAXE).setWeight(2))
				.add(item(BOOK).apply(enchant(enchantments, 18, 28)))
				.add(item(GOLDEN_APPLE).setQuality(1))
				.add(item(DIAMOND_PICKAXE).apply(damage(0.2f, 0.45f)))
				.add(item(IRON_SWORD).apply(enchant(enchantments, 15, 29)))
				.add(item(IRON_CHESTPLATE).apply(strongholdArmorTrimModifier))
				.add(item(IRON_BOOTS).apply(strongholdArmorTrimModifier))
				.add(item(IRON_LEGGINGS).apply(strongholdArmorTrimModifier))
				.add(item(IRON_HELMET).apply(strongholdArmorTrimModifier))
			).withPool(pool().setRolls(num(-3, 1)).add(item(BOOK).apply(enchant(
				enchantments, Enchantments.PROTECTION, Enchantments.BLAST_PROTECTION, Enchantments.FIRE_PROTECTION, Enchantments.PROJECTILE_PROTECTION
			))))
		);

		chest.apply(STRONGHOLD_FARM, lootTable().withPool(pool().setRolls(num(4, 5))
			.add(item(BAMBOO).setWeight(6).apply(count(1, 4)))
			.add(item(PUMPKIN).setWeight(6))
			.add(item(MELON).setWeight(6))
			.add(item(POTATO).setWeight(13).apply(count(1, 2)))
			.add(item(WHEAT).setWeight(13).apply(count(1, 2)))
			.add(item(CARROT).setWeight(13).apply(count(1, 2)))
			.add(item(WHEAT_SEEDS).setWeight(5))
			.add(item(BEETROOT_SEEDS).setWeight(5))
			.add(item(BEETROOT).setWeight(7).apply(count(1, 2)))
			.add(item(SUGAR_CANE).setWeight(10).apply(count(1, 2)))
		));

		chest.apply(STRONGHOLD_JUNK, lootTable()
			.withPool(pool().setRolls(num(1, 3))
				.add(item(STICK).setWeight(2))
				.add(item(BONE).setWeight(2))
				.add(item(EGG))
				.add(item(BOOK))
				.add(item(FLINT).setWeight(2))
				.add(item(FEATHER).setWeight(2))
				.add(item(WHEAT))
				.add(item(STRING).setWeight(2))
				.add(item(CHARCOAL))
				.add(item(IRON_NUGGET))
				.add(item(BOWL))
				.add(item(RABBIT_HIDE).setWeight(2))
				.add(item(LEATHER).setWeight(2))
				.add(item(PAPER).setWeight(2))
				.add(item(GLASS_BOTTLE))
				.add(item(BROWN_MUSHROOM))
				.add(item(QUARTZ).setQuality(1))
				.add(item(ARROW).setQuality(1))
				.add(item(CLAY_BALL))
				.add(item(BRICK))
				.add(item(COAL))
				.add(item(TRIPWIRE_HOOK))
				.apply(count(0, 2))
			)
			.withPool(pool().setRolls(num(-3, 1))
				.add(item(LEATHER_HELMET).apply(damage(0.05f, 0.25f)))
				.add(item(LEATHER_CHESTPLATE).apply(damage(0.05f, 0.25f)))
				.add(item(LEATHER_BOOTS).apply(damage(0.05f, 0.25f)))
				.add(item(LEATHER_LEGGINGS).apply(damage(0.05f, 0.25f)))
				.add(item(IRON_AXE).setWeight(2).apply(damage(0.05f, 0.25f)))
				.add(item(FISHING_ROD).setWeight(2).apply(damage(0.05f, 0.25f)))
			).withPool(pool().setRolls(num(2, 3))
				.add(item(SMOOTH_STONE_SLAB))
				.add(item(STONE_SLAB))
				.add(item(COBBLESTONE_SLAB))
				.add(item(WOOL.white()))
				.add(item(WOOL.cyan()))
				.add(item(WOOL.black()))
				.add(item(OAK_LOG))
				.add(item(SPRUCE_LOG))
				.add(item(DARK_OAK_LOG))
				.add(item(STRIPPED_OAK_LOG))
				.add(item(STRIPPED_SPRUCE_LOG))
				.add(item(STRIPPED_DARK_OAK_LOG))
				.add(item(COBBLESTONE))
				.add(item(DIRT))
				.add(item(COARSE_DIRT))
				.add(item(WHEAT_SEEDS))
				.add(item(OAK_PLANKS))
				.add(item(SPRUCE_PLANKS))
				.add(item(DARK_OAK_PLANKS))
				.apply(count(0, 1))
			)
		);

		chest.apply(STRONGHOLD_LIBRARY, lootTable()
			.withPool(pool().add(item(EMERALD).apply(count(0, 5))))
			.withPool(pool().setRolls(num(5, 7))
				.add(item(BOOK).setWeight(14).apply(count(1, 2)))
				.add(item(PAPER).setWeight(12).apply(count(1, 3)))
				.add(item(CANDLE).setWeight(5).apply(count(0, 2)))
				.add(item(BOOK).setQuality(1).apply(enchant(enchantments, 15, 28)))
				.add(item(FEATHER).setWeight(7).apply(count(0, 2)))
				.add(item(INK_SAC).setWeight(5).apply(count(0, 2)))
			).withPool(pool().setRolls(num(0, 2))
				.add(item(COMPASS).setWeight(4))
				.add(item(MAP).setWeight(4))
				.add(item(CLOCK).setWeight(2))
			).withPool(pool().add(item(EYE_ARMOR_TRIM_SMITHING_TEMPLATE)).when(randomChance(0.25f)))
			.withPool(pool()
				.add(empty().setWeight(24))
				.add(item(BOOK_OF_LIGHT))
				.add(item(BOOK_OF_UPDRAFT))
				.add(item(BOOK_OF_OBSTRUCT))
			)
		);

		chest.apply(STRONGHOLD_RASCAL_CROSSING, lootTable()
			.withPool(pool().add(item(IRON_PICKAXE).apply(damage(0.5f, 0.8f))).when(chance(0.3333f)))
			.withPool(pool().setRolls(num(2))
				.add(item(FLINT).setWeight(6).setQuality(-1).apply(count(1, 3)))
				.add(item(RAW_IRON).setWeight(9).apply(count(1, 4)))
				.add(item(RAW_COPPER).setWeight(9).apply(count(1, 4)))
				.add(item(RAW_GOLD).setWeight(5).apply(count(1, 3)))
				.add(item(REDSTONE).setWeight(4).apply(count(4, 7)))
				.add(item(LAPIS_LAZULI).setWeight(4).setQuality(1).apply(count(4, 7)))
				.add(item(COAL).setWeight(10).apply(count(3, 8)))
			).withPool(pool()
				.add(item(RAIL).setWeight(20).apply(count(4, 8)))
				.add(item(MINECART).setWeight(10))
				.add(item(TORCH).setWeight(15).apply(count(1, 7)))
			).withPool(pool().setRolls(num(2))
				.add(item(BREAD).setWeight(15).apply(count(1, 2)))
				.add(item(GLOW_BERRIES).setWeight(15).apply(count(2, 3)))
				.add(item(MELON_SEEDS).setWeight(10).apply(count(2, 3)))
				.add(item(PUMPKIN_SEEDS).setWeight(10).apply(count(2, 3)))
				.add(item(BEETROOT_SEEDS).setWeight(10).apply(count(2, 3)))
			)
		);

		chest.apply(STRONGHOLD_RITUAL_CROSSING, lootTable()
			.withPool(pool().setRolls(num(2, 3))
				.add(item(DYED_CANDLE.red()).apply(countAdd(1, 3)))
				.add(item(DYED_CANDLE.black()).apply(countAdd(1, 3)))
				.add(item(CANDLE).apply(countAdd(1, 3)))
			).withPool(pool()
				.add(item(BOOK).setWeight(4).apply(count(1, 2)))
				.add(item(BOOK).apply(enchant(enchantments, Enchantments.BINDING_CURSE, Enchantments.VANISHING_CURSE)))
			).withPool(pool().setRolls(num(0, 1)).add(item(FLINT_AND_STEEL).apply(damage(0.17f, 0.5f))))
		);

		chest.apply(STRONGHOLD_SCULK_CROSSING, lootTable()
			.withPool(pool().setRolls(num(3, 5))
				.add(item(SCULK).setWeight(6).apply(countAdd(1, 3)))
				.add(item(BONE).setWeight(4).apply(countAdd(0, 1)))
				.add(item(GUNPOWDER).setWeight(2).apply(countAdd(0, 1)))
			).withPool(pool().setRolls(num(-2, 1)).add(item(BOOK).apply(enchant(enchantments, Enchantments.UNBREAKING, Enchantments.MENDING))))
		);

		chest.apply(STRONGHOLD_SECRET_COFFIN, lootTable()
			.withPool(pool().add(item(GUNPOWDER).apply(count(binomial(5, 0.25f)))))
			.withPool(pool().add(item(BONE).apply(count(binomial(5, 0.5f)))))
			.withPool(pool().add(item(ROTTEN_FLESH).apply(count(binomial(5, 0.5f)))))
			.withPool(pool().add(item(EMERALD).apply(count(2, 5))))
			.withPool(pool().setRolls(num(-1, 1)).add(item(DIAMOND).apply(count(0, 2))))
		);

		chest.apply(STRONGHOLD_SPIDER_CROSSING, lootTable().withPool(pool().setRolls(num(10, 13))
			.add(item(COBWEB).setWeight(12).apply(countAdd(3, 6)))
			.add(item(STRING).setWeight(15).apply(countAdd(6, 10)))
		));

		chest.apply(STRONGHOLD_STORAGE, lootTable().withPool(pool().setRolls(num(2, 4))
			.add(item(GOLD_NUGGET).apply(count(1, 3)))
			.add(item(DANDELION).setWeight(2))
			.add(item(POPPY))
			.add(item(POTATO).setWeight(10).apply(count(1, 2)))
			.add(item(BREAD).setWeight(10))
			.add(item(APPLE).setWeight(10).apply(count(1, 2)))
			.add(item(BOOK))
			.add(item(FEATHER))
			.add(item(EMERALD).setWeight(2).apply(count(1, 2)))
			.add(item(DARK_OAK_SAPLING).setWeight(5).apply(count(1, 2)))
		));

		chest.apply(STRONGHOLD_WORKSHOP_LOOT, lootTable()
			.withPool(pool().setRolls(num(3, 8))
				.add(item(DIAMOND).setWeight(3).apply(count(1, 2)))
				.add(item(IRON_INGOT).setWeight(10).apply(count(1, 3)))
				.add(item(GOLD_INGOT).setWeight(5).apply(count(1, 2)))
				.add(item(REDSTONE).setWeight(15).apply(count(1, 3)))
				.add(item(GOLDEN_APPLE).apply(count(1, 3)))
				.add(item(IRON_PICKAXE).setWeight(5))
				.add(item(IRON_SWORD).setWeight(5))
				.add(item(IRON_CHESTPLATE).setWeight(5).apply(strongholdArmorTrimModifier))
				.add(item(IRON_BOOTS).setWeight(5).apply(strongholdArmorTrimModifier))
				.add(item(IRON_LEGGINGS).setWeight(5).apply(strongholdArmorTrimModifier))
				.add(item(IRON_HELMET).setWeight(5).apply(strongholdArmorTrimModifier))
				.add(item(OBSIDIAN).setWeight(5).apply(count(3, 7)))
				.add(item(DARK_OAK_SAPLING).setWeight(5).apply(count(3, 7)))
				.add(item(IRON_HORSE_ARMOR))
				.add(item(GOLDEN_HORSE_ARMOR))
			).withPool(pool()
				.add(item(SHARANGA))
				.add(item(COPPER_ELEKTRA_SHIELD))
				.when(randomChance(0.1f))
				.apply(damage(0.15f, 0.7f))
			)
		);

		chest.apply(STRONGHOLD_WORKSHOP_MATERIALS, lootTable()
			.withPool(pool().add(item(COAL).apply(count(1, 3))))
			.withPool(pool().setRolls(num(2, 4))
				.add(item(RAW_IRON).setWeight(2))
				.add(item(RAW_GOLD))
			)
		);

		generic.apply(CHAPEL_OF_LIGHT_EQUIPMENT, lootTable()
			.withPool(pool().setRolls(num(3, 5))
				.add(item(TORCHFLOWER_SEEDS))
				.add(item(PINK_PETALS).apply(count(1, 2)))
				.add(item(PITCHER_POD))
			).withPool(pool().setRolls(num(0, 1))
				.add(item(DIAMOND_HOE).apply(damage(0.3f, 0.79f)))
				.add(item(STARLESS_SCYTHE).setQuality(1).apply(damage(0.3f, 0.79f)))
				.add(item(GOLDEN_AXE).apply(damage(0.3f, 0.79f)))
			).withPool(pool().add(item(SHEARS).apply(damage(0.33f, 0.7f))))
			.withPool(pool().setRolls(num(-2, 1)).add(item(BOOK).apply(enchant(enchantments, Enchantments.FEATHER_FALLING, Enchantments.EFFICIENCY))))
		);

		generic.apply(CHAPEL_OF_LIGHT_GARDEN, lootTable().withPool(pool().setRolls(num(6, 10))
			.add(item(CHERRY_SAPLING).apply(count(1, 2)))
			.add(item(PINK_TULIP).apply(count(2, 3)))
			.add(item(WHITE_TULIP).apply(count(2, 3)))
			.add(item(ALLIUM).apply(count(2, 3)))
			.add(item(POPPY).apply(count(2, 3)))
			.add(item(DANDELION).apply(count(2, 3)))
			.add(item(BLUE_ORCHID).apply(count(2, 3)))
			.add(item(PINK_PETALS).apply(count(2, 3)))
			.add(item(TORCHFLOWER).apply(count(1, 2)))
			.add(item(PITCHER_PLANT).apply(count(1, 2)))
		));

		generic.apply(CHAPEL_OF_LIGHT_POT, lootTable().withPool(pool()
			.add(item(PINK_PETALS).setWeight(3))
			.add(item(HANGING_ROOTS).setWeight(6))
			.add(item(GLOW_BERRIES))
		));

		generic.apply(FISHING_HUT_BARREL, lootTable()
			.withPool(pool().setRolls(toI(binomialf(8, 0.5f)))
				.add(item(ENDER_KOI).setWeight(13))
				.add(item(GOOSH).setWeight(6))
				.add(item(AMETHYST_BUDFISH).setWeight(4).when(biome(biomes, StellarityBiomes.AMETHYST_FOREST)))
				.add(item(CRIMSON_TIGERFISH).setWeight(3).when(biome(biomes, StellarityBiomes.FLESH_TUNDRA)))
				.add(item(FLESHY_PIRANHA).setWeight(3).when(biome(biomes, StellarityBiomes.FLESH_TUNDRA)))
				.add(item(CRYSTAL_HEARTFISH).setQuality(1))
				.add(item(PRISMITE).setWeight(8).when(biome(biomes, StellarityBiomes.THE_HALLOW)))
				.add(item(FLAREFIN_KOI).setWeight(8).when(biome(biomes, StellarityBiomes.FIERY_HILLS)))
				.add(item(OVERGROWN_COD).setWeight(6).when(biome(biomes, Biomes.THE_END, Biomes.END_HIGHLANDS, Biomes.END_MIDLANDS, Biomes.END_BARRENS)))
				.add(item(FROST_MINNOW).setWeight(6).when(biome(biomes, StellarityBiomes.FROZEN_SPIKES)))
				.add(item(BUBBLEFISH).setWeight(5).when(biome(biomes, StellarityBiomes.PRISMARINE_FOREST)))
				.add(item(POTASSIFISH).setWeight(5).when(biome(biomes, StellarityBiomes.ENDLESS_DUNES)))
			).withPool(pool().setRolls(num(-1, 1)).add(item(WATER_BUCKET)))
			.withPool(pool().setRolls(toI(binomialf(8, 0.7f))).add(item(SEAGRASS)))
		);

		generic.apply(FISHING_HUT_TREASURE, lootTable()
			.withPool(pool().setRolls(num(5, 7))
				.add(item(STRING).apply(count(1, 3)))
				.add(item(PAPER).apply(count(1, 2)))
				.add(item(STICK).apply(count(2, 3)))
			).withPool(pool().setRolls(num(1, 2))
				.add(item(IRON_INGOT).apply(count(1, 3)))
				.add(item(GOLD_INGOT).apply(count(1, 2)))
			).withPool(pool().add(item(FISHING_ROD).apply(damage(0.3f, 0.79f)).apply(enchant(enchantments, 19, 35).when(randomChance(0.5f)))))
			.withPool(pool().setRolls(num(-1, 1)).add(item(BOOK).apply(enchant(enchantments, Enchantments.LURE, Enchantments.LUCK_OF_THE_SEA))))
		);

		entity.apply(VOIDED_ZOMBIE, lootTable()
			.withPool(pool().setRolls(num(0, 2))
				.add(item(ROTTEN_FLESH).apply(count(0, 1)).apply(enchantCount(enchantments, numf(0, 1))))
				.add(item(LEATHER).apply(count(-1, 2)))
			).withPool(pool().add(item(COPPER_INGOT).when(playerKill()).when(chanceEnchanted(enchantments, 0.07f, 0.02f))))
			.withPool(pool().add(item(SAND).apply(count(1, 4)).apply(enchantCount(enchantments, numf(0, 1))).when(biome(biomes.getOrThrow(StellarityBiomes.ENDLESS_DUNES)))))
		);
		entity.apply(VOIDED_SILVERFISH, lootTable().withPool(
			pool().setRolls(num(0, 1)).add(item(ENDER_PEARL).apply(count(0, 1)).apply(enchantCount(enchantments, numf(0, 1))))
		));
		entity.apply(VOIDED_SKELETON, lootTable()
			.withPool(pool().add(alternatives(
				item(SPECTRAL_ARROW).apply(count(0, 2)).apply(enchantCount(enchantments, numf(0, 1))).when(
					entityProperty(LootContext.EntityTarget.THIS, new EntityPredicate.Builder().effects(new MobEffectsPredicate.Builder().and(MobEffects.GLOWING)))
				), item(ARROW).apply(count(0, 2)).apply(enchantCount(enchantments, numf(0, 1)))
			)))
			.withPool(pool().add(item(BONE).apply(count(0, 2)).apply(enchantCount(enchantments, numf(0, 1)))))
		);
		entity.apply(VOIDED_SLIME, lootTable().withPool(pool().add(item(SLIME_BALL).apply(count(0, 4)).apply(enchantCount(enchantments, numf(0, 1))))));
		entity.apply(FLESH_PIGLIN, lootTable()
			.withPool(pool().add(item(ROTTEN_FLESH).apply(count(0, 1)).apply(enchantCount(enchantments, numf(0, 1)))))
			.withPool(pool()
				.add(item(NETHER_WART_BLOCK).apply(count(0, 1)))
				.add(item(NETHER_WART).setWeight(2).apply(count(0, 1))).apply(enchantCount(enchantments, numf(0, 1)))
			).withPool(pool().setRolls(num(0, 2))
				.add(item(CRIMSON_FUNGUS).apply(count(0, 1)).apply(enchantCount(enchantments, numf(0, 1))))
				.add(item(CRIMSON_ROOTS).apply(count(0, 1)).apply(enchantCount(enchantments, numf(0, 1))))
			)
		);
		entity.apply(PIXIE, lootTable().withPool(pool().add(item(STARLIGHT_SOOT).apply(count(0, 2)).apply(enchantCount(enchantments, numf(0, 1))))));


	}
}
