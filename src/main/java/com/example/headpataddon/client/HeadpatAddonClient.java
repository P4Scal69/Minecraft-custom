package com.example.headpataddon.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class HeadpatAddonClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMapping headpatKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.headpataddon.headpat",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "key.categories.headpataddon"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (headpatKey.consumeClick()) {
                if (client.player != null) {
                    client.player.displayClientMessage(
                            Component.literal("Headpat key pressed!"), true);
                }
            }
        });
    }
}