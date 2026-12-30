package com.example.headpataddon.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.example.headpataddon.HeadpatPayload;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class HeadpatAddonClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(HeadpatPayload.TYPE, (payload, context) -> {
            var entity = context.player().level().getEntity(payload.entityId());
            if (entity != null) {
                HeadpatAnimation.start(entity.getId(), entity.tickCount);
            }
        });

        KeyMapping headpatKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.headpataddon.headpat",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "key.categories.headpataddon"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (headpatKey.consumeClick()) {
                if (client.player != null
                        && client.crosshairPickEntity instanceof EntityMaid maid
                        && maid.isOwnedBy(client.player)) {
                    ClientPlayNetworking.send(new HeadpatPayload(maid.getId()));
                }
            }
        });
    }
}