package dev.coder2195.stellarity.registry;

import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.util.tuple.Tuple3;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.EndPortalFrameBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.rule.blockentity.AppendLoot;

import java.util.List;
import java.util.stream.Stream;

import static dev.coder2195.stellarity.registry.StellarityBlocks.COARSE_ENDER_DIRT;
import static dev.coder2195.stellarity.registry.StellarityBlocks.ENDER_DIRT;
import static dev.coder2195.stellarity.util.ValueUtil.from;
import static dev.coder2195.stellarity.util.ValueUtil.numRaw;
import static net.minecraft.world.level.block.Blocks.*;

public interface StellarityProcessorLists {
	ResourceKey<StructureProcessorList> CAMPSITE = id("campsite");
	ResourceKey<StructureProcessorList> END_VILLAGE_FLOWERING_AZALEA_LEAVES = id("end_village_flowering_azalea_leaves");
	ResourceKey<StructureProcessorList> END_SHIPWRECK_DUNES = id("end_shipwreck_dunes");
	ResourceKey<StructureProcessorList> END_SHIPWRECK = id("end_shipwreck");
	ResourceKey<StructureProcessorList> CHAPEL_OF_LIGHT_FLOWERS = id("chapel_of_light_flowers");
	ResourceKey<StructureProcessorList> IGNORE_STRUCTURE_BLOCKS = id("ignore_structure_blocks");
	ResourceKey<StructureProcessorList> STRONGHOLD = id("stronghold");

	static void bootstrap(BootstrapContext<StructureProcessorList> context) {

		context.register(CAMPSITE, new StructureProcessorList(List.of(
			new RuleProcessor(List.of(
				new ProcessorRule(new RandomBlockMatchTest(END_STONE_BRICKS, 0.076f), AlwaysTrueTest.INSTANCE, from(END_STONE))
			))
		)));

		context.register(END_VILLAGE_FLOWERING_AZALEA_LEAVES, new StructureProcessorList(List.of(
			new RuleProcessor(List.of(
				new ProcessorRule(new RandomBlockMatchTest(AZALEA_LEAVES, 0.3f), AlwaysTrueTest.INSTANCE, from(AZALEA_LEAVES).setValue(LeavesBlock.PERSISTENT, true))
			))
		)));


		context.register(END_SHIPWRECK_DUNES, new StructureProcessorList(List.of(
			new RuleProcessor(List.of(
				new ProcessorRule(new RandomBlockMatchTest(ENDER_DIRT, 0.1f), AlwaysTrueTest.INSTANCE, from(END_STONE)),
				new ProcessorRule(new RandomBlockMatchTest(ENDER_DIRT, 0.25f), AlwaysTrueTest.INSTANCE, from(COARSE_ENDER_DIRT)),
				new ProcessorRule(new RandomBlockMatchTest(ENDER_DIRT, 0.35f), AlwaysTrueTest.INSTANCE, from(GRAVEL)),
				new ProcessorRule(new BlockMatchTest(ENDER_DIRT), AlwaysTrueTest.INSTANCE, from(SAND))
			)),
			new CappedProcessor(new RuleProcessor(List.of(
				new ProcessorRule(new BlockMatchTest(SAND), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(SUSPICIOUS_SAND), new AppendLoot(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_DUNES_RARE))
			)), numRaw(6, 12)),
			new CappedProcessor(new RuleProcessor(List.of(
				new ProcessorRule(new BlockMatchTest(SAND), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(SUSPICIOUS_SAND), new AppendLoot(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_DUNES_COMMON))
			)), numRaw(10, 18)),

			new CappedProcessor(new RuleProcessor(List.of(
				new ProcessorRule(new BlockMatchTest(GRAVEL), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(SUSPICIOUS_GRAVEL), new AppendLoot(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_DUNES_RARE))
			)), numRaw(6, 12)),
			new CappedProcessor(new RuleProcessor(List.of(
				new ProcessorRule(new BlockMatchTest(GRAVEL), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(SUSPICIOUS_GRAVEL), new AppendLoot(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_DUNES_COMMON))
			)), numRaw(10, 18)),
			new BlockIgnoreProcessor(List.of(STRUCTURE_VOID))
		)));


		context.register(END_SHIPWRECK, new StructureProcessorList(List.of(
			new RuleProcessor(List.of(
				new ProcessorRule(new RandomBlockMatchTest(ENDER_DIRT, 0.25f), AlwaysTrueTest.INSTANCE, from(END_STONE)),
				new ProcessorRule(new RandomBlockMatchTest(ENDER_DIRT, 0.3f), AlwaysTrueTest.INSTANCE, from(COARSE_ENDER_DIRT)),
				new ProcessorRule(new RandomBlockMatchTest(ENDER_DIRT, 0.15f), AlwaysTrueTest.INSTANCE, from(GRAVEL)),
				new ProcessorRule(new BlockMatchTest(ENDER_DIRT), AlwaysTrueTest.INSTANCE, from(SAND))
			)),
			new CappedProcessor(new RuleProcessor(List.of(
				new ProcessorRule(new BlockMatchTest(SAND), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(SUSPICIOUS_SAND), new AppendLoot(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_RARE))
			)), numRaw(5, 10)),
			new CappedProcessor(new RuleProcessor(List.of(
				new ProcessorRule(new BlockMatchTest(SAND), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(SUSPICIOUS_SAND), new AppendLoot(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_COMMON))
			)), numRaw(10, 18)),

			new CappedProcessor(new RuleProcessor(List.of(
				new ProcessorRule(new BlockMatchTest(GRAVEL), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(SUSPICIOUS_GRAVEL), new AppendLoot(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_RARE))
			)), numRaw(5, 10)),
			new CappedProcessor(new RuleProcessor(List.of(
				new ProcessorRule(new BlockMatchTest(GRAVEL), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(SUSPICIOUS_GRAVEL), new AppendLoot(StellarityLootTables.END_SHIPWRECK_ARCHAEOLOGY_COMMON))
			)), numRaw(10, 18)),
			new BlockIgnoreProcessor(List.of(STRUCTURE_VOID))
		)));

		context.register(CHAPEL_OF_LIGHT_FLOWERS, new StructureProcessorList(List.of(
			new BlockIgnoreProcessor(List.of(STRUCTURE_VOID, STRUCTURE_BLOCK, BARRIER)),
			new RuleProcessor(Stream.of(
				new Tuple3<>(DANDELION, 0.4f, POPPY),
				new Tuple3<>(DANDELION, 0.4f, BLUE_ORCHID),
				new Tuple3<>(DANDELION, 0.4f, ALLIUM),
				new Tuple3<>(DANDELION, 0.2f, AIR),
				new Tuple3<>(DANDELION, 0.4f, TALL_GRASS),
				new Tuple3<>(DANDELION, 0.4f, FERN),
				new Tuple3<>(POPPY, 0.4f, ALLIUM),
				new Tuple3<>(POPPY, 0.4f, TORCHFLOWER),
				new Tuple3<>(POPPY, 0.4f, BAMBOO_SAPLING),
				new Tuple3<>(POPPY, 0.4f, CHERRY_SAPLING),
				new Tuple3<>(PINK_TULIP, 0.4f, WHITE_TULIP),
				new Tuple3<>(PINK_TULIP, 0.4f, RED_TULIP),
				new Tuple3<>(PINK_TULIP, 0.4f, ORANGE_TULIP)
			).map(b ->
				new ProcessorRule(new RandomBlockMatchTest(b._1(), b._2()), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(b._3()))
			).toList())
		)));

		context.register(IGNORE_STRUCTURE_BLOCKS, new StructureProcessorList(List.of(new BlockIgnoreProcessor(List.of(STRUCTURE_VOID, STRUCTURE_BLOCK, BARRIER)))));

		context.register(STRONGHOLD, new StructureProcessorList(List.of(
			new BlockIgnoreProcessor(List.of(STRUCTURE_VOID)),
			new RuleProcessor(Stream.concat(
				Stream.of(
					new Tuple3<>(LANTERN, 0.2f, AIR),
					new Tuple3<>(WALL_TORCH, 0.2f, AIR),
					new Tuple3<>(CRACKED_STONE_BRICKS, 0.2f, COBBLESTONE),
					new Tuple3<>(STONE_BRICKS, 0.009f, MOSSY_STONE_BRICKS),
					new Tuple3<>(STONE_BRICKS, 0.11f, CRACKED_STONE_BRICKS),
					new Tuple3<>(TUFF_BRICKS, 0.25f, POLISHED_TUFF),
					new Tuple3<>(CARPET.purple(), 0.2f, AIR),
					new Tuple3<>(CARPET.purple(), 0.333f, CARPET.magenta()),
					new Tuple3<>(IRON_TRAPDOOR, 0.15f, AIR),
					new Tuple3<>(COBWEB, 0.2f, AIR)
				).map(b ->
					new ProcessorRule(new RandomBlockMatchTest(b._1(), b._2()), AlwaysTrueTest.INSTANCE, from(b._3()))
				),
				Stream.concat(
					Direction.Plane.HORIZONTAL.stream().map(direction -> new ProcessorRule(
						new RandomBlockStateMatchTest(from(END_PORTAL_FRAME).setValue(EndPortalFrameBlock.FACING, direction), 0.1f),
						AlwaysTrueTest.INSTANCE, from(END_PORTAL_FRAME).setValue(EndPortalFrameBlock.FACING, direction).setValue(EndPortalFrameBlock.HAS_EYE, true)
					)),
					Stream.of(new ProcessorRule(new BlockMatchTest(DECORATED_POT), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, from(DECORATED_POT), new AppendLoot(StellarityLootTables.STRONGHOLD_JUNK)))
				)
			).toList())
		)));
	}

	private static ResourceKey<StructureProcessorList> id(String id) {
		return Stellarity.key(Registries.PROCESSOR_LIST, id);
	}
}
