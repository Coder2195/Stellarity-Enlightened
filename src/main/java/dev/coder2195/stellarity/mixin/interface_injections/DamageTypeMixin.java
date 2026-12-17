package dev.coder2195.stellarity.mixin.interface_injections;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.Codec;
import dev.coder2195.stellarity.interface_injection.ExtDamageType;
import dev.coder2195.stellarity.util.CodecExtender;
import dev.coder2195.stellarity.util.DamageTypeInfo;
import net.minecraft.world.damagesource.DamageType;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DamageType.class)
public class DamageTypeMixin implements ExtDamageType {
	@Unique
	private @Nullable DamageTypeInfo damageTypeInfo;

	@Override
	public @Nullable DamageTypeInfo stellarity$getDamageTypeInfo() {
		return damageTypeInfo;
	}

	@Override
	public void stellarity$setDamageTypeInfo(@Nullable DamageTypeInfo damageTypeInfo) {
		this.damageTypeInfo = damageTypeInfo;
	}

	@ModifyExpressionValue(method = "<clinit>", at= @At(value = "INVOKE", target = "Lcom/mojang/serialization/codecs/RecordCodecBuilder;create(Ljava/util/function/Function;)Lcom/mojang/serialization/Codec;"))
	private static Codec<DamageType> modifyCodec(Codec<DamageType> original) {
		return CodecExtender.buildExtensionCodec(original, (instance, wrapper) -> instance.group(wrapper,
				DamageTypeInfo.CODEC.optionalFieldOf("stellarity:damage_type_info").forGetter(ExtDamageType::stellarity$getDamageTypeInfoOptional)
			).apply(instance, ExtDamageType::applyWithOptional),
			ExtDamageType::applyDefaults
		);
	}
}
