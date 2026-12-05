/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import com.skd.faunaplus.entity.util.abstracts.EntityEelBase;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.level.Level;

public class EntitySaltwaterEel extends EntityEelBase {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntitySaltwaterEel.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<Boolean> FROM_CONTAINER_DATA_KEY = SynchedEntityData.defineId(EntitySaltwaterEel.class, EntityDataSerializers.BOOLEAN);


    /* Client Animation Fields */
    public float lastBodyRotation = 0;
    public float body01 = 0;
    public float body02 = 0;
    public float body03 = 0;
    public float body04 = 0;
    public float body05 = 0;
    public float body06 = 0;
    /* Server Logic Fields */
    protected boolean isTargetForFood = false;

    public EntitySaltwaterEel(EntityType<? extends EntitySaltwaterEel> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return EntitySaltwaterEel.this.level().getDifficulty() != Difficulty.PEACEFUL && super.canUse();
            }
        });
    }

    @Override
    public void setTarget(LivingEntity entity) {
        if (entity != null && (this.getTarget() == null || this.getTarget() != entity)) {
            isTargetForFood = isHoldingFood(entity);
        }
        super.setTarget(entity);
    }

    @Override
    protected boolean shouldCheckTarget() {
        return isTargetForFood;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.TROPICAL_FISH_FLOP;
    }

    @Override
    public EntityTypeContainer<EntitySaltwaterEel> getContainer() {
        return ModEntities.EEL_SALTWATER;
    }

    @Override
    public EntityTypeContainerContainable<?, ?> getContainableContainer() {
        return ModEntities.EEL_SALTWATER;
    }

}
