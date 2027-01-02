/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.util.abstracts.EntityAnimalWithTypes;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Set;

public class EntityBobbitWorm extends EntityAnimalWithTypes {

    public static final TagKey<Block> BOBBIT_BURROWABLE = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "bobbit_burrowable"));
    protected static final EntityDataAccessor<Integer> ATTACK_STATE = SynchedEntityData.defineId(EntityBobbitWorm.class, EntityDataSerializers.INT);
    private float lastAttack = 0;
    private float lastGrab = 0;
    private Vec3 targetPosition;
    private float buriedAmount;
    private float lastBuriedAmount;
    private float heldAmount;
    private float lastHeldAmount;

    public EntityBobbitWorm(EntityType<? extends EntityBobbitWorm> entityType, Level worldIn) {
        super(entityType, worldIn);
        this.setPathfindingMalus(PathType.WATER, 10F);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new LookAtPlayerGoal(this, LivingEntity.class, 10.0F));
        Set<Class<? extends LivingEntity>> blackList = new HashSet<>();
        blackList.add(Skeleton.class);
        blackList.add(EnderMan.class);
        blackList.add(EntityJellyfish.class);
        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 0, true, true, e -> e.getBbWidth() < 3 && !(e instanceof Enemy) && !(e instanceof EntityBobbitWorm) && !(e.level().getDifficulty() == Difficulty.PEACEFUL && e instanceof Player) && !blackList.contains(e.getClass())));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ATTACK_STATE, 0);
    }

    public int getAttackState() {
        return this.entityData.get(ATTACK_STATE);
    }

    public void setAttackState(int state) {
        this.entityData.set(ATTACK_STATE, state);
    }

    @Override
    public boolean doHurtTarget(Entity entityIn) {
        return entityIn.hurt(this.damageSources().mobAttack(this), (float) this.getAttribute(Attributes.ATTACK_DAMAGE).getValue());
    }

    protected Vec3 getNewTargetPosition() {
        Vec3 pos = DefaultRandomPos.getPos(this, 20, 5);
        if(pos != null) {
            if(isGoodBurrowingPosition(BlockPos.containing(pos))) {
                return pos;
            }
        }
        if(this.level().getBlockState(this.blockPosition().below()).getBlock() == Blocks.WATER) {
            return new Vec3(this.getX(), this.getY() - 1, this.getZ());
        }
        return null;
    }

    public boolean isGoodBurrowingPosition(BlockPos pos) {
        BlockState below = this.level().getBlockState(pos.below());
        BlockState here = this.level().getBlockState(pos);
        if(here.getBlock() == Blocks.MUD) {
            below = here;
            here = this.level().getBlockState(pos.above());
        }
        return below.is(BOBBIT_BURROWABLE) && here.isPathfindable(PathComputationType.WATER) && here.getFluidState().is(FluidTags.WATER);
    }

    @Override
    protected PathNavigation createNavigation(Level worldIn) {
        return new WaterBoundPathNavigation(this, worldIn);
    }

    @Override
    public void travel(Vec3 vec) {
        this.move(MoverType.SELF, this.getDeltaMovement());
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        if(this.hasPassenger(passenger)) {
            moveFunction.accept(passenger, this.getX(), this.getY() - (this.getBbHeight() / 2), this.getZ());
        }
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return null;
    }

    // rideableUnderWater: riders stay mounted underwater by default (not in minecraft:dismounts_underwater)

    @Override
    public void tick() {
        super.tick();
        if(!this.isInWater()) {
            this.setDeltaMovement(this.getDeltaMovement().x() * 0.2F, this.getDeltaMovement().y(), this.getDeltaMovement().z() * 0.2F);
            if(!this.isNoGravity()) {
                this.setDeltaMovement(this.getDeltaMovement().x(), this.getDeltaMovement().y() - 0.08D, this.getDeltaMovement().z());
            }
            this.setDeltaMovement(this.getDeltaMovement().x(), this.getDeltaMovement().y() * 0.9800000190734863D, this.getDeltaMovement().z());
        } else if(!this.level().isClientSide) {
            if(this.targetPosition != null) {
                this.setDeltaMovement((this.targetPosition.x - this.getX()) * 0.05F, (this.targetPosition.y - this.getY()) * 0.05F, (this.targetPosition.z - this.getZ()) * 0.05F);
            }
            if(targetPosition != null && this.targetPosition.distanceToSqr(this.position()) < 1) {
                this.setDeltaMovement(this.getDeltaMovement().x() * 0.2F, this.getDeltaMovement().y(), this.getDeltaMovement().z() * 0.2F);
            }
        }
        if(this.level().isClientSide) { // shut up client stop MOVING you stupid idiot
            this.setDeltaMovement(this.getDeltaMovement().x() * 0.2F, this.getDeltaMovement().y() * 0.2F, this.getDeltaMovement().z() * 0.2F);
        }
        boolean goodPos = this.isGoodBurrowingPosition(this.blockPosition());
        if(this.targetPosition == null && !goodPos) {
            Vec3 pos = this.getNewTargetPosition();
            if(pos != null) {
                this.targetPosition = pos;
            }
        }
        if(targetPosition != null && this.targetPosition.distanceToSqr(this.position()) < 1 && !goodPos) {
            this.targetPosition = null;
        }
        if(this.getAttackState() > 0) {
            this.setAttackState(this.getAttackState() - 1);
        }
        if(!this.level().isClientSide && this.getTarget() != null && this.getTarget().isAlive() && this.isAlive()) {
            if(this.getPassengers().contains(this.getTarget())) {
                float time = 30F;
                if(this.lastAttack + (time - 20) < this.tickCount) {
                    this.setAttackState(20);
                }
                if(this.lastAttack + time < this.tickCount) {
                    this.doHurtTarget(this.getTarget());
                    this.lastAttack = this.tickCount;
                }
            } else if(lastGrab + 60F < this.tickCount && this.distanceToSqr(this.getTarget()) < 5) {
                if(!this.getTarget().isInvulnerable() && this.getTarget().getBbWidth() < 2.5 && this.getTarget().getBbHeight() < 2.5) {
                    this.getTarget().startRiding(this, false);
                } else if(!this.getTarget().isInvulnerable()) {
                    this.doHurtTarget(this.getTarget());
                }
                lastGrab = this.tickCount;
            }
        }
        if (this.level().isClientSide) {
            this.lastBuriedAmount = this.buriedAmount;
            boolean burying = this.distanceToSqr(this.xo, this.yo, this.zo) < 0.0004D && this.isGoodBurrowingPosition(this.blockPosition());
            this.buriedAmount = Mth.clamp(this.buriedAmount + (burying ? 1F / 20F : -1F / 20F), 0F, 1F);
            this.lastHeldAmount = this.heldAmount;
            boolean holding = !this.getPassengers().isEmpty();
            this.heldAmount = Mth.clamp(this.heldAmount + (holding ? 1F / 4F : -1F / 8F), 0F, 1F);
        }
    }

    public float getBuriedAmount(float partial) {
        return Mth.lerp(Mth.clamp(partial, 0F, 1F), this.lastBuriedAmount, this.buriedAmount);
    }

    public float getHeldAmount(float partial) {
        return Mth.lerp(Mth.clamp(partial, 0F, 1F), this.lastHeldAmount, this.heldAmount);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void pushEntities() {
    }

    // Breathing underwater: entity type tag minecraft:can_breathe_under_water (canBreatheUnderwater is tag-driven in 1.21.1)

    // MobType.WATER: entity type tag minecraft:aquatic

    @Override
    public boolean checkSpawnObstruction(LevelReader worldIn) {
        return worldIn.isUnobstructed(this);
    }

    @Override
    public int getAmbientSoundInterval() {
        return 120;
    }

    @Override
    protected int getBaseExperienceReward() {
        return 1 + this.level().random.nextInt(3);
    }

    protected void updateAir(int air) {
        if(this.isAlive() && !this.isInWaterOrBubble()) {
            this.setAirSupply(air - 1);
            if(this.getAirSupply() == -20) {
                this.setAirSupply(0);
                this.hurt(this.damageSources().drown(), 2.0F);
            }
        } else {
            this.setAirSupply(300);
        }

    }

    @Override
    public void baseTick() {
        int i = this.getAirSupply();
        super.baseTick();
        this.updateAir(i);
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
    public EntityTypeContainer<EntityBobbitWorm> getContainer() {
        return ModEntities.BOBBIT_WORM;
    }

    @Override
    protected EntityBobbitWorm getBaseChild() {
        return null;
    }

}
