/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.abstracts;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public final class AnimMath {

    private AnimMath() {
    }

    public static float clamp01(float v) {
        return Math.max(0F, Math.min(1F, v));
    }

    public static float smooth(float v) {
        v = clamp01(v);
        return v * v * (3F - 2F * v);
    }

    /** 0..1 bump around `at` ticks of every period. */
    public static float pulse(float age, float period, float at, float width) {
        return smooth(1F - Math.abs(Mth.positiveModulo(age, period) - at) / width);
    }

    /** Per-individual offset in ticks. */
    public static float seed(Entity e) {
        return Math.floorMod(e.getUUID().hashCode(), 1000);
    }
}
