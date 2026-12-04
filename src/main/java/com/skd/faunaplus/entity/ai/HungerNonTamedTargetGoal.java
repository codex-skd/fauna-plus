/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity.ai;

import com.skd.faunaplus.entity.util.IHaveHunger;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.target.NonTameRandomTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;

public class HungerNonTamedTargetGoal<T extends LivingEntity, O extends TamableAnimal & IHaveHunger> extends NonTameRandomTargetGoal<T> {

    private final O hunger;

    public HungerNonTamedTargetGoal(O goalOwnerIn, Class<T> targetClassIn, boolean checkSight, TargetingConditions.Selector targetPredicate) {
        super(goalOwnerIn, targetClassIn, checkSight, targetPredicate);
        this.hunger = goalOwnerIn;
    }

    @Override
    public boolean canUse() {
        return super.canUse() && this.hunger.getEffectiveHunger() > 0 && (this.hunger.getEffectiveHunger() >= 100 || this.mob.getRandom().nextInt(100 - this.hunger.getEffectiveHunger()) == 0);
    }

}
