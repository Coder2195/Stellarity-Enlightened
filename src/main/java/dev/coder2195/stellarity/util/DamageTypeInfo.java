package dev.coder2195.stellarity.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record DamageTypeInfo(float armorPiercingRatio, float magicPiercingRatio) {
	public static final Codec<DamageTypeInfo> CODEC = RecordCodecBuilder.create(i -> i.group(
		Codec.FLOAT.fieldOf("armor_piercing_ratio").forGetter(DamageTypeInfo::armorPiercingRatio),
		Codec.FLOAT.fieldOf("magic_piercing_ratio").forGetter(DamageTypeInfo::magicPiercingRatio)
	).apply(i, DamageTypeInfo::new));

	public static final StreamCodec<ByteBuf, DamageTypeInfo> STREAM_CODEC = StreamCodec.composite(
		ByteBufCodecs.FLOAT, DamageTypeInfo::armorPiercingRatio,
		ByteBufCodecs.FLOAT, DamageTypeInfo::magicPiercingRatio,
		DamageTypeInfo::new
	);
}
