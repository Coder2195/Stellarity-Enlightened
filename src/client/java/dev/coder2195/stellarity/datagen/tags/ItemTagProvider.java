package dev.coder2195.stellarity.datagen.tags;

import dev.coder2195.stellarity.tags.StellarityItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.BlockItemTagAppender;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static dev.coder2195.stellarity.registry.StellarityItemIds.*;
import static net.minecraft.references.ItemIds.*;


public class ItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

	public ItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
		super(output, completableFuture);
	}

	@SafeVarargs
	public final BlockItemTagAppender<Item> addTags(TagKey<Item> tagKey, TagKey<Item>... tags) {
		var appender = builder(tagKey);
		for (var tag : tags) {
			appender.forceAddTag(tag);
		}
		return appender;
	}

	public final BlockItemTagAppender<Item> addTags(BlockItemTagId tagKey, BlockItemTagId... tags) {
		var appender = builder(tagKey.item());
		for (var tag : tags) {
			appender.forceAddTag(tag.item());
		}
		return appender;
	}

	@Override
	public void addTags(HolderLookup.Provider provider) {
		new BlockItemTagProvider<>(this::addTags, true).run();

		addTags(ItemTags.FISHING_ENCHANTABLE).add(FISHER_OF_VOIDS);

		addTags(StellarityItemTags.FISHES).add(
			AMETHYST_BUDFISH,
			BUBBLEFISH,
			CRIMSON_TIGERFISH,
			ENDER_KOI,
			FLAREFIN_KOI,
			CRYSTAL_HEARTFISH,
			GOOSH,
			FLESHY_PIRANHA,
			OVERGROWN_COD,
			FROST_MINNOW,
			POTASSIFISH,
			PRISMITE
		);

		addTags(StellarityItemTags.BOWS).add(CALL_OF_THE_VOID, SHARANGA, SPECTRAL_FURY);

		addTags(ItemTags.HEAD_ARMOR).add(SHULKER_HELMET, CHAMPION_HELMET, HALLOWED_HELMET, FLORAL_HELMET);
		addTags(ItemTags.CHEST_ARMOR).add(SHULKER_CHESTPLATE, CHAMPION_CHESTPLATE, HALLOWED_CHESTPLATE, FLORAL_CHESTPLATE);
		addTags(ItemTags.LEG_ARMOR).add(SHULKER_LEGGINGS, CHAMPION_LEGGINGS, HALLOWED_LEGGINGS, FLORAL_LEGGINGS);
		addTags(ItemTags.FOOT_ARMOR).add(SHULKER_BOOTS, CHAMPION_BOOTS, HALLOWED_BOOTS, FLORAL_BOOTS);

		addTags(ItemTags.FISHES, StellarityItemTags.FISHES);
		addTags(StellarityItemTags.ELYTRA_ENCHANTABLE).add(ItemIds.ELYTRA);

		addTags(ItemTags.BOW_ENCHANTABLE, StellarityItemTags.BOWS);
		addTags(StellarityItemTags.RANGED_ENCHANTABLE, ItemTags.BOW_ENCHANTABLE, ItemTags.CROSSBOW_ENCHANTABLE);
		// todo: add tridents
		addTags(ItemTags.TRIDENT_ENCHANTABLE);

		addTags(ItemTags.SWORDS).add(TAMARIS, STELLAR_STRIKER, THE_BEGINNING, THE_END, DRAGONBLADE, PRISMEMBER);
		addTags(ItemTags.PICKAXES).add(SHULKER_PICKAXE);
		addTags(ItemTags.AXES).add(SHULKER_AXE);
		addTags(ItemTags.HOES).add(SHULKER_HOE, STARLESS_SCYTHE);
		addTags(ItemTags.SHOVELS).add(SHULKER_SHOVEL);
		addTags(ItemTags.SPEARS).add(SHULKER_SPEAR);

		var donator = addTags(StellarityItemTags.DONATOR);
		List.of(BELL_FLOWER, LOAF_OF_PLENTY, FLUFFY_HAMMER, SANDSTORM_TRIDENT, SHULKER_PICKAXE, SHULKER_SHOVEL, SHULKER_SWORD, SHULKER_AXE, LOAF_OF_PLENTY,  SHULKER_AXE, SHULKER_PICKAXE, SHULKER_HOE, SHULKER_SPEAR, SHULKER_SHOVEL, SHULKER_SWORD).forEach(donator::addOptional);

		var developer = addTags(StellarityItemTags.DEVELOPER);
		List.of(TAMARIS, HARVESTER, STELLAR_STRIKER, POTASSIFISH, THE_BEGINNING, THE_END).forEach(developer::addOptional);

		addTags(StellarityItemTags.REPAIRS_CHAMPION_ARMOR).add(CHORUS_PLATING);
		addTags(StellarityItemTags.REPAIRS_HALLOWED_ARMOR).add(HALLOWED_INGOT);
		addTags(StellarityItemTags.REPAIRS_REINFORCED_ARMOR).add(NETHERITE_INGOT);
		addTags(StellarityItemTags.REPAIRS_SHULKER_ARMOR).add(SHULKER_SHELL);
		addTags(StellarityItemTags.REPAIRS_FLORAL_ARMOR).add(NETHERITE_INGOT);

		addTags(StellarityItemTags.SHULKER_ARMOR).add(SHULKER_HELMET, SHULKER_CHESTPLATE, SHULKER_LEGGINGS, SHULKER_BOOTS);
		addTags(StellarityItemTags.FLORAL_ARMOR).add(FLORAL_HELMET, FLORAL_CHESTPLATE, FLORAL_LEGGINGS, FLORAL_BOOTS);
		addTags(StellarityItemTags.HALLOWED_ARMOR).add(HALLOWED_HELMET, HALLOWED_CHESTPLATE, HALLOWED_LEGGINGS, HALLOWED_BOOTS);
		addTags(StellarityItemTags.CHAMPION_ARMOR).add(CHAMPION_HELMET, CHAMPION_CHESTPLATE, CHAMPION_LEGGINGS, CHAMPION_BOOTS);

		addTags(StellarityItemTags.REPAIRS_PHANTOM_WINGS).add(PHANTOM_MEMBRANE);
		addTags(StellarityItemTags.REPAIRS_DRAGON_WINGS).add(PHANTOM_MEMBRANE);
		addTags(StellarityItemTags.REPAIRS_EMPRESS_WINGS).add(PHANTOM_MEMBRANE);
		addTags(StellarityItemTags.SHULKER_TOOL_MATERIALS).add(SHULKER_SHELL);

		addTags(StellarityItemTags.SPIRIT_DAGGERS).add(THE_BEGINNING, THE_END);

		addTags(ItemTags.BOATS).add(ASHEN_BOAT, AMETHYII_BOAT, HALLOWED_BOAT, SHRUBBED_BOAT, PRISMATIC_BOAT, INFERNO_BOAT);
		addTags(ItemTags.CHEST_BOATS).add(ASHEN_CHEST_BOAT, AMETHYII_CHEST_BOAT, HALLOWED_CHEST_BOAT, SHRUBBED_CHEST_BOAT, PRISMATIC_CHEST_BOAT, INFERNO_CHEST_BOAT);
	}
}
