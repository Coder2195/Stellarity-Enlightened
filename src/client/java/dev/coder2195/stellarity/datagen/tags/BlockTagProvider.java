package dev.coder2195.stellarity.datagen.tags;

import dev.coder2195.stellarity.tags.StellarityBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.BlockItemTagAppender;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

import static dev.coder2195.stellarity.registry.StellarityBlockIds.*;
import static dev.coder2195.stellarity.registry.StellarityBlockItemIds.*;
import static dev.coder2195.stellarity.tags.StellarityBlockTags.*;
import static net.minecraft.references.BlockItemIds.*;
import static net.minecraft.references.BlockItemIds.DIRT;
import static net.minecraft.tags.BlockTags.*;


public class BlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
	public BlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@SafeVarargs
	public final BlockItemTagAppender<Block> addTags(TagKey<Block> tagKey, TagKey<Block>... tags) {
		var appender = builder(tagKey);
		for (var tag : tags) {
			appender.forceAddTag(tag);
		}
		return appender;
	}

	public final BlockItemTagAppender<Block> addTags(BlockItemTagId tagKey, BlockItemTagId... tags) {
		var appender = builder(tagKey.block());
		for (var tag : tags) {
			appender.forceAddTag(tag.block());
		}
		return appender;
	}


	@SuppressWarnings("DuplicatedCode")
	@Override
	protected void addTags(HolderLookup.Provider provider) {
		new BlockItemTagProvider<>(this::addTags, true).run();

		addTags(StellarityBlockTags.DIRT).add(ENDER_DIRT, ENDER_GRASS_BLOCK, ROOTED_ENDER_DIRT, COARSE_ENDER_DIRT);
		addTags(MINEABLE_WITH_SHOVEL, StellarityBlockTags.DIRT).add(ENDER_DIRT_PATH);
		addTags(MINEABLE_WITH_PICKAXE).add(ALTAR_OF_THE_ACCURSED, ENDERITE_BLOCK, ENDERITE_ORE, ALTAR_OF_THE_SACRED);
		addTags(NEEDS_IRON_TOOL).add(ENDERITE_BLOCK, ENDERITE_ORE);
		addTags(NEEDS_DIAMOND_TOOL).add(ALTAR_OF_THE_ACCURSED, ALTAR_OF_THE_SACRED);
		addTags(DUNE_SPEED_BLOCKS, BlockTags.SAND, CONCRETE_POWDERS).add(GRAVEL, SUSPICIOUS_GRAVEL);
		addTags(SOUL_FIRE_BASE_BLOCKS).add(BEDROCK, CRYING_OBSIDIAN).setReplace(false);
		addTags(WORLDGEN_STALACTITE_REPLACEABLE, BlockTags.TERRACOTTA, BASE_STONE_NETHER, BASE_STONE_OVERWORLD, StellarityBlockTags.DIRT).add(END_STONE, DIRT, TUFF, BASALT, MOSS_BLOCK, SMOOTH_BASALT, DEEPSLATE, COBBLED_DEEPSLATE, GRASS_BLOCK, SCULK, PACKED_MUD, SMOOTH_SANDSTONE, SNOW_BLOCK, BlockItemIds.ICE, CONCRETE_POWDER.white(), CALCITE, MOSS_BLOCK, WARPED_WART_BLOCK);
		addTags(ANIMALS_SPAWNABLE_ON).add(ENDER_GRASS_BLOCK, MOSS_BLOCK);
		addTags(WOLVES_SPAWNABLE_ON).add(ENDER_GRASS_BLOCK, COARSE_ENDER_DIRT);
		addTags(FROGS_SPAWNABLE_ON).add(ENDER_GRASS_BLOCK, MOSS_BLOCK);
		addTags(WORLDGEN_END_STONE).add(END_STONE);
		addTags(WORLDGEN_OBSIDIAN_SPIKE_REPLACEABLE, BlockTags.AIR, LEAVES, REPLACEABLE).add(CHORUS_PLANT, CHORUS_FLOWER);
		addTags(WORLDGEN_AMETHYST_FOREST_BOTTOM).add(END_STONE, CALCITE, TUFF, GRASS_BLOCK, DIRT, ENDER_DIRT, ENDER_GRASS_BLOCK, DIORITE);
		addTags(WORLDGEN_AMETHYST_GEODE_INVALID, BlockTags.AIR).add(OBSIDIAN);
		addTags(WORLDGEN_GRASS_BLOCK).add(GRASS_BLOCK, ENDER_GRASS_BLOCK);
		addTags(WORLDGEN_DIRT).add(DIRT, ENDER_DIRT);
		addTags(SUPPORTS_VEGETATION).add(ENDER_DIRT, ENDER_GRASS_BLOCK);
		addTags(WORLDGEN_CARVER_REPLACEABLE, WORLDGEN_STALACTITE_REPLACEABLE);
		addTags(WORLDGEN_FIERY_HILLS_COMMON).add(NETHER_WART_BLOCK, BlockItemIds.SAND, CALCITE, CONCRETE_POWDER.white(), DIORITE);
		addTags(WORLDGEN_FIERY_HILLS_BASALT, WORLDGEN_FIERY_HILLS_COMMON).add(BASALT, SMOOTH_BASALT);
		addTags(WORLDGEN_FIERY_HILLS_BLACKSTONE, WORLDGEN_FIERY_HILLS_COMMON).add(BLACKSTONE);
		addTags(WORLDGEN_FIERY_HILLS_END_STONE, WORLDGEN_FIERY_HILLS_COMMON).add(END_STONE);
		addTags(WORLDGEN_ENDLESS_DUNES_DUNE_REPLACEABLE, WORLDGEN_FIERY_HILLS_BASALT, WORLDGEN_FIERY_HILLS_BLACKSTONE, WORLDGEN_FIERY_HILLS_END_STONE).add(BlockItemIds.SAND, END_STONE, COARSE_ENDER_DIRT, SMOOTH_SANDSTONE);
		addTags(WORLDGEN_ENDLESS_DUNES_OASIS_REPLACEABLE).add(ROOTED_ENDER_DIRT, COARSE_ENDER_DIRT, ENDER_DIRT, BlockItemIds.SAND, END_STONE, ENDER_GRASS_BLOCK, MOSS_BLOCK, BlockItemIds.TERRACOTTA, CONCRETE_POWDER.white(), DIORITE, CALCITE);
		addTags(SUPPORTS_SUGAR_CANE, StellarityBlockTags.DIRT);
		addTags(WORLDGEN_FLESH_TUNDRA_SURFACE).add(CRIMSON_NYLIUM, ENDER_GRASS_BLOCK, NETHER_WART_BLOCK, END_STONE);
		addTags(WORLDGEN_FROZEN_SPIKES_SURFACE, BlockTags.ICE).add(SNOW_BLOCK, POWDER_SNOW, CALCITE, END_STONE, NETHERRACK);
		addTags(DRIPSTONE_REPLACEABLE, WORLDGEN_STALACTITE_REPLACEABLE);
		addTags(WORLDGEN_FROZEN_MARSH_POND_REPLACEABLE, SUBSTRATE_OVERWORLD).add(SNOW_BLOCK, BlockItemIds.ICE, END_STONE, CONCRETE_POWDER.white());
		addTags(WORLDGEN_SNOW_BLOCK).add(SNOW_BLOCK);
		addTags(WORLDGEN_PRISMATIC_DUNES_SURFACE).add(DIORITE, CONCRETE_POWDER.white(), CALCITE, END_STONE, AMETHYST_BLOCK);
		addTags(WORLDGEN_THE_NEST_SURFACE, BlockTags.TERRACOTTA, StellarityBlockTags.DIRT).add(END_STONE, BASALT, DEEPSLATE, TUFF, ANDESITE, COBBLESTONE, NETHERRACK);
		addTags(CONVERTIBLE_TO_MUD).add(ENDER_DIRT, COARSE_ENDER_DIRT, ROOTED_ENDER_DIRT);
		addTags(WORLDGEN_WARPED_MARSH_POND_REPLACEABLE, LUSH_GROUND_REPLACEABLE).add(END_STONE);
		addTags(FLORAL_ARMOR_HIDEABLES, FLOWERS, SMALL_FLOWERS).add(TALL_DRY_GRASS, TALL_GRASS, SHORT_DRY_GRASS, SHORT_DRY_GRASS, KELP, SEAGRASS, SEA_PICKLE, VINE, DUSKBERRY_BUSH, BUSH, WEEPING_VINES, TWISTING_VINES, BROWN_MUSHROOM, RED_MUSHROOM, CRIMSON_ROOTS, HANGING_ROOTS, WARPED_ROOTS, NETHER_SPROUTS);
		addTags(INCORRECT_FOR_SHULKER_TOOL);
		addTags(CAULDRONS).add(DRAGON_BREATH_CAULDRON);
		addTags(ENDERMAN_HOLDABLE, StellarityBlockTags.DIRT);

		// CRITICAL: must be used for stuff to work correctly esp with heightmap
		addTags(BLOCKS_MOTION_NO_LEAVES, StellarityBlockTags.DIRT).add(ASHEN_FROGLIGHT, ENDER_DIRT_PATH, ALTAR_OF_THE_ACCURSED, ENDERITE_BLOCK);

		addTags(STANDING_SIGNS).add(ASHEN_SIGN, AMETHYII_SIGN, HALLOWED_SIGN, SHRUBBED_SIGN, PRISMATIC_SIGN, INFERNO_SIGN);
		addTags(WALL_SIGNS).add(ASHEN_WALL_SIGN, AMETHYII_WALL_SIGN, HALLOWED_WALL_SIGN, SHRUBBED_WALL_SIGN, PRISMATIC_WALL_SIGN, INFERNO_WALL_SIGN);
		addTags(CEILING_HANGING_SIGNS).add(ASHEN_HANGING_SIGN, AMETHYII_HANGING_SIGN, HALLOWED_HANGING_SIGN, SHRUBBED_HANGING_SIGN, PRISMATIC_HANGING_SIGN, INFERNO_HANGING_SIGN);
		addTags(WALL_HANGING_SIGNS).add(ASHEN_WALL_HANGING_SIGN, AMETHYII_WALL_HANGING_SIGN, HALLOWED_WALL_HANGING_SIGN, SHRUBBED_WALL_HANGING_SIGN, PRISMATIC_WALL_HANGING_SIGN, INFERNO_WALL_HANGING_SIGN);
		addTags(CLIMBABLE, CHAINS);

	}
}
