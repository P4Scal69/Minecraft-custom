package com.example.headpataddon;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record HeadpatPayload(int entityId) implements CustomPacketPayload {
    public static final Type<HeadpatPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath("headpataddon", "headpat"));

    public static final StreamCodec<ByteBuf, HeadpatPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, HeadpatPayload::entityId, HeadpatPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
