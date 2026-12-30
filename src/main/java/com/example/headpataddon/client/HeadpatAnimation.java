package com.example.headpataddon.client;

import com.github.tartaricacid.touhoulittlemaid.api.animation.ICustomAnimation;
import com.github.tartaricacid.touhoulittlemaid.api.animation.IModelRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;

import java.util.HashMap;
import java.util.Map;

public class HeadpatAnimation implements ICustomAnimation<Mob> {
    private static final float LENGTH = 52; // ticks (2.6 seconds)
    private static final Map<Integer, Integer> STARTS = new HashMap<>();

    public static void start(int entityId, int tick) {
        STARTS.put(entityId, tick);
    }

    @Override
    public void setRotationAngles(Mob maid, HashMap<String, ? extends IModelRenderer> models,
                                  float limbSwing, float limbSwingAmount, float ageInTicks,
                                  float netHeadYaw, float headPitch) {
        Integer start = STARTS.get(maid.getId());
        IModelRenderer head = models.get("head");
        if (start == null || head == null) return;

        float t = ageInTicks - start;
        if (t < 0 || t > LENGTH) return;

        float fade = Math.min(1, Math.min(t / 5, (LENGTH - t) / 10));
        float tilt = 8 * fade;
        float shake = 7 * fade * Mth.sin(t * Mth.TWO_PI / 7);

        head.setRotateAngleX((headPitch + tilt) * Mth.DEG_TO_RAD);
        head.setRotateAngleY((netHeadYaw + shake) * Mth.DEG_TO_RAD);
    }
}
