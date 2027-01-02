/* Original Fauna Plus code. */
package com.skd.faunaplus.entity.util;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;

public final class ChargeVisuals {

    private float charge, lastCharge;
    private int blowTicks;

    public void tick(Mob mob) {
        if (!mob.level().isClientSide()) {
            return;
        }
        lastCharge = charge;
        charge = Mth.clamp(charge + (mob.isAggressive() ? 1F : -1F) / 8F, 0F, 1F);
        if (blowTicks > 0) {
            blowTicks--;
        }
    }

    public void swing(Mob mob) {
        if (mob.level().isClientSide()) {
            blowTicks = 12;
        }
    }

    public float getCharge(float partial) {
        float v = Mth.lerp(partial, lastCharge, charge);
        return v * v * (3F - 2F * v);
    }

    public float getBlow(float partial) {
        return blowTicks > 0 ? Mth.clamp((12 - blowTicks + partial) / 12F, 0F, 1F) : 0F;
    }
}
