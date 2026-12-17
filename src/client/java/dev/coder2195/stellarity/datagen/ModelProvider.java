package dev.coder2195.stellarity.datagen;

import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.registry.StellarityBlockFamilies;
import dev.coder2195.stellarity.registry.StellarityBlocks;
import dev.coder2195.stellarity.util.tuple.Tuple2;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.color.item.GrassColorSource;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static dev.coder2195.stellarity.registry.StellarityItems.*;
import static net.minecraft.client.data.models.BlockModelGenerators.*;
import static net.minecraft.client.data.models.model.TextureMapping.getBlockTexture;


public class ModelProvider extends FabricModelProvider {
	public ModelProvider(FabricPackOutput output) {
		super(output);
	}

	public final static Item[] FLAT_ITEMS = new Item[]{
		SUSHI,
		GOLDEN_CHORUS_FRUIT,
		FRIED_CHORUS_FRUIT,
		FROZEN_CARPACCIO,
		ENDERMAN_FLESH,
		CRYSTAL_HEARTFISH,
		GRILLED_ENDERMAN_FLESH,
		FLAREFIN_KOI,
		AMETHYST_BUDFISH,
		CRIMSON_TIGERFISH,
		ENDER_KOI,
		FLESHY_PIRANHA,
		BUBBLEFISH,
		PRISMITE,
		OVERGROWN_COD,
		PRISMATIC_SUSHI,
		SHEPHERD_PIE,
		CHORUS_PIE,
		PHO,
		PHANTOM_ITEM_FRAME,
		CHORUS_PLATING,
		ENDERITE_SHARD,
		ENDERITE_UPGRADE_SMITHING_TEMPLATE,
		HALLOWED_INGOT,
		SAND_RUNE,
		STARLIGHT_SOOT,
		GILDED_PURPUR_KEY,
		PURPUR_KEY,
		WINGED_KEY,
		PRISMATIC_PEARL,
		ENDONOMICON,
		MUSIC_DISC_DEVIANTS_LIGHT_MUSIC_BOX,
		MUSIC_DISC_FIRES_OF_HOKKAI,
		MUSIC_DISC_PRECIPICE_STEREO,
		ROYAL_JELLY,
		ROYAL_JELLY_II,
		SATCHEL_OF_VOIDS,
		DUSKBERRY,
		ENDER_EGG,
		VOIDED_SILVERFISH_SPAWN_EGG,
		VOIDED_ZOMBIE_SPAWN_EGG,
		VOIDED_SKELETON_SPAWN_EGG,
		VOIDED_SLIME_SPAWN_EGG,
		FLESH_PIGLIN_SPAWN_EGG,
		FROST_MINNOW,
		GOOSH,
		CHORUS_STEW,
		POTASSIFISH,
		ENDERMAN_HAND,
		DRAGON_EYE,
		LIFE_CRYSTAL,
		LOAF_OF_PLENTY,
		CANDIED_CHORUS_FRUIT,
		REINFORCED_HORSE_ARMOR,
		BOOK_OF_JINX,
		BOOK_OF_LIGHT,
		BOOK_OF_OBSTRUCT,
		BOOK_OF_UPDRAFT,
		BOOK_OF_CONVEYANCE,
		BOOK_OF_RETURN,
		END_VILLAGE_MAP,
		END_CITY_MAP,
		FLOATING_TREASURE_MAP,
		CHAPEL_OF_LIGHT_MAP,

		AMETHYII_BOAT,
		AMETHYII_CHEST_BOAT,
		HALLOWED_BOAT,
		HALLOWED_CHEST_BOAT,
		SHRUBBED_BOAT,
		SHRUBBED_CHEST_BOAT,
		PRISMATIC_BOAT,
		PRISMATIC_CHEST_BOAT,
		ASHEN_BOAT,
		ASHEN_CHEST_BOAT,
		INFERNO_BOAT,
		INFERNO_CHEST_BOAT
	};

	public static final List<Tuple2<Block, Block>> SAPLINGS = List.of(
		new Tuple2<>(StellarityBlocks.AMETHYII_SAPLING, StellarityBlocks.POTTED_AMETHYII_SAPLING),
		new Tuple2<>(StellarityBlocks.HALLOWED_SAPLING, StellarityBlocks.POTTED_HALLOWED_SAPLING),
		new Tuple2<>(StellarityBlocks.SHRUBBED_SAPLING, StellarityBlocks.POTTED_SHRUBBED_SAPLING),
		new Tuple2<>(StellarityBlocks.PRISMATIC_SAPLING, StellarityBlocks.POTTED_PRISMATIC_SAPLING),
		new Tuple2<>(StellarityBlocks.ASHEN_SAPLING, StellarityBlocks.POTTED_ASHEN_SAPLING),
		new Tuple2<>(StellarityBlocks.INFERNO_SAPLING, StellarityBlocks.POTTED_INFERNO_SAPLING)
	);

	public final static Item[] HANDHELD_ITEMS = new Item[]{
		TAMARIS, STELLAR_STRIKER,
		SHULKER_SWORD, SHULKER_PICKAXE, SHULKER_HOE, SHULKER_AXE, SHULKER_SHOVEL,
		THE_BEGINNING, THE_END,
		PRISMEMBER
	};

	public final static Block[] SIMPLE_BLOCKS = new Block[]{
		StellarityBlocks.ENDER_DIRT,
		StellarityBlocks.ROOTED_ENDER_DIRT,
		StellarityBlocks.ENDERITE_BLOCK,
		StellarityBlocks.ENDERITE_ORE,
		StellarityBlocks.COARSE_ENDER_DIRT
	};

	public static final List<Tuple2<Block, Block>> WOOD_BLOCKS = List.of(
		new Tuple2<>(StellarityBlocks.AMETHYII_LOG, StellarityBlocks.AMETHYII_WOOD),
		new Tuple2<>(StellarityBlocks.STRIPPED_AMETHYII_LOG, StellarityBlocks.STRIPPED_AMETHYII_WOOD),
		new Tuple2<>(StellarityBlocks.HALLOWED_LOG, StellarityBlocks.HALLOWED_WOOD),
		new Tuple2<>(StellarityBlocks.STRIPPED_HALLOWED_LOG, StellarityBlocks.STRIPPED_HALLOWED_WOOD),
		new Tuple2<>(StellarityBlocks.SHRUBBED_LOG, StellarityBlocks.SHRUBBED_WOOD),
		new Tuple2<>(StellarityBlocks.STRIPPED_SHRUBBED_LOG, StellarityBlocks.STRIPPED_SHRUBBED_WOOD),
		new Tuple2<>(StellarityBlocks.PRISMATIC_LOG, StellarityBlocks.PRISMATIC_WOOD),
		new Tuple2<>(StellarityBlocks.STRIPPED_PRISMATIC_LOG, StellarityBlocks.STRIPPED_PRISMATIC_WOOD),
		new Tuple2<>(StellarityBlocks.ASHEN_LOG, StellarityBlocks.ASHEN_WOOD),
		new Tuple2<>(StellarityBlocks.STRIPPED_ASHEN_LOG, StellarityBlocks.STRIPPED_ASHEN_WOOD),
		new Tuple2<>(StellarityBlocks.INFERNO_LOG, StellarityBlocks.INFERNO_WOOD),
		new Tuple2<>(StellarityBlocks.STRIPPED_INFERNO_LOG, StellarityBlocks.STRIPPED_INFERNO_WOOD)
	);

	public static final List<Tuple2<Block, Block>> SHELVES = List.of(
		new Tuple2<>(StellarityBlocks.AMETHYII_SHELF, StellarityBlocks.STRIPPED_AMETHYII_LOG),
		new Tuple2<>(StellarityBlocks.HALLOWED_SHELF, StellarityBlocks.STRIPPED_HALLOWED_LOG),
		new Tuple2<>(StellarityBlocks.SHRUBBED_SHELF, StellarityBlocks.STRIPPED_SHRUBBED_LOG),
		new Tuple2<>(StellarityBlocks.PRISMATIC_SHELF, StellarityBlocks.STRIPPED_PRISMATIC_LOG),
		new Tuple2<>(StellarityBlocks.ASHEN_SHELF, StellarityBlocks.STRIPPED_ASHEN_LOG),
		new Tuple2<>(StellarityBlocks.INFERNO_SHELF, StellarityBlocks.STRIPPED_INFERNO_LOG)
	);

	public static final BlockFamily[] BLOCK_FAMILIES = new BlockFamily[]{
		StellarityBlockFamilies.AMETHYII_PLANKS, StellarityBlockFamilies.HALLOWED_PLANKS, StellarityBlockFamilies.SHRUBBED_PLANKS, StellarityBlockFamilies.PRISMATIC_PLANKS, StellarityBlockFamilies.ASHEN_PLANKS, StellarityBlockFamilies.INFERNO_PLANKS
	};


	public void generateBush(BlockModelGenerators generators, Block block) {
		generators.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(BlockStateProperties.AGE_3)
				.select(0, plainVariant(generators.createSuffixedVariant(block, "_stage0", ModelTemplates.CROSS, TextureMapping::cross)))
				.select(1, plainVariant(generators.createSuffixedVariant(block, "_stage1", ModelTemplates.CROSS, TextureMapping::cross)))
				.select(2, plainVariant(generators.createSuffixedVariant(block, "_stage2", ModelTemplates.CROSS, TextureMapping::cross)))
				.select(3, plainVariant(generators.createSuffixedVariant(block, "_stage3", ModelTemplates.CROSS, TextureMapping::cross)))
			)
		);
	}


	@Override
	public void generateBlockStateModels(BlockModelGenerators generators) {
		for (var block : SIMPLE_BLOCKS)
			generators.createTrivialCube(block);

		generators.createNonTemplateModelBlock(StellarityBlocks.ALTAR_OF_THE_ACCURSED);
		generators.createNonTemplateModelBlock(StellarityBlocks.ALTAR_OF_THE_SACRED);

		var grass = plainModel(GRASS_BLOCK_TEMPLATE.create(StellarityBlocks.ENDER_GRASS_BLOCK, new TextureMapping()
				.put(TextureSlot.BOTTOM, getBlockTexture(StellarityBlocks.ENDER_DIRT))
				.put(TextureSlot.PARTICLE, getBlockTexture(StellarityBlocks.ENDER_DIRT))
				.put(TextureSlot.TOP, getBlockTexture(StellarityBlocks.ENDER_GRASS_BLOCK, "_top"))
				.put(TextureSlot.SIDE, getBlockTexture(StellarityBlocks.ENDER_GRASS_BLOCK, "_side"))
				.put(TEXTURE_SLOT_OVERLAY, getBlockTexture(StellarityBlocks.ENDER_GRASS_BLOCK, "_side_overlay")),
			generators.modelOutput
		));
		var grassSnow = ModelTemplates.CUBE_BOTTOM_TOP.createWithSuffix(StellarityBlocks.ENDER_GRASS_BLOCK, "_snow", new TextureMapping()
				.put(TextureSlot.BOTTOM, getBlockTexture(StellarityBlocks.ENDER_DIRT))
				.copyForced(TextureSlot.BOTTOM, TextureSlot.PARTICLE)
				.put(TextureSlot.TOP, getBlockTexture(StellarityBlocks.ENDER_GRASS_BLOCK, "_top"))
				.put(TextureSlot.SIDE, getBlockTexture(StellarityBlocks.ENDER_GRASS_BLOCK, "_side"))
			, generators.modelOutput);
		generators.createGrassLikeBlock(StellarityBlocks.ENDER_GRASS_BLOCK,
			createRotatedVariants(grass),
			plainVariant(grassSnow)
		);
		generators.registerSimpleTintedItemModel(StellarityBlocks.ENDER_GRASS_BLOCK, Stellarity.id("block/ender_grass_block"), new GrassColorSource(1.0f, 0.5f));


		Variant model = plainModel(DIRT_PATH_TEMPLATE.create(StellarityBlocks.ENDER_DIRT_PATH, new TextureMapping()
				.put(TextureSlot.BOTTOM, getBlockTexture(StellarityBlocks.ENDER_DIRT))
				.copyForced(TextureSlot.BOTTOM, TextureSlot.PARTICLE)
				.put(TextureSlot.TOP, getBlockTexture(StellarityBlocks.ENDER_DIRT_PATH, "_top"))
				.put(TextureSlot.SIDE, getBlockTexture(StellarityBlocks.ENDER_DIRT_PATH, "_side")),
			generators.modelOutput
		));
		generators.blockStateOutput.accept(MultiVariantGenerator.dispatch(StellarityBlocks.ENDER_DIRT_PATH, createRotatedVariants(model)));

		ModelTemplates.CUBE_ALL.create(Stellarity.id("block/purpur_block_alt1"), new TextureMapping()
				.put(TextureSlot.ALL, new Material(Stellarity.id("block/purpur_block_alt1"))),
			generators.modelOutput
		);
		ModelTemplates.CUBE_ALL.create(Stellarity.id("block/purpur_block_alt2"), new TextureMapping()
				.put(TextureSlot.ALL, new Material(Stellarity.id("block/purpur_block_alt2"))),
			generators.modelOutput
		);
		ITEM_FRAME_TEMPLATE.create(Stellarity.id("block/phantom_item_frame"), new TextureMapping()
				.put(TEXTURE_SLOT_WOOD, getBlockTexture(Blocks.PURPUR_PILLAR, "_top"))
				.copyForced(TEXTURE_SLOT_WOOD, TextureSlot.PARTICLE)
				.put(TextureSlot.BACK, getBlockTexture(Blocks.QUARTZ_PILLAR, "_top")),
			generators.modelOutput
		);

		generateBush(generators, StellarityBlocks.DUSKBERRY_BUSH);

		generators.createAxisAlignedPillarBlock(StellarityBlocks.ASHEN_FROGLIGHT, TexturedModel.COLUMN);

		var cauldronLiquid = TextureMapping.cauldron(TextureMapping.getBlockTexture(StellarityBlocks.DRAGON_BREATH_CAULDRON, "_liquid"));
		generators.blockStateOutput
			.accept(
				MultiVariantGenerator.dispatch(StellarityBlocks.DRAGON_BREATH_CAULDRON).with(
					PropertyDispatch.initial(LayeredCauldronBlock.LEVEL)
						.select(1, plainVariant(
							ModelTemplates.CAULDRON_LEVEL1.createWithSuffix(StellarityBlocks.DRAGON_BREATH_CAULDRON, "_level1", cauldronLiquid, generators.modelOutput)
						)).select(2, plainVariant(
							ModelTemplates.CAULDRON_LEVEL2.createWithSuffix(StellarityBlocks.DRAGON_BREATH_CAULDRON, "_level2", cauldronLiquid, generators.modelOutput)
						)).select(3, plainVariant(
							ModelTemplates.CAULDRON_FULL
								.createWithSuffix(StellarityBlocks.DRAGON_BREATH_CAULDRON, "_full", cauldronLiquid, generators.modelOutput)
						))
				)
			);

		for (var blockFamily : BLOCK_FAMILIES)
			generators.family(blockFamily.getBaseBlock()).generateFor(blockFamily);

		for (Tuple2<Block, Block> wood : WOOD_BLOCKS) generators.woodProvider(wood._1()).logWithHorizontal(wood._1()).wood(wood._2());

		for (var shelf : SHELVES) generators.createShelf(shelf._1(), shelf._2());
		for (var leaves : StellarityBlocks.TINTED_LEAVES) generators.createTintedLeaves(leaves, TexturedModel.LEAVES, -12012264);
		for (var leaves : StellarityBlocks.COLORED_HALLOWED_LEAVES.asList()) generators.createTrivialCube(leaves);
		for (Tuple2<Block, Block> sapling : SAPLINGS) generators.createPlantWithDefaultItem(sapling._1(), sapling._2(), PlantType.NOT_TINTED);
	}

	@Override
	public void generateItemModels(ItemModelGenerators generators) {
		for (var bow : List.of(CALL_OF_THE_VOID, SHARANGA, SPECTRAL_FURY)) {
			generators.generateBow(bow);
			generators.createFlatItemModel(bow, ModelTemplates.BOW);
		}
		
		generators.createFlatItemModel(STARLESS_SCYTHE, "_held", TEMPLATE_LARGE_WEAPON);
		for (var item : List.of(DRAGONBLADE, STARLESS_SCYTHE)) {
			generators.createFlatItemModel(item, ModelTemplates.FLAT_HANDHELD_ITEM);
			generators.itemModelOutput.accept(item, ItemModelUtils.select(new DisplayContext(), ItemModelUtils.plainModel(
				ModelLocationUtils.getModelLocation(item)), ItemModelUtils.when(
				List.of(
					ItemDisplayContext.FIRST_PERSON_LEFT_HAND, ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, ItemDisplayContext.THIRD_PERSON_LEFT_HAND, ItemDisplayContext.THIRD_PERSON_RIGHT_HAND
				), ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item, "_held"))
			)));
		}


		generators.declareCustomModelItem(SHULKER_BODY);
		generators.generateFishingRod(FISHER_OF_VOIDS);

		for (var handheld : HANDHELD_ITEMS)
			generators.generateFlatItem(handheld, ModelTemplates.FLAT_HANDHELD_ITEM);

		for (Item item : FLAT_ITEMS) {
			generators.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
		}

		generators.generateSpear(SHULKER_SPEAR);

		for (Item elytra : List.of(PHANTOM_WINGS, DRAGON_WINGS, EMPRESS_WINGS))
			generators.generateElytra(elytra);

		generators.generateTrimmableArmorSet(CHAMPION_HELMET, CHAMPION_CHESTPLATE, CHAMPION_LEGGINGS, CHAMPION_BOOTS, false, Map.of());
		generators.generateTrimmableArmorSet(HALLOWED_HELMET, HALLOWED_CHESTPLATE, HALLOWED_LEGGINGS, HALLOWED_BOOTS, false, Map.of());
		generators.generateTrimmableArmorSet(FLORAL_HELMET, FLORAL_CHESTPLATE, FLORAL_LEGGINGS, FLORAL_BOOTS, false, Map.of());
		generators.generateTrimmableArmorSet(SHULKER_HELMET, SHULKER_CHESTPLATE, SHULKER_LEGGINGS, SHULKER_BOOTS, false, Map.of());


		generators.generateShield(COPPER_ELEKTRA_SHIELD);
		SHIELD_TEMPLATE.create(Stellarity.id("item/copper_elektra_shield"), new TextureMapping()
				.put(TextureSlot.PARTICLE, getBlockTexture(Blocks.DARK_OAK_PLANKS)),
			generators.modelOutput
		);
		SHIELD_BLOCKING_TEMPLATE.create(Stellarity.id("item/copper_elektra_shield_blocking"), new TextureMapping()
				.put(TextureSlot.PARTICLE, getBlockTexture(Blocks.DARK_OAK_PLANKS)),
			generators.modelOutput
		);


	}

	public static final TextureSlot TEXTURE_SLOT_OVERLAY = TextureSlot.create("overlay");
	public static final TextureSlot TEXTURE_SLOT_WOOD = TextureSlot.create("wood");
	public static final ModelTemplate GRASS_BLOCK_TEMPLATE = create("grass_block", TEXTURE_SLOT_OVERLAY, TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
	public static final ModelTemplate DIRT_PATH_TEMPLATE = create("dirt_path", TextureSlot.BOTTOM, TextureSlot.SIDE, TextureSlot.TOP);
	public static final ModelTemplate ITEM_FRAME_TEMPLATE = create("template_item_frame", TEXTURE_SLOT_WOOD, TextureSlot.BACK);
	public static final ModelTemplate SHIELD_TEMPLATE = createItem("shield");
	public static final ModelTemplate SHIELD_BLOCKING_TEMPLATE = createItem("shield_blocking");
	public static final ModelTemplate TEMPLATE_LARGE_WEAPON = createStellarityItem("template_large_weapon", TextureSlot.LAYER0);


	private static ModelTemplate create(final TextureSlot... slots) {
		return new ModelTemplate(Optional.empty(), Optional.empty(), slots);
	}

	private static ModelTemplate create(final String id, final TextureSlot... slots) {
		return new ModelTemplate(Optional.of(Stellarity.mcId("block/" + id)), Optional.empty(), slots);
	}

	private static ModelTemplate createItem(final String id, final TextureSlot... slots) {
		return new ModelTemplate(Optional.of(Stellarity.mcId("item/" + id)), Optional.empty(), slots);
	}

	private static ModelTemplate createStellarityItem(final String id, final TextureSlot... slots) {
		return new ModelTemplate(Optional.of(Stellarity.id("item/" + id)), Optional.empty(), slots);
	}
	

	private static ModelTemplate create(final String id, final String suffix, final TextureSlot... slots) {
		return new ModelTemplate(Optional.of(Stellarity.mcId("block/" + id)), Optional.of(suffix), slots);
	}
}