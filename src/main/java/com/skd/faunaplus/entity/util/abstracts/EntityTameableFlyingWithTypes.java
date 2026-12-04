/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity.util.abstracts;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public abstract class EntityTameableFlyingWithTypes extends EntityTameableWithTypes {

    protected static final EntityDataAccessor<Boolean> FLYING = SynchedEntityData.defineId(EntityTameableFlyingWithTypes.class, EntityDataSerializers.BOOLEAN);
    private final GroundPathNavigation walkNav;
    private FlyingPathNavigation flyNav;
    private final MoveControl moveCtrlGrnd;

    public EntityTameableFlyingWithTypes(EntityType<? extends EntityTameableFlyingWithTypes> type, Level worldIn) {
        super(type, worldIn);
        this.walkNav = new GroundPathNavigation(this, worldIn);
        walkNav.setCanFloat(false);
        this.moveCtrlGrnd = new MoveControl(this);
    }

    protected abstract MoveControl getFlightMoveController();

    @Override
    protected PathNavigation createNavigation(Level worldIn) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, worldIn);
        nav.setCanOpenDoors(false);
        nav.setCanFloat(false);
        nav.getNodeEvaluator().setCanPassDoors(true);
        this.flyNav = nav;
        return nav;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(FLYING, false);
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    @Override
    protected void doPush(Entity entityIn) {
        if(!this.getFlying()) {
            super.doPush(entityIn);
        }
    }

    @Override
    protected void pushEntities() {
        if(!this.getFlying()) {
            super.pushEntities();
        }
    }

    @Override
    public boolean causeFallDamage(double fallDistance, float damageModifier, DamageSource damageSource) {
        if(!this.getFlying()) {
            return super.causeFallDamage(fallDistance, damageModifier, damageSource);
        }
        return false;
    }

    @Override
    protected void checkFallDamage(double y, boolean onGroundIn, BlockState state, BlockPos pos) {
        if(!this.getFlying()) {
            super.checkFallDamage(y, onGroundIn, state, pos);
        }
    }

    public boolean getFlying() {
        return this.entityData.get(FLYING);
    }

    public void setFlying(boolean isFlying) {
        this.entityData.set(FLYING, isFlying);
        if(isFlying) {
            this.navigation = flyNav;
            this.moveControl = getFlightMoveController();
            if(level().isEmptyBlock(this.blockPosition().above())) {
                this.setPos(this.getX(), this.getY() + 1, this.getZ());
            }
        } else {
            this.navigation = walkNav;
            this.moveControl = moveCtrlGrnd;
        }
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putBoolean("IsFlying", this.entityData.get(FLYING));
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.entityData.set(FLYING, input.getBooleanOr("IsFlying", false));
    }

    @Override
    public boolean isIgnoringBlockTriggers() {
        return !this.getFlying();
    }
}
