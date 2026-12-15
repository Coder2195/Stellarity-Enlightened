package dev.coder2195.stellarity.networking;

import dev.coder2195.stellarity.Stellarity;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.phys.Vec3;

public record ClientboundStarlessScytheSweepPayload(Vec3 position, float rotation) implements CustomPacketPayload {
	public static final Type<ClientboundStarlessScytheSweepPayload> TYPE = new Type<>(Stellarity.id("starless_scythe_sweep"));
	public static final StreamCodec<ByteBuf, ClientboundStarlessScytheSweepPayload> STREAM_CODEC = StreamCodec.composite(
		Vec3.STREAM_CODEC, ClientboundStarlessScytheSweepPayload::position,
		ByteBufCodecs.FLOAT, ClientboundStarlessScytheSweepPayload::rotation,
		ClientboundStarlessScytheSweepPayload::new
	);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
