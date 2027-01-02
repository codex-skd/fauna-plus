/* Original Fauna Plus code. */
package com.skd.faunaplus.entity.util;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;

public final class PoseBlend {

    private float value, last;

    public void tick(Mob mob, boolean on, float ticks) {
        if (!mob.level().isClientSide()) {
            return;
        }
        last = value;
        value = Mth.clamp(value + (on ? 1F : -1F) / ticks, 0F, 1F);
    }

    public float get(float partial) {
        float v = Mth.lerp(partial, last, value);
        return v * v * (3F - 2F * v);
    }
}
