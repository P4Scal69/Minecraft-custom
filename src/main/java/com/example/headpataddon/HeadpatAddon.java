package com.example.headpataddon;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HeadpatAddon implements ModInitializer {
    public static final String MOD_ID = "headpataddon";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playC2S().register(HeadpatPayload.TYPE, HeadpatPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(HeadpatPayload.TYPE, (payload, context) -> {
            var player = context.player();
            ServerLevel level = player.serverLevel();

            if (level.getEntity(payload.entityId()) instanceof EntityMaid maid
                    && maid.isAlive()
                    && maid.isOwnedBy(player)
                    && player.distanceToSqr(maid) <= 25) {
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
