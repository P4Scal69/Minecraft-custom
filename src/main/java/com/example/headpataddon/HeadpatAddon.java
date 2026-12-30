package com.example.headpataddon;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.UUID;

public class HeadpatAddon implements ModInitializer {
    public static final String MOD_ID = "headpataddon";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final HashMap<UUID, Long> LAST_PAT = new HashMap<>();

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playC2S().register(HeadpatPayload.TYPE, HeadpatPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(HeadpatPayload.TYPE, HeadpatPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(HeadpatPayload.TYPE, (payload, context) -> {
            var player = context.player();
            ServerLevel level = player.serverLevel();

            if (level.getEntity(payload.entityId()) instanceof EntityMaid maid
                    && maid.isAlive()
                    && maid.isOwnedBy(player)
                    && player.distanceToSqr(maid) <= 25) {
                long now = level.getGameTime();
                Long last = LAST_PAT.get(maid.getUUID());
                if (last != null && now >= last && now - last < 52) return;
                LAST_PAT.put(maid.getUUID(), now);

                for (var viewer : PlayerLookup.tracking(maid)) {
                    ServerPlayNetworking.send(viewer, payload);
                }

                level.sendParticles(ParticleTypes.HEART,
                        maid.getX(), maid.getY() + maid.getBbHeight() + 0.2, maid.getZ(),
                        5, 0.3, 0.2, 0.3, 0);
                level.playSound(null, maid.blockPosition(),
                        SoundEvents.CAT_PURR, SoundSource.NEUTRAL, 1.0f, 1.3f);
            }
        });

        LOGGER.info("Headpat Addon initialized");
    }
}
