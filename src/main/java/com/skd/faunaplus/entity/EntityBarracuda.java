/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import com.skd.faunaplus.entity.ai.HungerNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.ai.PeacefulNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.util.IHaveHunger;
import com.skd.faunaplus.entity.util.abstracts.EntityWaterMobPathing;
import com.skd.faunaplus.entity.util.abstracts.EntityWaterMobPathingBucketable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.EnumSet;

public class EntityBarracuda extends EntityWaterMobPathingBucketable implements IHaveHunger<EntityWaterMobPathing> {
    public static final EntityDataAccessor<Boolean> FROM_CONTAINER_DATA_KEY = SynchedEntityData.defineId(EntityBarracuda.class, EntityDataSerializers.BOOLEAN);


    private int hunger = 0;

    public EntityBarracuda(EntityType<? extends EntityBarracuda> entityType, Level world) {
        super(entityType, world);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new RushAttackGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 0.8D, false));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, WaterAnimal.class, 10.0F));
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(3, new RandomSwimmingGoal(this, 0.5D, 1));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return EntityBarracuda.this.level().getDifficulty() != Difficulty.PEACEFUL && super.canUse();
            }
        });
        this.targetSelector.addGoal(1, new HungerNearestAttackableTargetGoal<>(this, WaterAnimal.class, 100, true, true, (e, lvl) -> !(e instanceof Enemy) && !(e instanceof EntityBarracuda)));
        this.targetSelector.addGoal(1, new PeacefulNearestAttackableTargetGoal<>(this, Player.class, 100, true, true, (e, lvl) -> EntityBarracuda.isWearingShiny(e)));
    }

    public static boolean isWearingShiny(LivingEntity e) {
        if (e instanceof Player) {
            for (EquipmentSlot slot : new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET }) {
                ItemStack stack = e.getItemBySlot(slot);
                Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
                if (equippable != null && equippable.assetId().isPresent()) {
                    ResourceKey<EquipmentAsset> asset = equippable.assetId().get();
                    if (asset == EquipmentAssets.CHAINMAIL || asset == EquipmentAssets.DIAMOND || asset == EquipmentAssets.GOLD || asset == EquipmentAssets.IRON) {
                        return true;
                    }
                }
            }
            return false;
        } else {
            return true;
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
    public void aiStep() {
        if (!this.isInWater() && this.onGround() && this.verticalCollision) {
            this.setDeltaMovement(this.getDeltaMovement().add((this.random.nextFloat() * 2.0F - 1.0F) * 0.05F, 0.4F, (this.random.nextFloat() * 2.0F - 1.0F) * 0.05F));
            this.setOnGround(false);
            this.needsSync = true;
            this.playSound(this.getFlopSound(), this.getSoundVolume(), this.getVoicePitch());
        }
        super.aiStep();
    }

    protected SoundEvent getFlopSound() {
        return SoundEvents.COD_FLOP;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (player != this.getTarget()) {
            return super.mobInteract(player, hand);
        } else {
            return InteractionResult.PASS;
        }
    }

    @Override
    public EntityTypeContainer<? extends EntityBarracuda> getContainer() {
        return ModEntities.BARRACUDA;
    }

    @Override
    public EntityTypeContainerContainable<?, ?> getContainableContainer() {
        return ModEntities.BARRACUDA;
    }

    public static class RushAttackGoal extends Goal {

        protected EntityBarracuda e;
        protected boolean done = false;

        public RushAttackGoal(EntityBarracuda e) {
            this.e = e;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return this.canContinueToUse() && e.position().distanceTo(e.getTarget().position()) >= 8D;
        }

        @Override
        public boolean canContinueToUse() {
            return !done && e.getTarget() != null && e.getTarget().isAlive() && EntityBarracuda.isWearingShiny(e);
        }

        @Override
        public void start() {
            e.getNavigation().moveTo(e.getTarget(), 10D);
        }

        @Override
        public void stop() {
            done = false;
        }

        @Override
        public void tick() {
            if (e.getTarget() == null) {
                return;
            }
            e.getNavigation().moveTo(e.getTarget(), 10D);
            e.setDeltaMovement(e.getDeltaMovement().add(0, -0.005D, 0));
            if (e.position().distanceTo(e.getTarget().position()) < 1.5D) {
                done = true;
                e.getTarget().hurt(e.damageSources().mobAttack(e), 5F);
            }
            if (e.level() instanceof ServerLevel world) {
                world.sendParticles(ParticleTypes.BUBBLE, e.getX(), e.getY() + 0.5D, e.getZ(), 5, 0.25D, 0.5D, 0.25D, 0D);
            }
        }

    }
}
