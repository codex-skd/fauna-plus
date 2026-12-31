/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.ai.EntityAIEatBerries;
import com.skd.faunaplus.entity.ai.HungerNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.util.IHaveHunger;
import com.skd.faunaplus.entity.util.abstracts.EntityAnimalEatsGrassWithTypes;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.interfaces.IVariantTypes;
import com.skd.faunaplus.imdlib.entity.util.variant.EntityVariant;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

public class EntityBearNeutral extends EntityAnimalEatsGrassWithTypes implements IHaveHunger<EntityBearNeutral> {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntityBearNeutral.class, EntityDataSerializers.STRING);


    private int hunger;
    private int warningSoundTicks;
    private boolean standingState = false;
    private float clientSideStandAnimationO = 0.0F;
    private float clientSideStandAnimation = 0.0F;
    private float clientSideStandTarget = 0.0F;

    public EntityBearNeutral(EntityType<? extends EntityBearNeutral> entityType, Level worldIn) {
        super(entityType, worldIn, 6);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BearMeleeAttackGoal());
        this.goalSelector.addGoal(2, new BreedGoal(this, 1D));
        this.goalSelector.addGoal(2, new FollowParentGoal(this, 1.25D));
        this.goalSelector.addGoal(2, new EntityAIEatBerries(this, 1.0D, 12, 2));
        this.targetSelector.addGoal(1, new BearHurtByTargetGoal());
        this.targetSelector.addGoal(2, new AttackPlayerGoal());
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 0.5D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.targetSelector.addGoal(3, new HungerNearestAttackableTargetGoal<>(this, Chicken.class, true));
        this.targetSelector.addGoal(4, new HungerNearestAttackableTargetGoal<>(this, Rabbit.class, true));
        this.targetSelector.addGoal(5, new HungerNearestAttackableTargetGoal<>(this, EntityPheasant.class, 90, true, true, (e, level) -> true));
        this.targetSelector.addGoal(4, new HungerNearestAttackableTargetGoal<>(this, Fox.class, 90, true, true, (e, level) -> true));
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.getItem() == Items.SALMON || stack.getItem() == Items.COOKED_SALMON || stack.getItem() == Items.HONEYCOMB;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        this.setInitialHunger();
        if(livingdata instanceof IVariantTypes.AgeableTypeData) {
            this.setAge(-24000);
            this.setType(((IVariantTypes.AgeableTypeData) livingdata).typeData);
        } else {
            livingdata = this.initAgeableData(world, reason, null);
        }
        return livingdata;
    }

    @Override
    public IVariant getRandomType() {
        return this.getContainer().getVariantForName(this.getRandom().nextFloat() <= 0.125F ? "kermode" : "black")
                .orElseGet(() -> this.getContainer().getVariants().get(this.getRandom().nextInt(this.getContainer().getVariantMax())));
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

    @Override
    public int getHunger() {
        return this.hunger;
    }

    @Override
    public void setHunger(int hunger) {
        this.hunger = hunger;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isBaby() ? SoundEvents.POLAR_BEAR_AMBIENT_BABY : SoundEvents.POLAR_BEAR_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
        return SoundEvents.POLAR_BEAR_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.POLAR_BEAR_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState blockIn) {
        this.playSound(SoundEvents.POLAR_BEAR_STEP, 0.15F, 1.0F);
    }

    protected void playWarningSound() {
        if(this.warningSoundTicks <= 0) {
            this.playSound(SoundEvents.POLAR_BEAR_WARNING, 1.0F, 1.0F);
            this.warningSoundTicks = 40;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if(this.level().isClientSide()) {
            this.clientSideStandAnimationO = this.clientSideStandAnimation;
            if(this.clientSideStandAnimation < this.clientSideStandTarget) {
                this.clientSideStandAnimation = Math.min(this.clientSideStandAnimation + 1.0F, this.clientSideStandTarget);
            } else if(this.clientSideStandAnimation > this.clientSideStandTarget) {
                this.clientSideStandAnimation = Math.max(this.clientSideStandAnimation - 1.0F, this.clientSideStandTarget);
            }
        }
        if(this.warningSoundTicks > 0) {
            --this.warningSoundTicks;
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if(id == 4) {
            this.clientSideStandTarget = 6.0F;
        } else if(id == 5) {
            this.clientSideStandTarget = 0.0F;
        } else {
            super.handleEntityEvent(id);
        }
    }

    protected void setStanding(boolean standing) {
        if(this.standingState != standing) {
            this.standingState = standing;
            if(!this.level().isClientSide()) {
                this.level().broadcastEntityEvent(this, (byte) (standing ? 4 : 5));
            }
        }
    }

    public float getStandingAnimationScale(float partialTicks) {
        return Mth.lerp(partialTicks, this.clientSideStandAnimationO, this.clientSideStandAnimation) / 6.0F;
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel world, AgeableMob ageable) {
        EntityBearNeutral child = this.getContainer().getEntityType().create(world, EntitySpawnReason.BREEDING);
        if(ageable instanceof EntityBearNeutral) {
            if("kermode".equals(((EntityBearNeutral) ageable).getVariantNameOrEmpty()) && "kermode".equals(this.getVariantNameOrEmpty())) {
                child.setType("kermode");
            } else {
                child.setType("black");
            }
        } else {
            child.setType(this.getVariant().orElseGet(this::getRandomType));
        }
        return child;
    }

    @Override
    public void die(DamageSource cause) {
        super.die(cause);
        this.doHeadDrop();
    }

    @Override
    protected void dropFromLootTable(ServerLevel level, DamageSource source, boolean playerKilled) {
        this.dropFromLootTable(level, source, playerKilled, this.getDefaultLootTable());
    }

    private ResourceKey<LootTable> getDefaultLootTable() {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "kermode".equals(this.getVariantNameOrEmpty()) ? "entities/bear_kermode" : "entities/bear_black"));
    }

    @Override
    protected EntityBearNeutral getBaseChild() {
        return null;
    }

    @Override
    public EntityTypeContainer<EntityBearNeutral> getContainer() {
        return ModEntities.BLACK_BEAR;
    }

    @Override
    public EntityBearNeutral getImplementation() {
        return this;
    }

    public static class BlackBearVariant extends EntityVariant {

        private final Identifier babyTexture;

        public BlackBearVariant(String nameTexture) {
            super(FaunaPlus.MODID, nameTexture, "blackbear_" + nameTexture);
            this.babyTexture = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/blackbear_" + nameTexture + "_baby.png");
        }

        @Override
        public Identifier getTexture(Entity entity) {
            if(entity instanceof EntityBearNeutral && ((EntityBearNeutral) entity).isBaby()) {
                return babyTexture;
            }
            return super.getTexture(entity);
        }
    }

    class BearMeleeAttackGoal extends MeleeAttackGoal {

        public BearMeleeAttackGoal() {
            super(EntityBearNeutral.this, 1.0D, true);
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity enemy) {
            double distToEnemySqr = this.mob.distanceToSqr(enemy);
            double d0 = 8.0F + enemy.getBbWidth();
            if (distToEnemySqr <= d0 && this.isTimeToAttack()) {
                this.resetAttackCooldown();
                this.mob.doHurtTarget(getServerLevel(this.mob), enemy);
                EntityBearNeutral.this.setStanding(false);
            } else if (distToEnemySqr <= d0 * 2.0D) {
                if (this.isTimeToAttack()) {
                    EntityBearNeutral.this.setStanding(false);
                    this.resetAttackCooldown();
                }

                if (this.getTicksUntilNextAttack() <= 10) {
                    EntityBearNeutral.this.setStanding(true);
                    EntityBearNeutral.this.playWarningSound();
                }
            } else {
                this.resetAttackCooldown();
                EntityBearNeutral.this.setStanding(false);
            }

        }

        @Override
        public void stop() {
            EntityBearNeutral.this.setStanding(false);
            super.stop();
        }
    }

    class BearHurtByTargetGoal extends HurtByTargetGoal {

        public BearHurtByTargetGoal() {
            super(EntityBearNeutral.this);
        }

        @Override
        public void start() {
            super.start();
            if(EntityBearNeutral.this.isBaby()) {
                this.alertOthers();
                this.stop();
            }
        }

        @Override
        protected void alertOther(Mob mobIn, LivingEntity targetIn) {
            if(mobIn instanceof EntityBearNeutral && !mobIn.isBaby()) {
                super.alertOther(mobIn, targetIn);
            }
        }
    }

    class AttackPlayerGoal extends NearestAttackableTargetGoal<Player> {

        public AttackPlayerGoal() {
            super(EntityBearNeutral.this, Player.class, 20, true, true, null);
        }

        @Override
        public boolean canUse() {
            if(EntityBearNeutral.this.isBaby()) {
                return false;
            } else {
                if(super.canUse()) {
                    for(EntityBearNeutral bear : EntityBearNeutral.this.level().getEntitiesOfClass(EntityBearNeutral.class, EntityBearNeutral.this.getBoundingBox().inflate(8.0D, 4.0D, 8.0D))) {
                        if(bear.isBaby()) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }
}
