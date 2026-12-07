package dev.coder2195.stellarity.datagen.loot_table;

import dev.coder2195.stellarity.registry.StellarityBiomes;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

import static dev.coder2195.stellarity.registry.StellarityItems.*;
import static dev.coder2195.stellarity.registry.StellarityLootTables.*;
import static dev.coder2195.stellarity.util.LootUtil.*;
import static dev.coder2195.stellarity.util.ValueUtil.*;
import static net.minecraft.world.item.Items.*;

public class GenericLootTableProvider extends SimpleFabricLootTableSubProvider {
	private final CompletableFuture<HolderLookup.Provider> registryLookup;

	public GenericLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
		super(output, registryLookup, LootContextParamSets.ALL_PARAMS);
		this.registryLookup = registryLookup;
	}

	@Override
	public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
		var lookup = registryLookup.join();
		var enchantments = lookup.lookupOrThrow(Registries.ENCHANTMENT);
		var biomes = lookup.lookupOrThrow(Registries.BIOME);

		consumer.accept(CHAPEL_OF_LIGHT_EQUIPMENT, lootTable()
			.withPool(pool().setRolls(num(3, 5))
				.add(item(TORCHFLOWER_SEEDS))
				.add(item(PINK_PETALS).apply(count(1, 2)))
				.add(item(PITCHER_POD))
			).withPool(pool().setRolls(num(0, 1))
				.add(item(DIAMOND_HOE).apply(damage(0.3f, 0.79f)))
				// TODO: starless scythe
				.add(item(GOLDEN_AXE).apply(damage(0.3f, 0.79f)))
			).withPool(pool().add(item(SHEARS).apply(damage(0.33f, 0.7f))))
			.withPool(pool().setRolls(num(-2, 1)).add(item(BOOK).apply(enchant(enchantments, Enchantments.FEATHER_FALLING, Enchantments.EFFICIENCY))))
		);

		consumer.accept(CHAPEL_OF_LIGHT_GARDEN, lootTable().withPool(pool().setRolls(num(6, 10))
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

		consumer.accept(CHAPEL_OF_LIGHT_POT, lootTable().withPool(pool()
			.add(item(PINK_PETALS).setWeight(3))
			.add(item(HANGING_ROOTS).setWeight(6))
			.add(item(GLOW_BERRIES))
		));

		consumer.accept(FISHING_HUT_BARREL, lootTable()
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

		consumer.accept(FISHING_HUT_TREASURE, lootTable()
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

	}
}
