package dev.coder2195.stellarity.datagen.tags;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalEntityTypeTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

import java.util.concurrent.CompletableFuture;

import static dev.coder2195.stellarity.registry.StellarityEntityTypeIds.*;
import static dev.coder2195.stellarity.tags.StellarityEntityTypeTags.IMMUNE_TO_DRAGONBLADE;
import static dev.coder2195.stellarity.tags.StellarityEntityTypeTags.INVALID_TARGETS;
import static net.minecraft.tags.EntityTypeTags.*;
import static net.minecraft.world.entity.EntityTypeIds.*;

public class EntityTypeTagProvider extends FabricTagsProvider.EntityTypeTagsProvider {
	public EntityTypeTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
		super(output, completableFuture);
	}

	@SafeVarargs
	public final TagAppender<EntityType<?>> addTags(TagKey<EntityType<?>> tagKey, TagKey<EntityType<?>>... tags) {
		var appender = builder(tagKey);
		for (var tag : tags) {
			appender.forceAddTag(tag);
		}
		return appender;
	}

	@SuppressWarnings("unchecked")
	@Override
	public void addTags(HolderLookup.Provider provider) {
		addTags(INVALID_TARGETS, ConventionalEntityTypeTags.BOATS, IMPACT_PROJECTILES, ConventionalEntityTypeTags.MINECARTS).add(ITEM_FRAME, GLOW_ITEM_FRAME, PAINTING, ARMOR_STAND, LEASH_KNOT, INTERACTION,
			AREA_EFFECT_CLOUD, ENDER_PEARL, END_CRYSTAL, EVOKER_FANGS, EXPERIENCE_BOTTLE, EXPERIENCE_ORB, EYE_OF_ENDER,
			FALLING_BLOCK, FISHING_BOBBER, FIREWORK_ROCKET, FIREBALL, ITEM, LLAMA_SPIT, SHULKER_BULLET, SPLASH_POTION, LINGERING_POTION
		);

		addTags(BOAT).add(AMETHYII_BOAT, ASHEN_BOAT, PRISMATIC_BOAT, HALLOWED_BOAT, SHRUBBED_BOAT, INFERNO_BOAT);
		addTags(ConventionalEntityTypeTags.BOATS).add(AMETHYII_CHEST_BOAT, ASHEN_CHEST_BOAT, PRISMATIC_CHEST_BOAT, HALLOWED_CHEST_BOAT, SHRUBBED_CHEST_BOAT, INFERNO_CHEST_BOAT);

		addTags(INVERTED_HEALING_AND_HARM).add(VOIDED_SKELETON, VOIDED_ZOMBIE, FLESH_PIGLIN);
		addTags(BURN_IN_DAYLIGHT).add(VOIDED_SKELETON, VOIDED_ZOMBIE);
		addTags(ARROWS).add(SPECTRAL_BOLT, SPECTRAL_WISP, VOID_ARROW);
		addTags(FROG_FOOD).add(VOIDED_SLIME);
		addTags(DEFLECTS_PROJECTILES).add(OBSTRUCT_SPELL_BLOCK);
		addTags(IMMUNE_TO_DRAGONBLADE).add(ENDER_DRAGON);
		addTags(RAIDERS).add(END_EVOKER, END_ILLUSIONER, END_PILLAGER, END_RAVAGER, END_WITCH);
		addTags(ILLAGER).add(END_EVOKER, END_ILLUSIONER, END_PILLAGER, END_RAVAGER);
	}
}
