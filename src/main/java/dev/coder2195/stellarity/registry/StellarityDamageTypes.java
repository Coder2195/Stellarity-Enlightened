package dev.coder2195.stellarity.registry;

import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.interface_injection.ExtDamageType;
import dev.coder2195.stellarity.util.DamageTypeInfo;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;


public interface StellarityDamageTypes {
	ResourceKey<DamageType> BRITTLE = id("brittle");
	ResourceKey<DamageType> ELECTRIC = id("electric");
	ResourceKey<DamageType> FROSTBURN = id("frostburn");
	ResourceKey<DamageType> TAMARIS_EXECUTE = id("tamaris_execute");
	ResourceKey<DamageType> VOID_ARROW_SHRAPNEL = id("void_arrow_shrapnel");
	ResourceKey<DamageType> PRISMEMBER = id("prismember");
	ResourceKey<DamageType> STRIKER_STAR = id("striker_star");
	ResourceKey<DamageType> BLOOM = id("bloom");
	ResourceKey<DamageType> SPIRIT_SLASH = id("spirit_slash");
	ResourceKey<DamageType> DRAGONBLADE_PUNCH = id("dragonblade_punch");
	ResourceKey<DamageType> STARLESS_SCYTHE = id("starless_scythe");

	static void bootstrap(BootstrapContext<DamageType> context) {
		context.register(StellarityDamageTypes.BRITTLE, ExtDamageType.apply(
			new DamageType("stellarity.brittle", DamageScaling.NEVER, 0.1f, DamageEffects.FREEZING),
			new DamageTypeInfo(0.4f, 0)
		));
		context.register(StellarityDamageTypes.FROSTBURN, new DamageType("stellarity.frostburn", DamageScaling.NEVER, 0.1f, DamageEffects.FREEZING));
		context.register(StellarityDamageTypes.TAMARIS_EXECUTE, new DamageType("stellarity.tamaris_execute", DamageScaling.NEVER, 0.1f));
		context.register(StellarityDamageTypes.VOID_ARROW_SHRAPNEL, new DamageType("stellarity.void_arrow_shrapnel", DamageScaling.NEVER, 0.1f));
		context.register(StellarityDamageTypes.PRISMEMBER, ExtDamageType.apply(
			new DamageType("player", DamageScaling.NEVER, 0.1f),
			new DamageTypeInfo(0.3f, 0)
		));
		context.register(StellarityDamageTypes.ELECTRIC, new DamageType("lightningBolt", DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, 0.1f));
		context.register(StellarityDamageTypes.STRIKER_STAR, ExtDamageType.apply(
			new DamageType("stellarity.striker_star", DamageScaling.NEVER, 0.1f),
			new DamageTypeInfo(0.5f, 0)
		));
		context.register(StellarityDamageTypes.BLOOM, new DamageType("stellarity.bloom", DamageScaling.NEVER, 0.1f));
		context.register(StellarityDamageTypes.SPIRIT_SLASH, new DamageType("stellarity.spirit_slash", DamageScaling.NEVER, 0.1f));
		context.register(StellarityDamageTypes.DRAGONBLADE_PUNCH, ExtDamageType.apply(
			new DamageType("stellarity.dragonblade_punch", DamageScaling.NEVER, 0.1f),
			new DamageTypeInfo(0.4f, 0)
		));
		context.register(StellarityDamageTypes.STARLESS_SCYTHE, new DamageType("stellarity.starless_scythe", DamageScaling.NEVER, 0.1f));
	}

	private static ResourceKey<DamageType> id(String id) {
		return Stellarity.key(Registries.DAMAGE_TYPE, id);
	}
}