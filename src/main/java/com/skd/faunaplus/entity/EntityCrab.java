/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.entity.util.EntityUtil;
import com.skd.faunaplus.entity.util.abstracts.EntityCrabLikeBase;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

public class EntityCrab extends EntityCrabLikeBase {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntityCrab.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<Boolean> FROM_CONTAINER_DATA_KEY = SynchedEntityData.defineId(EntityCrab.class, EntityDataSerializers.BOOLEAN);


    protected static final EntityDataAccessor<Integer> CRAB_RAVE = SynchedEntityData.defineId(EntityCrab.class, EntityDataSerializers.INT);
    private int raveTicks = 0;

    public EntityCrab(EntityType<? extends EntityCrab> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new MeleeAttackGoal(this, 0.9D, true) {
            @Override
            public boolean canUse() {
                return EntityCrab.this.level().getDifficulty() != Difficulty.PEACEFUL && super.canUse() && this.mob.getHealth() > this.mob.getMaxHealth() / 2F;
            }

            @Override
            public boolean canContinueToUse() {
                return EntityCrab.this.level().getDifficulty() != Difficulty.PEACEFUL && super.canContinueToUse() && this.mob.getHealth() > this.mob.getMaxHealth() / 2F;
            }
        });
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 20F, 0.8F, 1.0F));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.3D));
        this.targetSelector.addGoal(1, new AIHurtByTarget());
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(CRAB_RAVE, 0);
    }

    public int getIsCrabRave() {
        return this.entityData.get(CRAB_RAVE);
    }

    private void setCrabRave(int in) {
        this.entityData.set(CRAB_RAVE, in);
    }

    @Override
    public boolean removeWhenFarAway(double arg) {
        return this.getIsCrabRave() == 0 && super.removeWhenFarAway(arg);
    }

    public void crabRave() {
        this.setCrabRave(this.getRandom().nextInt(3) + 1);
        this.setTarget(null);
        this.navigation.stop();
        this.raveTicks = 2840; // 2:20 in ticks
    }

    public void unCrabRave() {
        this.setCrabRave(0);
        this.raveTicks = 0;
    }

    @Override
    public void tick() {
        super.tick();
        if(!this.level().isClientSide()) {
            if (this.raveTicks > 0) {
                this.raveTicks--;
            } else if (this.getIsCrabRave() > 0) {
                this.unCrabRave();
            }
        }
    }

    @Override
    public boolean isNoAi() {
        return this.getIsCrabRave() != 0;
    }

    @Override
    protected EntityCrab getBaseChild() {
        return getContainer().getEntityType().create(this.level(), EntitySpawnReason.BREEDING);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        return EntityUtil.childChance(this, reason, super.finalizeSpawn(world, difficulty, reason, livingdata), 0.25F);
    }

    @Override
    protected float getWaterSlowDown() {
        return 0F;
    }

    class AIHurtByTarget extends HurtByTargetGoal {
        public AIHurtByTarget() {
            super(EntityCrab.this);
        }

        @Override
        public void start() {
            super.start();

            if(EntityCrab.this.isBaby()) {
                this.alertOthers();
                this.stop();
            }
        }

        @Override
        protected void alertOther(Mob mob, LivingEntity living) {
            if (mob instanceof EntityCrab && !mob.isBaby()) {
                super.alertOther(mob, living);
            }
        }
    }

    @Override
    public EntityTypeContainer<EntityCrab> getContainer() {
        return ModEntities.CRAB;
    }

    @Override
    public EntityTypeContainerContainable<?, ?> getContainableContainer() {
        return ModEntities.CRAB;
    }
}
