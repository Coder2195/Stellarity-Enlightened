package dev.coder2195.stellarity.registry;

import com.google.common.collect.Streams;
import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.consume_effect.*;
import dev.coder2195.stellarity.item.*;
import dev.coder2195.stellarity.tags.StellarityItemTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Unit;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.*;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.TeleportRandomlyConsumeEffect;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

public interface StellarityItems {
	/**
	 * Generated from Datapack python script thingy
	 * BOOK_OF_CONVEYANCE uncommon
	 * BOOK_OF_JINX uncommon
	 * BOOK_OF_LIGHT uncommon
	 * BOOK_OF_OBSTRUCT uncommon
	 * BOOK_OF_RETURN uncommon
	 * BOOK_OF_UPDRAFT uncommon
	 * CALL_OF_THE_VOID epic
	 * CHAMPION_BOOTS uncommon
	 * CHAMPION_CHESTPLATE uncommon
	 * CHAMPION_HELMET uncommon
	 * CHAMPION_LEGGINGS uncommon
	 * COPPER_ELEKTRA_SHIELD uncommon
	 * CREST_OF_THE_END rare
	 * DRAGONBLADE epic
	 * DRAGON_EYE rare
	 * DRAGON_WINGS rare
	 * DUSKBERRY epic
	 * EMPRESS_WINGS epic
	 * ENDERITE_SMITHING_TEMPLATE rare
	 * ENDERMAN_HAND uncommon
	 * FISHER_OF_VOIDS uncommon
	 * FLORAL_BOOTS uncommon
	 * FLORAL_CHESTPLATE uncommon
	 * FLORAL_HELMET uncommon
	 * FLORAL_LEGGINGS uncommon
	 * FLUFFY_HAMMER rare
	 * GOLDEN_CHORUS_FRUIT rare
	 * HALLOWED_BOOTS uncommon
	 * HALLOWED_CHESTPLATE uncommon
	 * HALLOWED_HELMET uncommon
	 * HALLOWED_LEGGINGS uncommon
	 * LIFE_CRYSTAL rare
	 * PHANTOM_WINGS uncommon
	 * PHO rare
	 * PRISMATIC_PUNCH epic
	 * PRISMATIC_SHIELD epic
	 * PRISMATIC_SUSHI uncommon
	 * PRISMEMBER epic
	 * PRISMITE uncommon
	 * REINFORCED_HORSE_ARMOR uncommon
	 * SHARANGA uncommon
	 * SHULKER_BOOTS uncommon
	 * SHULKER_CHESTPLATE uncommon
	 * SHULKER_HELMET uncommon
	 * SHULKER_LEGGINGS uncommon
	 * SLAYER_CROSSBOW rare
	 * SOARING_INSIGNIA epic
	 * SPECTRAL_FURY uncommon
	 * STARSTRUCK_SHIELD epic
	 * TAMARIS rare
	 * THE_BEGINNING uncommon
	 * THE_END uncommon
	 */
	Item ENDER_DIRT = registerBlock(StellarityBlockItemIds.ENDER_DIRT, StellarityBlocks.ENDER_DIRT);
	Item ENDER_GRASS_BLOCK = registerBlock(StellarityBlockItemIds.ENDER_GRASS_BLOCK, StellarityBlocks.ENDER_GRASS_BLOCK);
	Item ASHEN_FROGLIGHT = registerBlock(StellarityBlockItemIds.ASHEN_FROGLIGHT, StellarityBlocks.ASHEN_FROGLIGHT);
	Item ROOTED_ENDER_DIRT = registerBlock(StellarityBlockItemIds.ROOTED_ENDER_DIRT, StellarityBlocks.ROOTED_ENDER_DIRT);
	Item ENDER_DIRT_PATH = registerBlock(StellarityBlockItemIds.ENDER_DIRT_PATH, StellarityBlocks.ENDER_DIRT_PATH);
	Item ALTAR_OF_THE_ACCURSED = registerBlock(StellarityBlockItemIds.ALTAR_OF_THE_ACCURSED, StellarityBlocks.ALTAR_OF_THE_ACCURSED);
	Item ENDERITE_BLOCK = registerBlock(StellarityBlockItemIds.ENDERITE_BLOCK, StellarityBlocks.ENDERITE_BLOCK);
	Item ENDERITE_ORE = registerBlock(StellarityBlockItemIds.ENDERITE_ORE, StellarityBlocks.ENDERITE_ORE);
	Item COARSE_ENDER_DIRT = registerBlock(StellarityBlockItemIds.COARSE_ENDER_DIRT, StellarityBlocks.COARSE_ENDER_DIRT);
	ColorCollection<Item> COLORED_HALLOWED_LEAVES = ColorCollection.zipMap(StellarityBlockItemIds.COLORED_HALLOWED_LEAVES, StellarityBlocks.COLORED_HALLOWED_LEAVES, StellarityItems::registerBlock);
	Item ALTAR_OF_THE_SACRED = registerBlock(StellarityBlockItemIds.ALTAR_OF_THE_SACRED, StellarityBlocks.ALTAR_OF_THE_SACRED);

	Item AMETHYII_PLANKS = registerBlock(StellarityBlockItemIds.AMETHYII_PLANKS, StellarityBlocks.AMETHYII_PLANKS);
	Item AMETHYII_SAPLING = registerBlock(StellarityBlockItemIds.AMETHYII_SAPLING, StellarityBlocks.AMETHYII_SAPLING);
	Item AMETHYII_LOG = registerBlock(StellarityBlockItemIds.AMETHYII_LOG, StellarityBlocks.AMETHYII_LOG);
	Item STRIPPED_AMETHYII_LOG = registerBlock(StellarityBlockItemIds.STRIPPED_AMETHYII_LOG, StellarityBlocks.STRIPPED_AMETHYII_LOG);
	Item STRIPPED_AMETHYII_WOOD = registerBlock(StellarityBlockItemIds.STRIPPED_AMETHYII_WOOD, StellarityBlocks.STRIPPED_AMETHYII_WOOD);
	Item AMETHYII_WOOD = registerBlock(StellarityBlockItemIds.AMETHYII_WOOD, StellarityBlocks.AMETHYII_WOOD);
	Item AMETHYII_LEAVES = registerBlock(StellarityBlockItemIds.AMETHYII_LEAVES, StellarityBlocks.AMETHYII_LEAVES);
	Item AMETHYII_SLAB = registerBlock(StellarityBlockItemIds.AMETHYII_SLAB, StellarityBlocks.AMETHYII_SLAB);
	Item AMETHYII_SHELF = registerBlock(StellarityBlockItemIds.AMETHYII_SHELF, StellarityBlocks.AMETHYII_SHELF);
	Item AMETHYII_FENCE = registerBlock(StellarityBlockItemIds.AMETHYII_FENCE, StellarityBlocks.AMETHYII_FENCE);
	Item AMETHYII_STAIRS = registerBlock(StellarityBlockItemIds.AMETHYII_STAIRS, StellarityBlocks.AMETHYII_STAIRS);
	Item AMETHYII_BUTTON = registerBlock(StellarityBlockItemIds.AMETHYII_BUTTON, StellarityBlocks.AMETHYII_BUTTON);
	Item AMETHYII_PRESSURE_PLATE = registerBlock(StellarityBlockItemIds.AMETHYII_PRESSURE_PLATE, StellarityBlocks.AMETHYII_PRESSURE_PLATE);
	Item AMETHYII_DOOR = registerBlock(StellarityBlockItemIds.AMETHYII_DOOR, StellarityBlocks.AMETHYII_DOOR);
	Item AMETHYII_TRAPDOOR = registerBlock(StellarityBlockItemIds.AMETHYII_TRAPDOOR, StellarityBlocks.AMETHYII_TRAPDOOR);
	Item AMETHYII_FENCE_GATE = registerBlock(StellarityBlockItemIds.AMETHYII_FENCE_GATE, StellarityBlocks.AMETHYII_FENCE_GATE);
	Item AMETHYII_SIGN = registerSign(StellarityBlockItemIds.AMETHYII_SIGN, StellarityBlocks.AMETHYII_SIGN, StellarityBlocks.AMETHYII_WALL_SIGN);
	Item AMETHYII_HANGING_SIGN = registerHangingSign(StellarityBlockItemIds.AMETHYII_HANGING_SIGN, StellarityBlocks.AMETHYII_HANGING_SIGN, StellarityBlocks.AMETHYII_WALL_HANGING_SIGN);

	Item HALLOWED_PLANKS = registerBlock(StellarityBlockItemIds.HALLOWED_PLANKS, StellarityBlocks.HALLOWED_PLANKS);
	Item HALLOWED_SAPLING = registerBlock(StellarityBlockItemIds.HALLOWED_SAPLING, StellarityBlocks.HALLOWED_SAPLING);
	Item HALLOWED_LOG = registerBlock(StellarityBlockItemIds.HALLOWED_LOG, StellarityBlocks.HALLOWED_LOG);
	Item STRIPPED_HALLOWED_LOG = registerBlock(StellarityBlockItemIds.STRIPPED_HALLOWED_LOG, StellarityBlocks.STRIPPED_HALLOWED_LOG);
	Item STRIPPED_HALLOWED_WOOD = registerBlock(StellarityBlockItemIds.STRIPPED_HALLOWED_WOOD, StellarityBlocks.STRIPPED_HALLOWED_WOOD);
	Item HALLOWED_WOOD = registerBlock(StellarityBlockItemIds.HALLOWED_WOOD, StellarityBlocks.HALLOWED_WOOD);
	Item HALLOWED_LEAVES = registerBlock(StellarityBlockItemIds.HALLOWED_LEAVES, StellarityBlocks.HALLOWED_LEAVES);
	Item HALLOWED_SLAB = registerBlock(StellarityBlockItemIds.HALLOWED_SLAB, StellarityBlocks.HALLOWED_SLAB);
	Item HALLOWED_SHELF = registerBlock(StellarityBlockItemIds.HALLOWED_SHELF, StellarityBlocks.HALLOWED_SHELF);
	Item HALLOWED_FENCE = registerBlock(StellarityBlockItemIds.HALLOWED_FENCE, StellarityBlocks.HALLOWED_FENCE);
	Item HALLOWED_STAIRS = registerBlock(StellarityBlockItemIds.HALLOWED_STAIRS, StellarityBlocks.HALLOWED_STAIRS);
	Item HALLOWED_BUTTON = registerBlock(StellarityBlockItemIds.HALLOWED_BUTTON, StellarityBlocks.HALLOWED_BUTTON);
	Item HALLOWED_PRESSURE_PLATE = registerBlock(StellarityBlockItemIds.HALLOWED_PRESSURE_PLATE, StellarityBlocks.HALLOWED_PRESSURE_PLATE);
	Item HALLOWED_DOOR = registerBlock(StellarityBlockItemIds.HALLOWED_DOOR, StellarityBlocks.HALLOWED_DOOR);
	Item HALLOWED_TRAPDOOR = registerBlock(StellarityBlockItemIds.HALLOWED_TRAPDOOR, StellarityBlocks.HALLOWED_TRAPDOOR);
	Item HALLOWED_FENCE_GATE = registerBlock(StellarityBlockItemIds.HALLOWED_FENCE_GATE, StellarityBlocks.HALLOWED_FENCE_GATE);
	Item HALLOWED_SIGN = registerSign(StellarityBlockItemIds.HALLOWED_SIGN, StellarityBlocks.HALLOWED_SIGN, StellarityBlocks.HALLOWED_WALL_SIGN);
	Item HALLOWED_HANGING_SIGN = registerHangingSign(StellarityBlockItemIds.HALLOWED_HANGING_SIGN, StellarityBlocks.HALLOWED_HANGING_SIGN, StellarityBlocks.HALLOWED_WALL_HANGING_SIGN);

	Item SHRUBBED_PLANKS = registerBlock(StellarityBlockItemIds.SHRUBBED_PLANKS, StellarityBlocks.SHRUBBED_PLANKS);
	Item SHRUBBED_SAPLING = registerBlock(StellarityBlockItemIds.SHRUBBED_SAPLING, StellarityBlocks.SHRUBBED_SAPLING);
	Item SHRUBBED_LOG = registerBlock(StellarityBlockItemIds.SHRUBBED_LOG, StellarityBlocks.SHRUBBED_LOG);
	Item STRIPPED_SHRUBBED_LOG = registerBlock(StellarityBlockItemIds.STRIPPED_SHRUBBED_LOG, StellarityBlocks.STRIPPED_SHRUBBED_LOG);
	Item STRIPPED_SHRUBBED_WOOD = registerBlock(StellarityBlockItemIds.STRIPPED_SHRUBBED_WOOD, StellarityBlocks.STRIPPED_SHRUBBED_WOOD);
	Item SHRUBBED_WOOD = registerBlock(StellarityBlockItemIds.SHRUBBED_WOOD, StellarityBlocks.SHRUBBED_WOOD);
	Item SHRUBBED_LEAVES = registerBlock(StellarityBlockItemIds.SHRUBBED_LEAVES, StellarityBlocks.SHRUBBED_LEAVES);
	Item SHRUBBED_SLAB = registerBlock(StellarityBlockItemIds.SHRUBBED_SLAB, StellarityBlocks.SHRUBBED_SLAB);
	Item SHRUBBED_SHELF = registerBlock(StellarityBlockItemIds.SHRUBBED_SHELF, StellarityBlocks.SHRUBBED_SHELF);
	Item SHRUBBED_FENCE = registerBlock(StellarityBlockItemIds.SHRUBBED_FENCE, StellarityBlocks.SHRUBBED_FENCE);
	Item SHRUBBED_STAIRS = registerBlock(StellarityBlockItemIds.SHRUBBED_STAIRS, StellarityBlocks.SHRUBBED_STAIRS);
	Item SHRUBBED_BUTTON = registerBlock(StellarityBlockItemIds.SHRUBBED_BUTTON, StellarityBlocks.SHRUBBED_BUTTON);
	Item SHRUBBED_PRESSURE_PLATE = registerBlock(StellarityBlockItemIds.SHRUBBED_PRESSURE_PLATE, StellarityBlocks.SHRUBBED_PRESSURE_PLATE);
	Item SHRUBBED_DOOR = registerBlock(StellarityBlockItemIds.SHRUBBED_DOOR, StellarityBlocks.SHRUBBED_DOOR);
	Item SHRUBBED_TRAPDOOR = registerBlock(StellarityBlockItemIds.SHRUBBED_TRAPDOOR, StellarityBlocks.SHRUBBED_TRAPDOOR);
	Item SHRUBBED_FENCE_GATE = registerBlock(StellarityBlockItemIds.SHRUBBED_FENCE_GATE, StellarityBlocks.SHRUBBED_FENCE_GATE);
	Item SHRUBBED_SIGN = registerSign(StellarityBlockItemIds.SHRUBBED_SIGN, StellarityBlocks.SHRUBBED_SIGN, StellarityBlocks.SHRUBBED_WALL_SIGN);
	Item SHRUBBED_HANGING_SIGN = registerHangingSign(StellarityBlockItemIds.SHRUBBED_HANGING_SIGN, StellarityBlocks.SHRUBBED_HANGING_SIGN, StellarityBlocks.SHRUBBED_WALL_HANGING_SIGN);

	Item PRISMATIC_PLANKS = registerBlock(StellarityBlockItemIds.PRISMATIC_PLANKS, StellarityBlocks.PRISMATIC_PLANKS);
	Item PRISMATIC_SAPLING = registerBlock(StellarityBlockItemIds.PRISMATIC_SAPLING, StellarityBlocks.PRISMATIC_SAPLING);
	Item PRISMATIC_LOG = registerBlock(StellarityBlockItemIds.PRISMATIC_LOG, StellarityBlocks.PRISMATIC_LOG);
	Item STRIPPED_PRISMATIC_LOG = registerBlock(StellarityBlockItemIds.STRIPPED_PRISMATIC_LOG, StellarityBlocks.STRIPPED_PRISMATIC_LOG);
	Item STRIPPED_PRISMATIC_WOOD = registerBlock(StellarityBlockItemIds.STRIPPED_PRISMATIC_WOOD, StellarityBlocks.STRIPPED_PRISMATIC_WOOD);
	Item PRISMATIC_WOOD = registerBlock(StellarityBlockItemIds.PRISMATIC_WOOD, StellarityBlocks.PRISMATIC_WOOD);
	Item PRISMATIC_LEAVES = registerBlock(StellarityBlockItemIds.PRISMATIC_LEAVES, StellarityBlocks.PRISMATIC_LEAVES);
	Item PRISMATIC_SLAB = registerBlock(StellarityBlockItemIds.PRISMATIC_SLAB, StellarityBlocks.PRISMATIC_SLAB);
	Item PRISMATIC_SHELF = registerBlock(StellarityBlockItemIds.PRISMATIC_SHELF, StellarityBlocks.PRISMATIC_SHELF);
	Item PRISMATIC_FENCE = registerBlock(StellarityBlockItemIds.PRISMATIC_FENCE, StellarityBlocks.PRISMATIC_FENCE);
	Item PRISMATIC_STAIRS = registerBlock(StellarityBlockItemIds.PRISMATIC_STAIRS, StellarityBlocks.PRISMATIC_STAIRS);
	Item PRISMATIC_BUTTON = registerBlock(StellarityBlockItemIds.PRISMATIC_BUTTON, StellarityBlocks.PRISMATIC_BUTTON);
	Item PRISMATIC_PRESSURE_PLATE = registerBlock(StellarityBlockItemIds.PRISMATIC_PRESSURE_PLATE, StellarityBlocks.PRISMATIC_PRESSURE_PLATE);
	Item PRISMATIC_DOOR = registerBlock(StellarityBlockItemIds.PRISMATIC_DOOR, StellarityBlocks.PRISMATIC_DOOR);
	Item PRISMATIC_TRAPDOOR = registerBlock(StellarityBlockItemIds.PRISMATIC_TRAPDOOR, StellarityBlocks.PRISMATIC_TRAPDOOR);
	Item PRISMATIC_FENCE_GATE = registerBlock(StellarityBlockItemIds.PRISMATIC_FENCE_GATE, StellarityBlocks.PRISMATIC_FENCE_GATE);
	Item PRISMATIC_SIGN = registerSign(StellarityBlockItemIds.PRISMATIC_SIGN, StellarityBlocks.PRISMATIC_SIGN, StellarityBlocks.PRISMATIC_WALL_SIGN);
	Item PRISMATIC_HANGING_SIGN = registerHangingSign(StellarityBlockItemIds.PRISMATIC_HANGING_SIGN, StellarityBlocks.PRISMATIC_HANGING_SIGN, StellarityBlocks.PRISMATIC_WALL_HANGING_SIGN);

	Item ASHEN_PLANKS = registerBlock(StellarityBlockItemIds.ASHEN_PLANKS, StellarityBlocks.ASHEN_PLANKS);
	Item ASHEN_SAPLING = registerBlock(StellarityBlockItemIds.ASHEN_SAPLING, StellarityBlocks.ASHEN_SAPLING);
	Item ASHEN_LOG = registerBlock(StellarityBlockItemIds.ASHEN_LOG, StellarityBlocks.ASHEN_LOG);
	Item STRIPPED_ASHEN_LOG = registerBlock(StellarityBlockItemIds.STRIPPED_ASHEN_LOG, StellarityBlocks.STRIPPED_ASHEN_LOG);
	Item STRIPPED_ASHEN_WOOD = registerBlock(StellarityBlockItemIds.STRIPPED_ASHEN_WOOD, StellarityBlocks.STRIPPED_ASHEN_WOOD);
	Item ASHEN_WOOD = registerBlock(StellarityBlockItemIds.ASHEN_WOOD, StellarityBlocks.ASHEN_WOOD);
	Item ASHEN_LEAVES = registerBlock(StellarityBlockItemIds.ASHEN_LEAVES, StellarityBlocks.ASHEN_LEAVES);
	Item ASHEN_SLAB = registerBlock(StellarityBlockItemIds.ASHEN_SLAB, StellarityBlocks.ASHEN_SLAB);
	Item ASHEN_SHELF = registerBlock(StellarityBlockItemIds.ASHEN_SHELF, StellarityBlocks.ASHEN_SHELF);
	Item ASHEN_FENCE = registerBlock(StellarityBlockItemIds.ASHEN_FENCE, StellarityBlocks.ASHEN_FENCE);
	Item ASHEN_STAIRS = registerBlock(StellarityBlockItemIds.ASHEN_STAIRS, StellarityBlocks.ASHEN_STAIRS);
	Item ASHEN_BUTTON = registerBlock(StellarityBlockItemIds.ASHEN_BUTTON, StellarityBlocks.ASHEN_BUTTON);
	Item ASHEN_PRESSURE_PLATE = registerBlock(StellarityBlockItemIds.ASHEN_PRESSURE_PLATE, StellarityBlocks.ASHEN_PRESSURE_PLATE);
	Item ASHEN_DOOR = registerBlock(StellarityBlockItemIds.ASHEN_DOOR, StellarityBlocks.ASHEN_DOOR);
	Item ASHEN_TRAPDOOR = registerBlock(StellarityBlockItemIds.ASHEN_TRAPDOOR, StellarityBlocks.ASHEN_TRAPDOOR);
	Item ASHEN_FENCE_GATE = registerBlock(StellarityBlockItemIds.ASHEN_FENCE_GATE, StellarityBlocks.ASHEN_FENCE_GATE);
	Item ASHEN_SIGN = registerSign(StellarityBlockItemIds.ASHEN_SIGN, StellarityBlocks.ASHEN_SIGN, StellarityBlocks.ASHEN_WALL_SIGN);
	Item ASHEN_HANGING_SIGN = registerHangingSign(StellarityBlockItemIds.ASHEN_HANGING_SIGN, StellarityBlocks.ASHEN_HANGING_SIGN, StellarityBlocks.ASHEN_WALL_HANGING_SIGN);

	Item INFERNO_PLANKS = registerBlock(StellarityBlockItemIds.INFERNO_PLANKS, StellarityBlocks.INFERNO_PLANKS);
	Item INFERNO_SAPLING = registerBlock(StellarityBlockItemIds.INFERNO_SAPLING, StellarityBlocks.INFERNO_SAPLING);
	Item INFERNO_LOG = registerBlock(StellarityBlockItemIds.INFERNO_LOG, StellarityBlocks.INFERNO_LOG);
	Item STRIPPED_INFERNO_LOG = registerBlock(StellarityBlockItemIds.STRIPPED_INFERNO_LOG, StellarityBlocks.STRIPPED_INFERNO_LOG);
	Item STRIPPED_INFERNO_WOOD = registerBlock(StellarityBlockItemIds.STRIPPED_INFERNO_WOOD, StellarityBlocks.STRIPPED_INFERNO_WOOD);
	Item INFERNO_WOOD = registerBlock(StellarityBlockItemIds.INFERNO_WOOD, StellarityBlocks.INFERNO_WOOD);
	Item INFERNO_LEAVES = registerBlock(StellarityBlockItemIds.INFERNO_LEAVES, StellarityBlocks.INFERNO_LEAVES);
	Item INFERNO_SLAB = registerBlock(StellarityBlockItemIds.INFERNO_SLAB, StellarityBlocks.INFERNO_SLAB);
	Item INFERNO_SHELF = registerBlock(StellarityBlockItemIds.INFERNO_SHELF, StellarityBlocks.INFERNO_SHELF);
	Item INFERNO_FENCE = registerBlock(StellarityBlockItemIds.INFERNO_FENCE, StellarityBlocks.INFERNO_FENCE);
	Item INFERNO_STAIRS = registerBlock(StellarityBlockItemIds.INFERNO_STAIRS, StellarityBlocks.INFERNO_STAIRS);
	Item INFERNO_BUTTON = registerBlock(StellarityBlockItemIds.INFERNO_BUTTON, StellarityBlocks.INFERNO_BUTTON);
	Item INFERNO_PRESSURE_PLATE = registerBlock(StellarityBlockItemIds.INFERNO_PRESSURE_PLATE, StellarityBlocks.INFERNO_PRESSURE_PLATE);
	Item INFERNO_DOOR = registerBlock(StellarityBlockItemIds.INFERNO_DOOR, StellarityBlocks.INFERNO_DOOR);
	Item INFERNO_TRAPDOOR = registerBlock(StellarityBlockItemIds.INFERNO_TRAPDOOR, StellarityBlocks.INFERNO_TRAPDOOR);
	Item INFERNO_FENCE_GATE = registerBlock(StellarityBlockItemIds.INFERNO_FENCE_GATE, StellarityBlocks.INFERNO_FENCE_GATE);
	Item INFERNO_SIGN = registerSign(StellarityBlockItemIds.INFERNO_SIGN, StellarityBlocks.INFERNO_SIGN, StellarityBlocks.INFERNO_WALL_SIGN);
	Item INFERNO_HANGING_SIGN = registerHangingSign(StellarityBlockItemIds.INFERNO_HANGING_SIGN, StellarityBlocks.INFERNO_HANGING_SIGN, StellarityBlocks.INFERNO_WALL_HANGING_SIGN);

	Item CALL_OF_THE_VOID = register(StellarityItemIds.CALL_OF_THE_VOID, CallOfTheVoid::new, CallOfTheVoid.PROPERTIES);
	Item FISHER_OF_VOIDS = register(StellarityItemIds.FISHER_OF_VOIDS, FishingRodItem::new, new Item.Properties().stacksTo(1).durability(100).rarity(Rarity.UNCOMMON));

	Item SUSHI = register(StellarityItemIds.SUSHI, basicFood(4, 2.4f));
	Item GOLDEN_CHORUS_FRUIT = register(StellarityItemIds.GOLDEN_CHORUS_FRUIT, tpFoodProperties(6, 14.4f, true, 300).rarity(Rarity.RARE).useCooldown(1.0F));
	Item FRIED_CHORUS_FRUIT = register(StellarityItemIds.FRIED_CHORUS_FRUIT, tpFoodProperties(7, 11.2f, 32).useCooldown(1.0F));
	Item FROZEN_CARPACCIO = register(StellarityItemIds.FROZEN_CARPACCIO, foodProperties(new Item.Properties(), new FoodProperties.Builder(),
		Consumables.defaultFood().onConsume(new ChanceConsumeEffect(new RandomStatusEffectConsumeEffect(
			Stream.of(MobEffects.ABSORPTION, MobEffects.STRENGTH, MobEffects.REGENERATION, MobEffects.RESISTANCE, MobEffects.JUMP_BOOST, MobEffects.SPEED)
				.map(e -> new MobEffectInstance(e, 30 * 20)).toList()), 0.6))
		, 7, 8.4f, false));
	Item ENDERMAN_FLESH = register(StellarityItemIds.ENDERMAN_FLESH, tpFoodProperties(4, 0.8f, 16, new StellarityItems.EffectChance(new MobEffectInstance(MobEffects.HUNGER, 40 * 20, 0), 0.8f)));
	Item CRYSTAL_HEARTFISH = register(StellarityItemIds.CRYSTAL_HEARTFISH, StellarityItems.foodProperties(new Item.Properties(), new FoodProperties.Builder(),
		Consumables.defaultFood().consumeSeconds(5f).onConsume(new IncrementAttributeModifierConsumeEffect(
			Attributes.MAX_HEALTH, Stellarity.id("crystal_heartfish"), AttributeModifier.Operation.ADD_VALUE, 1, Optional.of(10d)
		)), 0, 0.0f, true
	));
	Item GRILLED_ENDERMAN_FLESH = register(StellarityItemIds.GRILLED_ENDERMAN_FLESH, basicFood(6, 9.6f));
	Item FLAREFIN_KOI = register(StellarityItemIds.FLAREFIN_KOI, foodProperties(4, 0.8f, new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 16 * 20)));
	Item AMETHYST_BUDFISH = register(StellarityItemIds.AMETHYST_BUDFISH);
	Item CRIMSON_TIGERFISH = register(StellarityItemIds.CRIMSON_TIGERFISH, foodProperties(1, 0.2f,
		new MobEffectInstance(MobEffects.HUNGER, 30 * 20),
		new MobEffectInstance(MobEffects.POISON, 20 * 20)));
	Item ENDER_KOI = register(StellarityItemIds.ENDER_KOI, basicFood(1, 0.6f));
	Item FLESHY_PIRANHA = register(StellarityItemIds.FLESHY_PIRANHA, foodProperties(1, 0.2f,
		new MobEffectInstance(MobEffects.HUNGER, 30 * 20),
		new MobEffectInstance(MobEffects.POISON, 20 * 20)
	));
	Item BUBBLEFISH = register(StellarityItemIds.BUBBLEFISH, foodProperties(0, 0, new MobEffectInstance(MobEffects.WATER_BREATHING, 20 * 20)));
	Item PRISMITE = register(StellarityItemIds.PRISMITE, foodProperties(3, 1.8f, new MobEffectInstance(MobEffects.REGENERATION, 5 * 20)).rarity(Rarity.UNCOMMON));
	Item OVERGROWN_COD = register(StellarityItemIds.OVERGROWN_COD, Item::new,
		foodProperties(1, 0.2f, new MobEffectInstance(MobEffects.SLOWNESS, 3 * 20, 2)));
	Item SHULKER_BODY = register(StellarityItemIds.SHULKER_BODY, tpFoodProperties(4, 0.8f, true, 16, new StellarityItems.EffectChance(new MobEffectInstance(MobEffects.HUNGER, 40 * 20, 0), 0.3f)).useCooldown(1.0F));
	Item PRISMATIC_SUSHI = register(StellarityItemIds.PRISMATIC_SUSHI, foodProperties(4, 2.4f, true, new MobEffectInstance(MobEffects.HEALTH_BOOST, 40 * 20)).rarity(Rarity.UNCOMMON));
	Item SHEPHERD_PIE = register(StellarityItemIds.SHEPHERD_PIE, Item::new,
		foodProperties(20, 20f, true,
			new MobEffectInstance(MobEffects.HEALTH_BOOST, 20, 2),
			new MobEffectInstance(MobEffects.REGENERATION, 64 * 20, 1)
		));
	Item CHORUS_PIE = register(StellarityItemIds.CHORUS_PIE, foodProperties(8, 4.8f));
	Item PHANTOM_ITEM_FRAME = register(StellarityItemIds.PHANTOM_ITEM_FRAME, PhantomItemFrameItem::new, PhantomItemFrameItem.PROPERTIES);
	Item PHO = register(StellarityItemIds.PHO, Item::new, foodProperties(new Item.Properties().stacksTo(1).rarity(Rarity.RARE).craftRemainder(Items.BOWL),
		new FoodProperties.Builder(), Consumables.defaultFood(), 13, 20f, true,
		new MobEffectInstance(MobEffects.ABSORPTION, 150 * 20),
		new MobEffectInstance(MobEffects.STRENGTH, 150 * 20),
		new MobEffectInstance(MobEffects.REGENERATION, 32 * 20)
	).usingConvertsTo(Items.BOWL));
	Item FROST_MINNOW = register(StellarityItemIds.FROST_MINNOW, foodProperties(1, 0.2f,
		new MobEffectInstance(MobEffects.SLOWNESS, 20 * 20)
	));
	Item GOOSH = register(StellarityItemIds.GOOSH, foodProperties(1, 0,
		new MobEffectInstance(MobEffects.OOZING, 59 * 20),
		new MobEffectInstance(MobEffects.JUMP_BOOST, 15 * 20),
		new MobEffectInstance(MobEffects.NAUSEA, 5 * 20)
	));
	Item CHORUS_STEW = register(StellarityItemIds.CHORUS_STEW, Item::new, foodProperties(new Item.Properties().stacksTo(1).craftRemainder(Items.BOWL),
		new FoodProperties.Builder(), Consumables.defaultFood().consumeSeconds(1.6f), 13, 20f, true,
		new MobEffectInstance(MobEffects.ABSORPTION, 150 * 20),
		new MobEffectInstance(MobEffects.STRENGTH, 150 * 20),
		new MobEffectInstance(MobEffects.REGENERATION, 32 * 20)
	).usingConvertsTo(Items.BOWL));

	Item TAMARIS = register(StellarityItemIds.TAMARIS, Tamaris::new, Tamaris.PROPERTIES);
	Item CHORUS_PLATING = register(StellarityItemIds.CHORUS_PLATING);
	Item ENDERITE_SHARD = register(StellarityItemIds.ENDERITE_SHARD);
	Item ENDERITE_UPGRADE_SMITHING_TEMPLATE = register(StellarityItemIds.ENDERITE_UPGRADE_SMITHING_TEMPLATE, (properties) -> new SmithingTemplateItem(
		Component.translatable("item.stellarity.enderite_upgrade_smithing_template.applies_to").withStyle(ChatFormatting.BLUE),
		Component.translatable("item.stellarity.enderite_upgrade_smithing_template.ingredients", Component.translatable("item.stellarity.enderite_upgrade_smithing_template.ingredients.count.4"), Component.translatable("item.stellarity.hallowed_ingot")).withStyle(ChatFormatting.BLUE),
		Component.translatable("item.stellarity.enderite_upgrade_smithing_template.upgrade").withStyle(ChatFormatting.GRAY),
		Component.empty(),
		List.of(),
		List.of(), properties
	) {
		@Override
		public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, TooltipDisplay tooltipDisplay, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
			super.appendHoverText(itemStack, tooltipContext, tooltipDisplay, consumer, tooltipFlag);
			consumer.accept(CommonComponents.space().append(Component.translatable("item.stellarity.enderite_upgrade_smithing_template.ingredients", Component.translatable("item.stellarity.enderite_upgrade_smithing_template.ingredients.count.4"), Component.translatable("item.stellarity.chorus_plating")).withStyle(ChatFormatting.BLUE)));
			consumer.accept(CommonComponents.space().append(Component.translatable("item.stellarity.enderite_upgrade_smithing_template.ingredients", Component.translatable("item.stellarity.enderite_upgrade_smithing_template.ingredients.count.4"), Component.translatable("item.minecraft.shulker_shell")).withStyle(ChatFormatting.BLUE)));
			consumer.accept(CommonComponents.space().append(Component.translatable("item.stellarity.enderite_upgrade_smithing_template.ingredients", Component.translatable("item.stellarity.enderite_upgrade_smithing_template.ingredients.count.8"), Component.translatable("block.minecraft.cherry_leaves")).withStyle(ChatFormatting.BLUE)));
		}
	}, new Item.Properties().rarity(Rarity.RARE));

	Item HALLOWED_INGOT = register(StellarityItemIds.HALLOWED_INGOT);
	Item SAND_RUNE = register(StellarityItemIds.SAND_RUNE);
	Item STARLIGHT_SOOT = register(StellarityItemIds.STARLIGHT_SOOT);
	Item GILDED_PURPUR_KEY = register(StellarityItemIds.GILDED_PURPUR_KEY);
	Item PURPUR_KEY = register(StellarityItemIds.PURPUR_KEY);
	Item WINGED_KEY = register(StellarityItemIds.WINGED_KEY);

	Item PRISMATIC_PEARL = register(StellarityItemIds.PRISMATIC_PEARL, PrismaticPearlItem::new, PrismaticPearlItem.PROPERTIES);
	Item ENDONOMICON = register(StellarityItemIds.ENDONOMICON, Endonomicon::new, Endonomicon.PROPERTIES);

	Item MUSIC_DISC_DEVIANTS_LIGHT_MUSIC_BOX = register(StellarityItemIds.MUSIC_DISC_DEVIANTS_LIGHT_MUSIC_BOX,
		Item::new, new Item.Properties().stacksTo(1).jukeboxPlayable(StellarityJukeboxSongs.DEVIANTS_LIGHT_MUSIC_BOX)
	);
	Item MUSIC_DISC_FIRES_OF_HOKKAI = register(StellarityItemIds.MUSIC_DISC_FIRES_OF_HOKKAI,
		Item::new, new Item.Properties().stacksTo(1).jukeboxPlayable(StellarityJukeboxSongs.FIRES_OF_HOKKAI)
	);
	Item MUSIC_DISC_PRECIPICE_STEREO = register(StellarityItemIds.MUSIC_DISC_PRECIPICE_STEREO,
		Item::new, new Item.Properties().stacksTo(1).jukeboxPlayable(StellarityJukeboxSongs.PRECIPICE_STEREO)
	);


	ItemStackTemplate AMARENE_POTION = createPotion(StellarityPotions.AMARENE);

	ItemStackTemplate BLIND_RAGE_POTION = createPotion(StellarityPotions.BLIND_RAGE);
	ItemStackTemplate LONG_BLIND_RAGE_POTION = createPotion(StellarityPotions.LONG_BLIND_RAGE);

	ItemStackTemplate ENDURANCE_POTION = createPotion(StellarityPotions.ENDURANCE);
	ItemStackTemplate LONG_ENDURANCE_POTION = createPotion(StellarityPotions.LONG_ENDURANCE);
	ItemStackTemplate STRONG_ENDURANCE_POTION = createPotion(StellarityPotions.STRONG_ENDURANCE);

	ItemStackTemplate ENTANGLEMENT_POTION = createSplashPotion(StellarityPotions.ENTANGLEMENT);
	ItemStackTemplate LONG_ENTANGLEMENT_POTION = createSplashPotion(StellarityPotions.LONG_ENTANGLEMENT);
	ItemStackTemplate STRONG_ENTANGLEMENT_POTION = createSplashPotion(StellarityPotions.STRONG_ENTANGLEMENT);

	ItemStackTemplate FROST_CLOUD_POTION = createLingeringPotion(StellarityPotions.FROST_CLOUD);

	ItemStackTemplate HELLFIRE_TREADER_POTION = createPotion(StellarityPotions.HELLFIRE_TREADER);
	ItemStackTemplate LONG_HELLFIRE_TREADER_POTION = createPotion(StellarityPotions.LONG_HELLFIRE_TREADER);
	ItemStackTemplate STRONG_HELLFIRE_TREADER_POTION = createPotion(StellarityPotions.STRONG_HELLFIRE_TREADER);

	ItemStackTemplate LIFEFORCE_POTION = createPotion(StellarityPotions.LIFEFORCE);
	ItemStackTemplate LONG_LIFEFORCE_POTION = createPotion(StellarityPotions.LONG_LIFEFORCE);
	ItemStackTemplate STRONG_LIFEFORCE_POTION = createPotion(StellarityPotions.STRONG_LIFEFORCE);

	ItemStackTemplate SPELUNKER_POTION = createPotion(StellarityPotions.SPELUNKER);
	ItemStackTemplate LONG_SPELUNKER_POTION = createPotion(StellarityPotions.LONG_SPELUNKER);
	ItemStackTemplate STRONG_SPELUNKER_POTION = createPotion(StellarityPotions.STRONG_SPELUNKER);

	ItemStackTemplate POSEIDON_NECTAR = createPotion(StellarityPotions.POSEIDON_NECTAR);
	ItemStackTemplate RED_POTION = createPotion(StellarityPotions.RED);

	ItemStackTemplate REGENERAGA = createPotion(StellarityPotions.REGENERAGA);
	ItemStackTemplate LONG_REGENERAGA_POTION = createPotion(StellarityPotions.LONG_REGENERAGA);
	ItemStackTemplate STRONG_REGENERAGA_POTION = createPotion(StellarityPotions.STRONG_REGENERAGA);

	ItemStackTemplate LUCK_POTION = createPotion(StellarityPotions.LUCK);

	ItemStackTemplate CHORUS_JUICE = createPotion(StellarityPotions.CHORUS_JUICE);

	Item ROYAL_JELLY = register(StellarityItemIds.ROYAL_JELLY, foodProperties(new Item.Properties().stacksTo(1).craftRemainder(Items.GLASS_BOTTLE), new FoodProperties.Builder(), Consumables.defaultFood().consumeSeconds(1.5f).sound(SoundEvents.HONEY_DRINK).onConsume(RemoveHarmfulStatusEffectsConsumeEffect.INSTANCE), 6, 3.6f, true,
		new MobEffectInstance(MobEffects.ABSORPTION, 60 * 20)
	).usingConvertsTo(Items.GLASS_BOTTLE));

	Item ROYAL_JELLY_II = register(StellarityItemIds.ROYAL_JELLY_II, foodProperties(new Item.Properties().stacksTo(1).craftRemainder(Items.GLASS_BOTTLE), new FoodProperties.Builder(), Consumables.defaultFood().consumeSeconds(1.5f).sound(SoundEvents.HONEY_DRINK).onConsume(RemoveHarmfulStatusEffectsConsumeEffect.INSTANCE), 6, 3.6f, true,
		new MobEffectInstance(MobEffects.ABSORPTION, 30 * 20, 2)
	).usingConvertsTo(Items.GLASS_BOTTLE));

	Item SATCHEL_OF_VOIDS = register(StellarityItemIds.SATCHEL_OF_VOIDS, SatchelOfVoids::new, SatchelOfVoids.PROPERTIES);
	Item DUSKBERRY = register(StellarityItemIds.DUSKBERRY, Duskberry::new, Duskberry.PROPERTIES);

	Item SHULKER_HELMET = register(StellarityItemIds.SHULKER_HELMET, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.SHULKER, ArmorType.HELMET));
	Item SHULKER_CHESTPLATE = register(StellarityItemIds.SHULKER_CHESTPLATE, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.SHULKER, ArmorType.CHESTPLATE));
	Item SHULKER_LEGGINGS = register(StellarityItemIds.SHULKER_LEGGINGS, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.SHULKER, ArmorType.LEGGINGS));
	Item SHULKER_BOOTS = register(StellarityItemIds.SHULKER_BOOTS, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.SHULKER, ArmorType.BOOTS));

	Item ENDER_EGG = register(StellarityItemIds.ENDER_EGG, EggItem::new, new Item.Properties().stacksTo(16).delayedHolderComponent(DataComponents.CHICKEN_VARIANT, StellarityMobVariants.CHICKEN_END));

	Item VOIDED_ZOMBIE_SPAWN_EGG = registerSpawnEgg(StellarityItemIds.VOIDED_ZOMBIE_SPAWN_EGG, StellarityEntityTypes.VOIDED_ZOMBIE);
	Item VOIDED_SKELETON_SPAWN_EGG = registerSpawnEgg(StellarityItemIds.VOIDED_SKELETON_SPAWN_EGG, StellarityEntityTypes.VOIDED_SKELETON);
	Item VOIDED_SILVERFISH_SPAWN_EGG = registerSpawnEgg(StellarityItemIds.VOIDED_SILVERFISH_SPAWN_EGG, StellarityEntityTypes.VOIDED_SILVERFISH);
	Item VOIDED_SLIME_SPAWN_EGG = registerSpawnEgg(StellarityItemIds.VOIDED_SLIME_SPAWN_EGG, StellarityEntityTypes.VOIDED_SLIME);
	Item FLESH_PIGLIN_SPAWN_EGG = registerSpawnEgg(StellarityItemIds.FLESH_PIGLIN_SPAWN_EGG, StellarityEntityTypes.FLESH_PIGLIN);

	Item POTASSIFISH = register(StellarityItemIds.POTASSIFISH, foodProperties(1, 0.6f, new MobEffectInstance(MobEffects.REGENERATION, 4 * 20)));
	Item SHARANGA = register(StellarityItemIds.SHARANGA, Sharanga::new, Sharanga.PROPERTIES);
	Item SPECTRAL_FURY = register(StellarityItemIds.SPECTRAL_FURY, SpectralFury::new, SpectralFury.PROPERTIES);
	Item COPPER_ELEKTRA_SHIELD = register(StellarityItemIds.COPPER_ELEKTRA_SHIELD, CopperElektraShield::new, CopperElektraShield.PROPERTIES);
	Item ENDERMAN_HAND = register(StellarityItemIds.ENDERMAN_HAND, new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(1)
		.attributes(ItemAttributeModifiers.builder()
			.add(Attributes.BLOCK_INTERACTION_RANGE, new AttributeModifier(Stellarity.id("enderman_hand"), 3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.HAND)
			.build())
		.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
	);
	Item DRAGON_EYE = register(StellarityItemIds.DRAGON_EYE, new Item.Properties().stacksTo(1).rarity(Rarity.RARE));
	Item PHANTOM_WINGS = register(StellarityItemIds.PHANTOM_WINGS, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)
		.durability(70).repairable(StellarityItemTags.REPAIRS_PHANTOM_WINGS)
		.component(DataComponents.GLIDER, Unit.INSTANCE)
		.component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.CHEST).setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA).setAsset(StellarityEquipmentAssets.PHANTOM_WINGS).setDamageOnHurt(false).build())
		.component(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
			.add(Attributes.GRAVITY, new AttributeModifier(Stellarity.id("armor.chestplate"), 0.65, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), EquipmentSlotGroup.CHEST)
			.add(Attributes.SAFE_FALL_DISTANCE, new AttributeModifier(Stellarity.id("armor.chestplate"), 8, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.CHEST)
			.add(Attributes.FALL_DAMAGE_MULTIPLIER, new AttributeModifier(Stellarity.id("armor.chestplate"), -0.3, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), EquipmentSlotGroup.CHEST)
			.build())
	);
	Item LIFE_CRYSTAL = register(StellarityItemIds.LIFE_CRYSTAL, LifeCrystal::new, LifeCrystal.PROPERTIES);
	Item LOAF_OF_PLENTY = register(StellarityItemIds.LOAF_OF_PLENTY, foodProperties(
		new Item.Properties().stacksTo(1).useCooldown(10).rarity(Rarity.EPIC),
		new FoodProperties.Builder(), Consumables.defaultFood().onConsume(LoafOfPlentyConsumeEffect.INSTANCE), 5, 6, true
	));
	Item CANDIED_CHORUS_FRUIT = register(StellarityItemIds.CANDIED_CHORUS_FRUIT, tpFoodProperties(4, 2.4f, true, 16, new EffectChance(new MobEffectInstance(MobEffects.SPEED, 14 * 20))).useCooldown(1.0F));

	Item REINFORCED_HORSE_ARMOR = register(StellarityItemIds.REINFORCED_HORSE_ARMOR, new Item.Properties().horseArmor(StellarityArmorMaterials.REINFORCED).rarity(Rarity.UNCOMMON));

	Item BOOK_OF_JINX = register(StellarityItemIds.BOOK_OF_JINX, BookOfJinx::new, BookOfJinx.PROPERTIES);
	Item BOOK_OF_LIGHT = register(StellarityItemIds.BOOK_OF_LIGHT, BookOfLight::new, BookOfLight.PROPERTIES);
	Item BOOK_OF_OBSTRUCT = register(StellarityItemIds.BOOK_OF_OBSTRUCT, BookOfObstruct::new, BookOfObstruct.PROPERTIES);
	Item BOOK_OF_RETURN = register(StellarityItemIds.BOOK_OF_RETURN, BookOfReturn::new, BookOfReturn.PROPERTIES);
	Item BOOK_OF_CONVEYANCE = register(StellarityItemIds.BOOK_OF_CONVEYANCE, BookOfConveyance::new, BookOfConveyance.PROPERTIES);
	Item BOOK_OF_UPDRAFT = register(StellarityItemIds.BOOK_OF_UPDRAFT, BookOfUpdraft::new, BookOfUpdraft.PROPERTIES);

	Item STELLAR_STRIKER = register(StellarityItemIds.STELLAR_STRIKER, StellarStriker::new, StellarStriker.PROPERTIES);

	Item CHAMPION_HELMET = register(StellarityItemIds.CHAMPION_HELMET, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.CHAMPION, ArmorType.HELMET).durability(415));
	Item CHAMPION_CHESTPLATE = register(StellarityItemIds.CHAMPION_CHESTPLATE, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.CHAMPION, ArmorType.CHESTPLATE).durability(528));
	Item CHAMPION_LEGGINGS = register(StellarityItemIds.CHAMPION_LEGGINGS, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.CHAMPION, ArmorType.LEGGINGS).durability(495));
	Item CHAMPION_BOOTS = register(StellarityItemIds.CHAMPION_BOOTS, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.CHAMPION, ArmorType.BOOTS).durability(429));

	Item HALLOWED_HELMET = register(StellarityItemIds.HALLOWED_HELMET, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.HALLOWED, ArmorType.HELMET));
	Item HALLOWED_CHESTPLATE = register(StellarityItemIds.HALLOWED_CHESTPLATE, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.HALLOWED, ArmorType.CHESTPLATE));
	Item HALLOWED_LEGGINGS = register(StellarityItemIds.HALLOWED_LEGGINGS, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.HALLOWED, ArmorType.LEGGINGS));
	Item HALLOWED_BOOTS = register(StellarityItemIds.HALLOWED_BOOTS, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.HALLOWED, ArmorType.BOOTS));

	Item FLORAL_HELMET = register(StellarityItemIds.FLORAL_HELMET, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.FLORAL, ArmorType.HELMET));
	Item FLORAL_CHESTPLATE = register(StellarityItemIds.FLORAL_CHESTPLATE, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.FLORAL, ArmorType.CHESTPLATE));
	Item FLORAL_LEGGINGS = register(StellarityItemIds.FLORAL_LEGGINGS, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.FLORAL, ArmorType.LEGGINGS));
	Item FLORAL_BOOTS = register(StellarityItemIds.FLORAL_BOOTS, new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(StellarityArmorMaterials.FLORAL, ArmorType.BOOTS));

	Item DRAGON_WINGS = register(StellarityItemIds.DRAGON_WINGS, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)
		.durability(648).repairable(StellarityItemTags.REPAIRS_DRAGON_WINGS)
		.component(DataComponents.GLIDER, Unit.INSTANCE)
		.component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.CHEST).setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA).setAsset(StellarityEquipmentAssets.DRAGON_WINGS).setDamageOnHurt(false).build())
		.component(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
			.add(Attributes.ARMOR, new AttributeModifier(Stellarity.id("armor.chestplate"), 3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.CHEST)
			.add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(Stellarity.id("armor.chestplate"), 2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.CHEST)
			.add(Attributes.MOVEMENT_SPEED, new AttributeModifier(Stellarity.id("armor.chestplate"), -0.08, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.CHEST)
			.build())
	);
	Item EMPRESS_WINGS = register(StellarityItemIds.EMPRESS_WINGS, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)
		.durability(432).repairable(StellarityItemTags.REPAIRS_EMPRESS_WINGS)
		.component(DataComponents.GLIDER, Unit.INSTANCE)
		.component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.CHEST).setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA).setAsset(StellarityEquipmentAssets.EMPRESS_WINGS).setDamageOnHurt(false).build())
		.component(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
			.add(Attributes.MOVEMENT_SPEED, new AttributeModifier(Stellarity.id("armor.chestplate"), 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.CHEST)
			.add(Attributes.FALL_DAMAGE_MULTIPLIER, new AttributeModifier(Stellarity.id("armor.chestplate"), -0.25, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), EquipmentSlotGroup.CHEST)
			.add(Attributes.SAFE_FALL_DISTANCE, new AttributeModifier(Stellarity.id("armor.chestplate"), 4, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.CHEST)
			.add(Attributes.GRAVITY, new AttributeModifier(Stellarity.id("armor.chestplate"), -0.35, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), EquipmentSlotGroup.CHEST)
			.build())
	);

	Item SHULKER_SWORD = register(
		StellarityItemIds.SHULKER_SWORD, new Item.Properties().sword(StellarityToolMaterials.SHULKER, 3.0F, -2.4f * 1.1f).fireResistant()
	);
	Item SHULKER_SHOVEL = register(
		StellarityItemIds.SHULKER_SHOVEL, new Item.Properties().shovel(StellarityToolMaterials.SHULKER, 1.5F, -3.0F * 1.1f).fireResistant()
	);
	Item SHULKER_PICKAXE = register(
		StellarityItemIds.SHULKER_PICKAXE, new Item.Properties().pickaxe(StellarityToolMaterials.SHULKER, 1.0F, -2.8F * 1.1f).fireResistant()
	);
	Item SHULKER_AXE = register(StellarityItemIds.SHULKER_AXE, new Item.Properties().axe(StellarityToolMaterials.SHULKER, 5.0F, -3.0F * 1.1f).fireResistant());
	Item SHULKER_HOE = register(StellarityItemIds.SHULKER_HOE, new Item.Properties().hoe(StellarityToolMaterials.SHULKER, -4.0F, 0.0F).fireResistant());
	Item SHULKER_SPEAR = register(
		StellarityItemIds.SHULKER_SPEAR, new Item.Properties().spear(StellarityToolMaterials.SHULKER, 1.15F, 1.4F, 0.4F, 2.5F, 9.0F, 5.5F, 5.1F, 8.75F, 4.6F).fireResistant()
	);

	Item END_VILLAGE_MAP = register(StellarityItemIds.END_VILLAGE_MAP, MapItem::new, mapProperties());
	Item END_CITY_MAP = register(StellarityItemIds.END_CITY_MAP, MapItem::new, mapProperties());
	Item CHAPEL_OF_LIGHT_MAP = register(StellarityItemIds.CHAPEL_OF_LIGHT_MAP, MapItem::new, mapProperties());
	Item FLOATING_TREASURE_MAP = register(StellarityItemIds.FLOATING_TREASURE_MAP, MapItem::new, mapProperties());

	Item ASHEN_BOAT = registerBoat(StellarityItemIds.ASHEN_BOAT, StellarityEntityTypes.ASHEN_BOAT, new Item.Properties());
	Item AMETHYII_BOAT = registerBoat(StellarityItemIds.AMETHYII_BOAT, StellarityEntityTypes.AMETHYII_BOAT, new Item.Properties());
	Item HALLOWED_BOAT = registerBoat(StellarityItemIds.HALLOWED_BOAT, StellarityEntityTypes.HALLOWED_BOAT, new Item.Properties());
	Item SHRUBBED_BOAT = registerBoat(StellarityItemIds.SHRUBBED_BOAT, StellarityEntityTypes.SHRUBBED_BOAT, new Item.Properties());
	Item PRISMATIC_BOAT = registerBoat(StellarityItemIds.PRISMATIC_BOAT, StellarityEntityTypes.PRISMATIC_BOAT, new Item.Properties());
	Item INFERNO_BOAT = registerBoat(StellarityItemIds.INFERNO_BOAT, StellarityEntityTypes.INFERNO_BOAT, new Item.Properties());
	Item ASHEN_CHEST_BOAT = registerBoat(StellarityItemIds.ASHEN_CHEST_BOAT, StellarityEntityTypes.ASHEN_CHEST_BOAT, new Item.Properties());
	Item AMETHYII_CHEST_BOAT = registerBoat(StellarityItemIds.AMETHYII_CHEST_BOAT, StellarityEntityTypes.AMETHYII_CHEST_BOAT, new Item.Properties());
	Item HALLOWED_CHEST_BOAT = registerBoat(StellarityItemIds.HALLOWED_CHEST_BOAT, StellarityEntityTypes.HALLOWED_CHEST_BOAT, new Item.Properties());
	Item SHRUBBED_CHEST_BOAT = registerBoat(StellarityItemIds.SHRUBBED_CHEST_BOAT, StellarityEntityTypes.SHRUBBED_CHEST_BOAT, new Item.Properties());
	Item PRISMATIC_CHEST_BOAT = registerBoat(StellarityItemIds.PRISMATIC_CHEST_BOAT, StellarityEntityTypes.PRISMATIC_CHEST_BOAT, new Item.Properties());
	Item INFERNO_CHEST_BOAT = registerBoat(StellarityItemIds.INFERNO_CHEST_BOAT, StellarityEntityTypes.INFERNO_CHEST_BOAT, new Item.Properties());

	Item THE_BEGINNING = register(StellarityItemIds.THE_BEGINNING, SpiritDagger::new,  new Item.Properties().sword(StellarityToolMaterials.THE_BEGINNING, 3, -2f));
	Item THE_END = register(StellarityItemIds.THE_END, SpiritDagger::new,  new Item.Properties().sword(StellarityToolMaterials.THE_END, 3, -2f));

	Item DRAGONBLADE = register(StellarityItemIds.DRAGONBLADE, Dragonblade::new, Dragonblade.PROPERTIES);
	Item STARLESS_SCYTHE = register(StellarityItemIds.STARLESS_SCYTHE, StarlessScythe::new, StarlessScythe.PROPERTIES);
	Item PRISMEMBER = register(StellarityItemIds.PRISMEMBER, new Item.Properties().sword(ToolMaterial.NETHERITE, 3.0F, -2.4F)
	.delayedComponent(DataComponents.DAMAGE_TYPE, context -> context.getOrThrow(StellarityDamageTypes.PRISMEMBER)));



	static Item registerBoat(ResourceKey<Item> key, EntityType<? extends AbstractBoat> type, Item.Properties properties) {
		return register(key, BoatItem::new, properties.cookingFuel(ContextIntProviders.COOKING_TIME_BOATS).stacksTo(1).spawns(type));
	}

	static ItemStackTemplate createPotion(Holder<Potion> potion) {
		return new ItemStackTemplate(Items.POTION, DataComponentPatch.builder().set(DataComponents.POTION_CONTENTS, new PotionContents(potion)).build());
	}

	static ItemStackTemplate createSplashPotion(Holder<Potion> potion) {
		return new ItemStackTemplate(Items.SPLASH_POTION, DataComponentPatch.builder().set(DataComponents.POTION_CONTENTS, new PotionContents(potion)).build());
	}

	static ItemStackTemplate createLingeringPotion(Holder<Potion> potion) {
		return new ItemStackTemplate(Items.LINGERING_POTION, DataComponentPatch.builder().set(DataComponents.POTION_CONTENTS, new PotionContents(potion)).build());
	}

	static Item registerBlock(BlockItemId key, Block block) {
		return registerBlock(key, block, new Item.Properties());
	}

	static Item registerBlock(BlockItemId key, Block block, Item.Properties properties) {
		var itemKey = key.item();
		properties.useBlockDescriptionPrefix().setId(itemKey);
		Item item = new BlockItem(block, properties);

		return Registry.register(BuiltInRegistries.ITEM, itemKey, item);
	}

	static Item registerBlock(BlockItemId key, Block block, BiFunction<Block, Item.Properties, Item> itemFactory, Item.Properties properties) {
		var itemKey = key.item();
		properties.useBlockDescriptionPrefix().setId(itemKey);
		Item item = itemFactory.apply(block, properties);

		return Registry.register(BuiltInRegistries.ITEM, itemKey, item);
	}

	private static Item registerSpawnEgg(ResourceKey<Item> key, final EntityType<?> type) {
		return register(key, SpawnEggItem::new, (new Item.Properties()).spawns(type));
	}

	static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> itemFactory) {
		return register(key, itemFactory, new Item.Properties());
	}

	static Item register(ResourceKey<Item> key) {
		return register(key, Item::new);
	}

	static Item register(ResourceKey<Item> key, Item.Properties properties) {

		return register(key, Item::new, properties);
	}

	static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> itemFactory, Item.Properties properties) {
		properties.setId(key);
		Item item = itemFactory.apply(properties);

		Registry.register(BuiltInRegistries.ITEM, key, item);

		return item;
	}

	record EffectChance(MobEffectInstance effect, float chance) {
		public EffectChance(MobEffectInstance effect) {
			this(effect, 1.0f);
		}
	}

	private static Item.Properties mapProperties() {
		return new Item.Properties().component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY);
	}


	static Item.Properties foodProperties(Item.Properties properties, FoodProperties.Builder foodProperties, Consumable.Builder consumable, int nutrition, float saturation, boolean alwaysEat, EffectChance... effectChances) {
		foodProperties = foodProperties
			.nutrition(nutrition)
			.saturationModifier(saturation);
		if (alwaysEat) {
			foodProperties = foodProperties.alwaysEdible();
		}

		for (EffectChance ec : effectChances) {
			consumable = consumable.onConsume(new ApplyStatusEffectsConsumeEffect(ec.effect, ec.chance));
		}
		return properties.food(foodProperties.build(), consumable.build());

	}


	static Item.Properties foodProperties(Item.Properties properties, FoodProperties.Builder foodProperties,
	                                      int nutrition, float saturation, boolean alwaysEat, EffectChance... effectChances) {
		return foodProperties(properties, foodProperties, Consumables.defaultFood(), nutrition, saturation, alwaysEat, effectChances);
	}


	static Item.Properties foodProperties(int nutrition, float saturation, boolean alwaysEat, EffectChance... effectChances) {
		return foodProperties(new Item.Properties(), new FoodProperties.Builder(), nutrition, saturation, alwaysEat, effectChances);
	}

	static Item.Properties foodProperties(int nutrition, float saturation, EffectChance... effectChances) {
		return foodProperties(nutrition, saturation, false, effectChances);
	}

	static Item.Properties foodProperties(int nutrition, float saturation, MobEffectInstance first, MobEffectInstance... effects) {
		return foodProperties(nutrition, saturation, false, Streams.concat(Stream.of(first), Arrays.stream(effects)).map(EffectChance::new).toArray(EffectChance[]::new));
	}

	static Item.Properties foodProperties(int nutrition, float saturation, boolean alwaysEat, MobEffectInstance first, MobEffectInstance... effects) {
		return foodProperties(nutrition, saturation, alwaysEat, Streams.concat(Stream.of(first), Arrays.stream(effects)).map(EffectChance::new).toArray(EffectChance[]::new));
	}

	static Item.Properties foodProperties(Item.Properties properties, FoodProperties.Builder foodProperties, Consumable.Builder consumable, int nutrition, float saturation, boolean alwaysEat, MobEffectInstance first, MobEffectInstance... effects) {
		return foodProperties(properties, foodProperties, consumable, nutrition, saturation, alwaysEat,
			Streams.concat(Stream.of(first), Arrays.stream(effects)).map(EffectChance::new).toArray(EffectChance[]::new)
		);
	}

	static Item.Properties tpFoodProperties(int nutrition, float saturation, boolean alwaysEat, int teleportDiameter, StellarityItems.EffectChance... effectChances) {
		return tpFoodProperties(
			Consumables.defaultFood(),
			nutrition,
			saturation,
			alwaysEat,
			teleportDiameter,
			effectChances
		);
	}

	static Item.Properties tpFoodProperties(Consumable.Builder consumable, int nutrition, float saturation, boolean alwaysEat, float teleportDiameter, StellarityItems.EffectChance... effectChances) {
		return foodProperties(
			new Item.Properties(),
			new FoodProperties.Builder(),
			consumable.onConsume(new TeleportRandomlyConsumeEffect(teleportDiameter, true)),
			nutrition,
			saturation,
			alwaysEat,
			effectChances
		);
	}

//	static Item.Properties tpFoodProperties(Consumable.Builder consumable, int nutrition, float saturation, boolean alwaysEat, float teleportDiameter, boolean directionalParticles, StellarityItems.EffectChance... effectChances) {
//		return foodProperties(
//			new Item.Properties(),
//			new FoodProperties.Builder(),
//			consumable.onConsume(new TeleportRandomlyConsumeEffect(teleportDiameter, directionalParticles)),
//			nutrition,
//			saturation,
//			alwaysEat,
//			effectChances
//		);
//	}


	static Item.Properties tpFoodProperties(int nutrition, float saturation, int teleportDiameter, StellarityItems.EffectChance... effectChances) {
		return tpFoodProperties(
			nutrition,
			saturation,
			false,
			teleportDiameter,
			effectChances
		);
	}

	static Item.Properties basicFood(int nutrition, float saturation) {
		return foodProperties(nutrition, saturation, false);
	}

	static Item registerSign(BlockItemId id, Block block, Block wallBlock) {
		return registerBlock(id, block, (b, p) -> new StandingAndWallBlockItem(b, wallBlock, Direction.DOWN, p),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE).stacksTo(16).signText());
	}

	static Item registerHangingSign(BlockItemId id, Block block, Block wallBlock) {
		return registerBlock(id, block, (b, p) -> new StandingAndWallBlockItem(b, wallBlock, Direction.DOWN, p),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_HANGING_SIGNS).stacksTo(16).signText());
	}

	HashMap<Item, Integer> NAME_COLORS = new HashMap<>() {{
		put(ENDERITE_UPGRADE_SMITHING_TEMPLATE, TextColor.LIGHT_PURPLE.getValue());
		put(HALLOWED_INGOT, 0xD9E3ED);
		put(CHORUS_PLATING, 0xA372C3);
		put(BOOK_OF_RETURN, 0x9C369F);
		put(BOOK_OF_UPDRAFT, 0xE0E0E0);
		put(BOOK_OF_CONVEYANCE, 0xA946E7);
		put(BOOK_OF_OBSTRUCT, 0xF816FF);
		put(BOOK_OF_JINX, 0xF816FF);
		put(BOOK_OF_LIGHT, 0xFFF300);
		put(CHORUS_PIE, TextColor.WHITE.getValue());
		put(FROZEN_CARPACCIO, TextColor.WHITE.getValue());
		put(SUSHI, TextColor.WHITE.getValue());
		put(PHO, TextColor.AQUA.getValue());
		put(PRISMATIC_SUSHI, TextColor.YELLOW.getValue());
		put(GOLDEN_CHORUS_FRUIT, 0x55FFFF);
		put(GRILLED_ENDERMAN_FLESH, TextColor.WHITE.getValue());
		put(CHORUS_STEW, TextColor.WHITE.getValue());
		put(CANDIED_CHORUS_FRUIT, TextColor.WHITE.getValue());
		put(ENDERMAN_FLESH, TextColor.WHITE.getValue());
		put(SHULKER_BODY, TextColor.WHITE.getValue());
		put(FRIED_CHORUS_FRUIT, TextColor.WHITE.getValue());
		put(PRISMITE, TextColor.YELLOW.getValue());
		put(ENDERMAN_HAND, 0xed8cff);
		put(DRAGON_EYE, 0x9936D6);
		put(DUSKBERRY, 0xAB6AD1);
		put(COPPER_ELEKTRA_SHIELD, 0xE0976B);
//		put(SOARING_INSIGNIA, 0xFF76D0);
		put(LIFE_CRYSTAL, 0x9936D6);
//		put(STARSTRUCK_SHIELD, 0xFF76D0);
//		put(RADIANT_JEWEL, 0xff5555);
//		put(PRISMATIC_SHIELD, 0xFF76D0);
//		put(CREST_OF_THE_END, 0x9936D6);
		put(SHULKER_HOE, 0x976A97);
		put(SHULKER_SWORD, 0x976A97);
		put(SHULKER_AXE, 0x976A97);
		put(SHULKER_SHOVEL, 0x976A97);
		put(SHULKER_PICKAXE, 0x976A97);
		put(SHULKER_SPEAR, 0x976A97);
		put(FISHER_OF_VOIDS, 0x8865AF);
		put(ROYAL_JELLY, TextColor.YELLOW.getValue());
		put(ROYAL_JELLY_II, TextColor.YELLOW.getValue());
		put(REINFORCED_HORSE_ARMOR, 0x976A97);
		put(SHULKER_HELMET, 0x976A97);
		put(SHULKER_BOOTS, 0x976A97);
		put(SHULKER_CHESTPLATE, 0x976A97);
		put(SHULKER_LEGGINGS, 0x976A97);
		put(DRAGON_WINGS, 0x9936D6);
		put(PHANTOM_WINGS, TextColor.YELLOW.getValue());
		put(EMPRESS_WINGS, 0xFF76D0);
		put(HALLOWED_HELMET, 0xFFDD52);
		put(HALLOWED_BOOTS, 0xFFDD52);
		put(HALLOWED_CHESTPLATE, 0xFFDD52);
		put(HALLOWED_LEGGINGS, 0xFFDD52);
		put(FLORAL_HELMET, 0xFC92D3);
		put(FLORAL_BOOTS, 0xFC92D3);
		put(FLORAL_CHESTPLATE, 0xFC92D3);
		put(FLORAL_LEGGINGS, 0xFC92D3);
		put(CHAMPION_HELMET, 0xA87CC4);
		put(CHAMPION_BOOTS, 0xA87CC4);
		put(CHAMPION_CHESTPLATE, 0xA87CC4);
		put(CHAMPION_LEGGINGS, 0xA87CC4);
//		put(PRISMEMBER, 0xFF76D0);
		put(STELLAR_STRIKER, 0xFFF593);
		put(STARLESS_SCYTHE, 0xFFD70C);
//		put(SLAYER_CROSSBOW, TextColor.GOLD.getValue());
//		put(HARVESTER, 0x4BC6FF);
//		put(ANCIENT_WOODEN_SWORD, TextColor.WHITE.getValue());
//		put(PRISMATIC_PUNCH, 0xFF76D0);
		put(DRAGONBLADE, 0xCD6AFF);
		put(SPECTRAL_FURY, 0xBDF1FF);
//		put(KALEIDOSCOPE, 0xFFCF37);
		put(THE_BEGINNING, 0xF5DC68);
		put(THE_END, 0xF5DC68);
		put(CALL_OF_THE_VOID, TextColor.DARK_PURPLE.getValue());
		put(SHARANGA, 0xFF6B6B);
		put(TAMARIS, 0x9936D6);
//		put(FLUFFY_HAMMER, 0x9936D6);
		put(ALTAR_OF_THE_SACRED, 0xFFD655);
	}};

	static void init() {
		Stellarity.LOGGER.info("Registering Stellarity Items");
	}
}