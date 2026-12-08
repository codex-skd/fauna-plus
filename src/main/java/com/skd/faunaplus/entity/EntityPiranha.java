/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.ai.HungerNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.ai.PeacefulNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.util.IHaveHunger;
import com.skd.faunaplus.entity.util.abstracts.EntityWaterMobPathing;
import com.skd.faunaplus.entity.util.abstracts.EntityWaterMobPathingBucketable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.function.Predicate;

public class EntityPiranha extends EntityWaterMobPathingBucketable implements IHaveHunger<EntityWaterMobPathing> {
    public static final EntityDataAccessor<Boolean> FROM_CONTAINER_DATA_KEY = SynchedEntityData.defineId(EntityPiranha.class, EntityDataSerializers.BOOLEAN);


    public final DamageSource PIRANHA_DAMAGE = new DamageSource(this.level().registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "piranha"))), this);
    private int hunger;

    public EntityPiranha(EntityType<? extends EntityPiranha> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new MeleeAttackGoal(this, 1D, true));
        this.goalSelector.addGoal(1, new RandomSwimmingGoal(this, 1D, 1));
        Predicate<LivingEntity> eP = e -> e.getHealth() < e.getMaxHealth();
        this.targetSelector.addGoal(0, new HungerNearestAttackableTargetGoal<>(this, LivingEntity.class, 0, true, false, (e, lvl) -> eP.test(e) && !(e instanceof EntityPiranha) && !(e instanceof Skeleton) && !(e instanceof SkeletonHorse) && !(e instanceof Player)));
        this.targetSelector.addGoal(1, new PeacefulNearestAttackableTargetGoal<>(this, Player.class, 10, true, false, (e, lvl) -> !e.isPassenger()));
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
        if (this.tickCount % 20 == 0) {
            this.incrementHunger();
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        this.setInitialHunger();
        return super.finalizeSpawn(world, difficulty, reason, livingdata);
    }

    @Override
    public void addAdditionalSaveData(ValueOutput compound) {
        super.addAdditionalSaveData(compound);
        this.writeHunger(compound);
    }

    @Override
    public void readAdditionalSaveData(ValueInput compound) {
        super.readAdditionalSaveData(compound);
        this.readHunger(compound);
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity entityIn) {
        if (super.doHurtTarget(level, entityIn)) {
            if (entityIn instanceof Player player) {
                if (!player.isAlive()) {
                    Skeleton skele = EntityTypes.SKELETON.create(player.level(), EntitySpawnReason.MOB_SUMMONED);
                    if (skele != null) {
                        skele.setCustomName(player.getName());
                        skele.setCustomNameVisible(true);
                        skele.snapTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), player.getXRot());
                        player.level().addFreshEntity(skele);
                    }
                }
            } else if (entityIn instanceof Horse && !entityIn.isAlive() && entityIn.level() instanceof ServerLevel serverLevel) {
                SkeletonHorse skele = EntityTypes.SKELETON_HORSE.create(entityIn.level(), EntitySpawnReason.MOB_SUMMONED);
                if (skele != null) {
                    skele.snapTo(entityIn.getX(), entityIn.getY(), entityIn.getZ(), entityIn.getYRot(), entityIn.getXRot());
                    skele.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(entityIn.blockPosition()), EntitySpawnReason.MOB_SUMMONED, null);
                    skele.setInvulnerableTime(60);
                    skele.setPersistenceRequired();
                    skele.setTamed(true);
                    skele.setAge(0);
                    if (entityIn.hasCustomName()) {
                        skele.setCustomName(entityIn.getCustomName());
                    }
                    skele.setAge(((Horse) entityIn).getAge());
                    skele.setCustomNameVisible(entityIn.isCustomNameVisible());
                    entityIn.level().addFreshEntity(skele);
                }
            }
            return true;
        }
        return false;
    }

    @Override
    protected SoundEvent getSwimSound() {
        return SoundEvents.FISH_SWIM;
    }

    @Override
    public void aiStep() {
        if (!this.isInWater() && this.onGround() && this.verticalCollision) {
            this.setDeltaMovement(this.getDeltaMovement().add((this.random.nextFloat() * 2.0F - 1.0F) * 0.05F, 0.4F, (this.random.nextFloat() * 2.0F - 1.0F) * 0.05F));
            this.setOnGround(false);
            this.needsSync = true;
            this.playSound(SoundEvents.COD_FLOP, this.getSoundVolume(), this.getVoicePitch());
        }

        super.aiStep();
    }

    @Override
    public EntityTypeContainer<? extends EntityPiranha> getContainer() {
        return ModEntities.PIRANHA;
    }

    @Override
    public EntityTypeContainerContainable<?, ?> getContainableContainer() {
        return ModEntities.PIRANHA;
    }

}
