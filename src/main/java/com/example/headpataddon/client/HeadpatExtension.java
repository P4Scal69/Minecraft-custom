package com.example.headpataddon.client;

import com.github.tartaricacid.touhoulittlemaid.api.ILittleMaid;
import com.github.tartaricacid.touhoulittlemaid.client.animation.HardcodedAnimationManger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public class HeadpatExtension implements ILittleMaid {
    @Override
    @Environment(EnvType.CLIENT)
    public void addHardcodeAnimation(HardcodedAnimationManger manager) {
        manager.addMaidAnimation(new HeadpatAnimation());
    }
}
