package com.example.headpataddon;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HeadpatAddon implements net.fabricmc.api.ModInitializer {
    public static final String MOD_ID = "headpataddon";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Headpat Addon initialized");
    }
}
