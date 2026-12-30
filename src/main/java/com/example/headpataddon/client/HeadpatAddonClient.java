package com.example.headpataddon.client;

import com.example.headpataddon.HeadpatAddon;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HeadpatAddonClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(HeadpatAddon.MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Headpat Addon client initialized");
    }
}
