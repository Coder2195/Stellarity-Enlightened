package dev.coder2195.stellarity.util;

import dev.coder2195.stellarity.loot_function.FunctionReference;
import dev.coder2195.stellarity.loot_pool_entry.ItemStackEntry;
import dev.coder2195.stellarity.mixin.accessor.SetComponentsFunctionAccessor;
import net.minecraft.advancements.predicates.*;
import net.minecraft.advancements.predicates.entity.EntityFlagsPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.predicates.entity.EntityTypePredicate;
import net.minecraft.core.*;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.entries.*;
import net.minecraft.world.level.storage.loot.functions.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static dev.coder2195.stellarity.util.ValueUtil.*;

public interface LootUtil {
	static LootPool.Builder pool() {
		return new LootPool.Builder();
	}

	static LootItemCondition.Builder onDamage(DamageSourcePredicate.Builder predicate) {
		return DamageSourceCondition.hasDamageSource(predicate);
	}

	static Holder<LootItemCondition> not(Holder<LootItemCondition> term) {
		return Holder.direct(new InvertedLootItemCondition(term));
	}

	static LootItemCondition.Builder not(LootItemCondition.Builder term) {
		return InvertedLootItemCondition.invert(term);
	}

	static DamageSourcePredicate.Builder damage() {
		return new DamageSourcePredicate.Builder();
	}

	static EntityPredicate.Builder predicate() {
		return new EntityPredicate.Builder();
	}

	static EntityTypePredicate entityType(EntityType<?> type) {
		return EntityTypePredicate.of(BuiltInRegistries.ENTITY_TYPE, type);
	}

	static EntityTypePredicate entityType(HolderGetter<EntityType<?>> lookup, TagKey<EntityType<?>> tag) {
		return EntityTypePredicate.of(lookup, tag);
	}

	static NbtPredicate nbt(CompoundTag tag) {
		return new NbtPredicate(tag);
	}

	static LootItemFunction explorationMap(Holder<MapDecorationType> decoration, HolderSet<Structure> destination, byte zoom, int searchRadius, boolean skipExisting) {
		return ExplorationMapFunction.makeExplorationMap(destination).setMapDecoration(decoration).setZoom(zoom).setSearchRadius(searchRadius).setSkipKnownStructures(skipExisting).build();
	}

	static LootItemFunction setName(Component text, SetNameFunction.Target target) {
		return SetNameFunction.setName(text, target).build();
	}



	static Holder<LootItemFunction> sequence(List<Holder<LootItemFunction>> functions) {
		return Holder.direct(SequenceFunction.of(functions));
	}
	@SafeVarargs
	static Holder<LootItemFunction> sequence(Holder<LootItemFunction>... functions) {
		return sequence(List.of(functions));
	}

	static Holder<LootItemFunction> reference(ResourceKey<LootItemFunction> function) {
		return Holder.direct(new FunctionReference(function));
	}

	static Holder<LootItemFunction> sequence(LootItemFunction... functions) {
		return sequence(Stream.of(functions).map(Holder::direct).toList());
	}


	static UniformContainerBase.Builder<?> item(ItemLike i) {
		return LootItem.lootTableItem(i);
	}

	static UniformContainerBase.Builder<?> item(ItemStackTemplate i) {
		return ItemStackEntry.lootTableItemStack(i);
	}

	static LootItemConditionalFunction.Builder<?> count(Holder<ContextIntProvider> provider) {
		return SetItemCountFunction.setCount(provider);
	}

	static LootItemConditionalFunction.Builder<?> count(int constant) {
		return SetItemCountFunction.setCount(num(constant));
	}

	static LootItemConditionalFunction.Builder<?> count(int min, int max) {
		return SetItemCountFunction.setCount(num(min, max));
	}

	static LootItemConditionalFunction.Builder<?> countAdd(Holder<ContextIntProvider> provider) {
		return SetItemCountFunction.setCount(provider, true);
	}

	static LootItemConditionalFunction.Builder<?> countAdd(int constant) {
		return SetItemCountFunction.setCount(num(constant), true);
	}

	static LootItemConditionalFunction.Builder<?> countAdd(int min, int max) {
		return SetItemCountFunction.setCount(num(min, max), true);
	}

	static <T> LootItemConditionalFunction.Builder<?> component(DataComponentType<T> type, T obj) {
		return SetComponentsFunction.setComponent(type, obj);
	}

	static EnchantWithLevelsFunction.Builder enchant(HolderGetter<Enchantment> enchantments, int min, int max) {
		return EnchantWithLevelsFunction.enchantWithLevels(enchantments, num(min, max));
	}

	static EnchantWithLevelsFunction.Builder enchant(HolderGetter.Provider provider, int min, int max) {
		return new EnchantWithLevelsFunction.Builder(num(min, max)).withOptions(provider.getOrThrow(EnchantmentTags.ON_RANDOM_LOOT));
	}


	static LootItemConditionalFunction.Builder<?> potion(Holder<Potion> potion) {
		return SetPotionFunction.setPotion(potion);
	}

	static LootItemConditionalFunction.Builder<?> damage(float damage) {
		return SetItemDamageFunction.setDamage(numf(damage));
	}

	static LootItemConditionalFunction.Builder<?> damage(float min, float max) {
		return SetItemDamageFunction.setDamage(numf(min, max));
	}


	static UniformContainerBase.Builder<?> lootTable(Holder<LootTable> table) {
		return NestedLootTable.lootTableReference(table);
	}

	static UniformContainerBase.Builder<?> lootTable(HolderGetter<LootTable> lookup, ResourceKey<LootTable> table) {
		return lootTable(lookup.getOrThrow(table));
	}

	static UniformContainerBase.Builder<?> lootTableBound(HolderGetter.Provider provider, ResourceKey<LootTable> table) {
		return lootTable(provider.getOrThrow(table));
	}

	static UniformContainerBase.Builder<?> lootTable(LootTable table) {
		return NestedLootTable.inlineLootTable(table);
	}

	static UniformContainerBase.Builder<?> lootTable(LootTable.Builder table) {
		return NestedLootTable.inlineLootTable(table.build());
	}

	static LootTable.Builder lootTable() {
		return LootTable.lootTable();
	}

	static BlockPredicate.Builder blockPredicate() {
		return BlockPredicate.Builder.block();
	}

	static Holder<LootItemCondition> floatValueCheck(Holder<ContextFloatProvider> value, FloatRangePredicate range) {
		return Holder.direct(new FloatValueCheck(value, range));
	}
	
	static EntryGroup.Builder group(LootPoolEntryContainer.Builder<?>... entries) {
		return EntryGroup.list(entries);
	}

	static LootItemCondition.Builder enchantInactive() {
		return EnchantmentActiveCheck.enchantmentInactiveCheck();
	}

	static LootItemCondition.Builder enchantActive() {
		return EnchantmentActiveCheck.enchantmentActiveCheck();
	}

	static LevelBasedValue.Linear levelBasedLinear(float base, float perLevelAboveFirst) {
		return new LevelBasedValue.Linear(base, perLevelAboveFirst);
	}

	static LevelBasedValue.Lookup levelBasedLookup(LevelBasedValue fallback, Float... values) {
		return LevelBasedValue.lookup(List.of(values), fallback);
	}

	static LevelBasedValue.Constant levelBasedConstant(float level) {
		return new LevelBasedValue.Constant(level);
	}

	static LootItemCondition.Builder randomChance(Holder<ContextFloatProvider> numberProvider) {
		return LootItemRandomChanceCondition.randomChance(numberProvider);
	}

	static LootItemCondition.Builder randomChance(float chance) {
		return LootItemRandomChanceCondition.randomChance(chance);
	}

	static FloatRangePredicate floatRange(float min, float max) {
		return FloatRangePredicate.range(min, max);
	}

	static FloatRangePredicate floatRange(float constant) {
		return FloatRangePredicate.exact(constant);
	}

	static FloatRangePredicate intRange(int min, int max) {
		return FloatRangePredicate.range(min, max);
	}

	static FloatRangePredicate intRange(int constant) {
		return FloatRangePredicate.exact(constant);
	}

	static <T extends Comparable<T> & StringRepresentable> StatePropertiesPredicate.Builder hasProperty(Property<T> property, T value) {
		return StatePropertiesPredicate.Builder.properties().hasProperty(property, value);
	}

	static StatePropertiesPredicate.Builder hasProperty(Property<Integer> property, int value) {
		return StatePropertiesPredicate.Builder.properties().hasProperty(property, value);
	}

	static StatePropertiesPredicate.Builder hasProperty(Property<Boolean> property, boolean value) {
		return StatePropertiesPredicate.Builder.properties().hasProperty(property, value);
	}

	static Holder<Enchantment> enchant(HolderLookup.Provider registries, ResourceKey<Enchantment> enchantment) {
		return registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantment);
	}

	static LootItemConditionalFunction.Builder<?> enchantLevel(Holder<Enchantment> enchantment, int i) {
		return ApplyBonusCount.addUniformBonusCount(enchantment, i);
	}

	@SafeVarargs
	static SequenceFunction modifiers(Holder<LootItemFunction>... functions) {
		return SequenceFunction.of(List.of(functions));
	}

	static LootItemFunction setComponents(DataComponentPatch components) {
		return SetComponentsFunctionAccessor.create(Optional.empty(), components);
	}

	static LootItemCondition.Builder chance(float chance) {
		return LootItemRandomChanceCondition.randomChance(chance);
	}

	static LootItemCondition.Builder chance(Holder<ContextFloatProvider> numberProvider) {
		return LootItemRandomChanceCondition.randomChance(numberProvider);
	}

	static EnchantRandomlyFunction.Builder enchant() {
		return EnchantRandomlyFunction.randomEnchantment();
	}

	@SafeVarargs
	static EnchantRandomlyFunction.Builder enchant(HolderGetter<Enchantment> holderGetter, ResourceKey<Enchantment>... enchantments) {
		return enchant().withOptions(HolderSet.direct(Stream.of(enchantments).map(holderGetter::getOrThrow).toList()));
	}

	static LootItemCondition.Builder entityProperty(LootContext.EntityTarget target, EntityPredicate.Builder predicate) {
		return LootItemEntityPropertyCondition.hasProperties(target, predicate.build());
	}

	static LootItemCondition.Builder damageSource(DamageSourcePredicate.Builder sourcePredicate) {
		return DamageSourceCondition.hasDamageSource(sourcePredicate);
	}

	static <T> TagPredicate<T> isTag(HolderGetter<T> holderGetter, TagKey<T> tagKey) {
		return TagPredicate.is(holderGetter, tagKey);
	}

	static <T> TagPredicate<T> isTag(HolderSet<T> holderSet) {
		return TagPredicate.is(holderSet);
	}

	static <T> TagPredicate<T> notTag(HolderGetter<T> holderGetter, TagKey<T> tagKey) {
		return TagPredicate.isNot(holderGetter, tagKey);
	}

	static <T> TagPredicate<T> notTag(HolderSet<T> holderSet) {
		return TagPredicate.isNot(holderSet);
	}

	static LootItemCondition.Builder entityProperty(EntityPredicate.Builder predicate) {
		return entityProperty(LootContext.EntityTarget.THIS, predicate);
	}

	static UniformContainerBase.Builder<?> empty() {
		return EmptyLootItem.emptyItem();
	}

	@SafeVarargs
	static LootItemCondition.Builder biome(Holder<Biome> ...biome) {
		return LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiomes(HolderSet.direct(biome)));
	}

	@SafeVarargs
	static LootItemCondition.Builder biome(HolderGetter<Biome> biomes, ResourceKey<Biome> ...biomeKeys) {
		return LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiomes(HolderSet.direct(Arrays.stream(biomeKeys).map(biomes::getOrThrow).toList())));
	}

	@SafeVarargs
	static Holder<LootItemCondition> all(Holder<LootItemCondition>... conditions) {
		return Holder.direct(AllOfCondition.allOf(HolderSet.direct(conditions)));
	}

	static LootItemCondition.Builder all(LootItemCondition.Builder... conditions) {
		return AllOfCondition.allOf(conditions);
	}

	static LootItemCondition.Builder any(LootItemCondition.Builder... conditions) {
		return AnyOfCondition.anyOf(conditions);
	}

	static EnchantedCountIncreaseFunction.Builder enchantCount(Holder<Enchantment> enchant, Holder<ContextFloatProvider> count) {
		return new EnchantedCountIncreaseFunction.Builder(enchant, count);
	}

	static EnchantedCountIncreaseFunction.Builder enchantCount(HolderLookup.Provider provider, Holder<ContextFloatProvider> count) {
		return EnchantedCountIncreaseFunction.lootingMultiplier( provider.lookupOrThrow(Registries.ENCHANTMENT), count);
	}

	static LootItemCondition.Builder playerKill() {
		return LootItemKilledByPlayerCondition.killedByPlayer();
	}

	static LootItemCondition.Builder chanceEnchanted(HolderGetter<Enchantment> enchantments, float chance, float perLevel) {
		return LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantments, chance, perLevel);
	}

	static LootItemCondition.Builder chanceEnchanted(HolderGetter.Provider provider, float chance, float perLevel) {
		return chanceEnchanted(provider.lookupOrThrow(Registries.ENCHANTMENT), chance, perLevel);
	}


	static LootItemCondition.Builder chanceEnchanted(Holder<Enchantment> enchantment, float chance, LevelBasedValue perLevel) {
		return () -> new LootItemRandomChanceWithEnchantedBonusCondition(chance, perLevel, enchantment);
	}

	static AlternativesEntry.Builder alternatives(LootPoolEntryContainer.Builder<?>... entries) {
		return new AlternativesEntry.Builder(entries);
	}

	static LocationPredicate.Builder location() {
		return LocationPredicate.Builder.location();
	}

	static EntityFlagsPredicate.Builder flags() {
		return EntityFlagsPredicate.Builder.flags();
	}

	static CopyComponentsFunction.Builder copyBlockEntity() {
		return CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY);
	}


}
