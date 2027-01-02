/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity.util.abstracts;

import com.skd.faunaplus.entity.ai.PeacefulNearestAttackableTargetGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.goal.BreathAirGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.TryFindWaterGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import com.skd.faunaplus.entity.ai.HybridMoveController;
import com.skd.faunaplus.entity.ai.HybridPathNavigator;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;

public abstract class EntityCrocidilian extends EntityAnimalWithTypes implements Enemy {

    private float swimAmount;
    private float lastSwimAmount;
    private int biteTicks;

    public EntityCrocidilian(EntityType<? extends EntityCrocidilian> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new HybridMoveController(this);
        this.setPathfindingMalus(PathType.WALKABLE, 1.5F);
        this.setPathfindingMalus(PathType.WATER, 1.5F);
        this.setPathfindingMalus(PathType.WATER_BORDER, 1F);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.lastSwimAmount = this.swimAmount;
            this.swimAmount = Mth.clamp(this.swimAmount + (this.isInWater() && !this.onGround() ? 1F : -1F) / 10F, 0F, 1F);
            if (this.biteTicks > 0) {
                this.biteTicks--;
            }
        }
    }

    public float getSwimAmount(float partial) {
        return Mth.lerp(Mth.clamp(partial, 0F, 1F), this.lastSwimAmount, this.swimAmount);
    }

    @Override
    public void swing(InteractionHand hand, boolean updateSelf) {
        super.swing(hand, updateSelf);
        if (this.level().isClientSide()) {
            this.biteTicks = 14;
        }
    }

    public float getBiteProgress(float partial) {
        return this.biteTicks > 0 ? Mth.clamp((14 - this.biteTicks + partial) / 14F, 0F, 1F) : 0F;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new BreathAirGoal(this));
        this.goalSelector.addGoal(0, new TryFindWaterGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1D, true));
        this.goalSelector.addGoal(3, new RandomSwimmingGoal(this, 1.0D, 10));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return !EntityCrocidilian.this.isPeaceful() && super.canUse();
            }
        });
        this.targetSelector.addGoal(1, new PeacefulNearestAttackableTargetGoal<>(this, Player.class, 15, false, false, e -> !e.isPassenger()));
    }

    public boolean isPeaceful() {
        return this.level().getDifficulty() == Difficulty.PEACEFUL;
    }

    @Override
    protected PathNavigation createNavigation(Level worldIn) {
        return new HybridPathNavigator<>(this, worldIn, e -> e.getTarget() == null || (e.getTarget().isInWater() && this.isInWater()) || (!e.getTarget().isInWater() && this.isInWater()));
    }

    @Override
    public void travel(Vec3 moveVec) {
        if(this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(0.1F, moveVec);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            if(this.getTarget() == null) {
                this.setDeltaMovement(this.getDeltaMovement().add(0.0D, -0.005D, 0.0D));
            }
        } else {
            super.travel(moveVec);
        }
    }

    @Override
    public boolean canBeLeashed() {
        return false;
    }

    @Override
    public int getMaxAirSupply() {
        return 4800;
    }

    @Override
    protected int increaseAirSupply(int currentAir) {
        return this.getMaxAirSupply();
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel world, AgeableMob ageable) {
        return null;
    }

    @Override
    protected EntityAnimalWithTypes getBaseChild() {
        return null;
    }

}
