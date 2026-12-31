/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity.util.abstracts;

import com.skd.faunaplus.entity.util.IHaveHunger;
import com.skd.faunaplus.entity.util.IPeacefulAware;
import com.skd.faunaplus.init.ModTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public abstract class EntitySharkBase extends EntityWaterMobPathingWithSelectiveTypes implements Enemy, IHaveHunger<EntityWaterMobPathing>, IPeacefulAware {

    private int hunger = 0;

    public EntitySharkBase(EntityType<? extends EntitySharkBase> type, Level world) {
        super(type, world);
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        if(this.hasPassenger(passenger)) {
            BlockPos pos = this.blockPosition().relative(this.getDirection()).subtract(this.blockPosition());
            pos = pos.offset(pos.getX(), 0, pos.getZ());
            passenger.setPos(this.getX() + this.getDeltaMovement().x + pos.getX(), this.getY() - (this.getBbHeight() / 2) + this.getDeltaMovement().y, this.getZ() + this.getDeltaMovement().z + pos.getZ());
            if (passenger instanceof LivingEntity && (this.getTarget() == null || this.getTarget() != passenger)) {
                this.setTarget((LivingEntity) passenger);
            }
            if (this.level().isClientSide()) {
                this.onPassengerTurned(passenger);
            }
        }
    }

    public boolean isPeaceful() {
        return this.level().getDifficulty() == Difficulty.PEACEFUL;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return null;
    }

    // rideableUnderWater: riders stay mounted underwater by default (not in minecraft:dismounts_underwater)

    @Override
    public void setTarget(LivingEntity entitylivingbaseIn) {
        if(!this.isPeaceful()) {
            ModTriggers.fire(entitylivingbaseIn, "shark_targeted");
            super.setTarget(entitylivingbaseIn);
        }
    }

    @Override
    public int getHunger() {
        return hunger;
    }

    @Override
    public void setHunger(int hunger) {
        this.hunger = hunger;
    }

    @Override
    public void tick() {
        super.tick();
        if(this.tickCount % 20 == 0) {
            this.incrementHunger();
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        this.setInitialHunger();
        return super.finalizeSpawn(world, difficulty, reason, livingdata);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        this.writeHunger(output);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.readHunger(input);
    }
}
