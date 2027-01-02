/* Original Fauna Plus code. */
package com.skd.faunaplus.entity.util;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class FishVisuals {

    private final boolean latches;
    private float stranded, lastStranded, airborne, lastAirborne, latched, lastLatched;
    private boolean landed;
    private int biteTicks;

    public FishVisuals(boolean latches) {
        this.latches = latches;
    }

    public void tick(LivingEntity e) {
        if (!e.level().isClientSide()) {
            return;
        }
        lastStranded = stranded;
        lastAirborne = airborne;
        lastLatched = latched;
        boolean riding = latches && e.isPassenger();
        boolean out = !e.isInWater() && !riding;
        if (!out) {
            landed = false;
        } else if (!landed) {
            // A stranded fish keeps hopping, so once it has touched the ground it stays "stranded" until it is back in the water.
            landed = e.onGround() || e.isPassenger() || !e.level().noCollision(e, e.getBoundingBox().move(0D, -0.25D, 0D));
        }
        stranded = step(stranded, out && landed, 5F);
        airborne = step(airborne, out && !landed, 4F);
        latched = step(latched, riding, 6F);
        if (biteTicks > 0) {
            biteTicks--;
        }
    }

    private static float step(float v, boolean on, float ticks) {
        return Mth.clamp(v + (on ? 1F : -1F) / ticks, 0F, 1F);
    }

    public void swing(LivingEntity e) {
        if (e.level().isClientSide()) {
            biteTicks = 14;
        }
    }

    public float getStranded(float partial) {
        return Mth.lerp(partial, lastStranded, stranded);
    }

    public float getAirborne(float partial) {
        return Mth.lerp(partial, lastAirborne, airborne);
    }

    public float getLatched(float partial) {
        return Mth.lerp(partial, lastLatched, latched);
    }

    public float getBite(float partial) {
        return biteTicks > 0 ? Mth.clamp((14 - biteTicks + partial) / 14F, 0F, 1F) : 0F;
    }
}
