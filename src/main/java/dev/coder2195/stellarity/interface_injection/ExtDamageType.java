package dev.coder2195.stellarity.interface_injection;

import dev.coder2195.stellarity.util.DamageTypeInfo;
import net.minecraft.world.damagesource.DamageType;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public interface ExtDamageType {
	default @Nullable DamageTypeInfo stellarity$getDamageTypeInfo() {
		throw new AssertionError("Not transformed!");
	}

	default void stellarity$setDamageTypeInfo(@Nullable DamageTypeInfo damageTypeInfo) {
		throw new AssertionError("Not transformed!");
	}

	default void stellarity$setDamageTypeInfo(Optional<DamageTypeInfo> damageTypeInfo) {
		stellarity$setDamageTypeInfo(damageTypeInfo.orElse(null));
	}

	default Optional<DamageTypeInfo> stellarity$getDamageTypeInfoOptional() {
		return Optional.ofNullable(stellarity$getDamageTypeInfo());
	}

	static DamageType apply(DamageType damageType, @Nullable DamageTypeInfo damageTypeInfo) {
		damageType.stellarity$setDamageTypeInfo(damageTypeInfo);
		return damageType;
	}

	static DamageType applyWithOptional(DamageType damageType, Optional<DamageTypeInfo> damageTypeInfo) {
		damageType.stellarity$setDamageTypeInfo(damageTypeInfo);
		return damageType;
	}

	static DamageType applyDefaults(DamageType fight) {
		return apply(fight, null);
	}
}
