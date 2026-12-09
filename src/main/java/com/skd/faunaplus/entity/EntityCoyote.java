/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.entity.ai.HungerNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.ai.HungerNonTamedTargetGoal;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.entity.util.IHaveHunger;
import com.skd.faunaplus.entity.util.abstracts.EntityTameableBetterAnimalsPlus;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NonTameRandomTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.wolf.WolfSoundVariant;
import net.minecraft.world.entity.animal.wolf.WolfSoundVariants;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraftforge.event.ForgeEventFactory;

public class EntityCoyote extends EntityTameableBetterAnimalsPlus implements IHaveHunger<EntityTameableBetterAnimalsPlus> {

    public static final String HOSTILE_DAYTIME_KEY = "hostile_during_daytime";
    public static boolean client_hostile_override = false;
    public static final double TAMED_HEALTH = 30D;
    public static final double UNTAMED_HEALTH = 10D;
    protected static final EntityDataAccessor<Float> DATA_HEALTH_ID = SynchedEntityData.defineId(EntityCoyote.class, EntityDataSerializers.FLOAT);

    private static final WolfSoundVariant.WolfSoundSet WOLF_SOUNDS = SoundEvents.WOLF_SOUNDS.get(WolfSoundVariants.SoundSet.CLASSIC).adultSounds();

    private int hunger;

    public EntityCoyote(EntityType<? extends EntityCoyote> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new BreedGoal(this, 1D));
        this.goalSelector.addGoal(4, new LeapAtTargetGoal(this, 0.4F));
        this.goalSelector.addGoal(5, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(6, new FollowOwnerGoal(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(4, new NonTameRandomTargetGoal<>(this, Player.class, false, (e, level) -> e.level().getDifficulty() != Difficulty.PEACEFUL));
        this.targetSelector.addGoal(4, new HungerNonTamedTargetGoal<>(this, Animal.class, false, (e, level) -> e instanceof Sheep || e instanceof Rabbit));
        this.targetSelector.addGoal(4, new HungerNonTamedTargetGoal<>(this, Villager.class, false, (e, level) -> true));
        this.targetSelector.addGoal(4, new HungerNonTamedTargetGoal<>(this, AbstractIllager.class, false, (e, level) -> true));
        this.targetSelector.addGoal(4, new HungerNonTamedTargetGoal<>(this, Chicken.class, false, (e, level) -> true));
        this.targetSelector.addGoal(5, new HungerNearestAttackableTargetGoal<>(this, AbstractSkeleton.class, false));
    }

    public boolean isDaytime() {
        long time = this.level().getOverworldClockTime() % 24000L; // Time can go over values of 24000, so divide and take the remainder
        return !(time >= 13000L && time <= 23000L);
    }

    @Override
    public void setTarget(LivingEntity entitylivingbaseIn) {
        if(!this.isDaytime() || isHostileDaytime()) {
            super.setTarget(entitylivingbaseIn);
        } else if(!this.isTame()) {
            super.setTarget(null);
        } else {
            super.setTarget(entitylivingbaseIn);
        }
        if(this.level().getDifficulty() == Difficulty.PEACEFUL) {
            super.setTarget(null);
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        if((!this.isDaytime() || isHostileDaytime()) && !this.isTame()) {
            return WOLF_SOUNDS.growlSound().value();
        } else if(this.random.nextInt(3) == 0) {
            return this.isTame() && this.entityData.get(DATA_HEALTH_ID) < TAMED_HEALTH / 2D ? WOLF_SOUNDS.whineSound().value() : WOLF_SOUNDS.pantSound().value();
        } else if(this.getTarget() != null) {
            return WOLF_SOUNDS.growlSound().value();
        }
        return null;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if(this.isTame()) {
            if(!itemstack.isEmpty()) {
                FoodProperties food = itemstack.get(DataComponents.FOOD);
                if(food != null && itemstack.is(ItemTags.MEAT) && this.entityData.get(DATA_HEALTH_ID) < TAMED_HEALTH) {
                    if(!player.isCreative()) {
                        itemstack.shrink(1);
                    }

                    this.heal(food.nutrition());
                    return InteractionResult.SUCCESS;
                }
            }

            if (this.isOwnedBy(player) && !this.level().isClientSide() && !this.isFood(itemstack) && (!itemstack.has(DataComponents.FOOD) || !itemstack.is(ItemTags.MEAT))) {
                this.setOrderedToSit(!this.isInSittingPose());
                this.jumping = false;
                this.navigation.stop();
                this.setTarget(null);
            }
        } else if(this.isTamingItem(itemstack.getItem())) {
            if(isHostileDaytime()) {
                if(!this.level().isClientSide()) {
                    player.sendSystemMessage(Component.translatable("entity.fauna_plus.coyote.message.always_hostile"));
                }
            } else if(this.isDaytime()) {
                if(!player.isCreative()) {
                    itemstack.shrink(1);
                }
                if(!this.level().isClientSide()) {
                    if(this.random.nextInt(100) <= 14 && !ForgeEventFactory.onAnimalTame(this, player)) {
                        this.tame(player);
                        this.navigation.stop();
                        this.setTarget(null);
                        this.setOrderedToSit(true);
                        this.setHealth((float) TAMED_HEALTH);
                        this.level().broadcastEntityEvent(this, (byte) 7);
                    } else {
                        this.level().broadcastEntityEvent(this, (byte) 6);
                    }
                }

                return InteractionResult.SUCCESS;
            } else {
                if(!this.level().isClientSide()) {
                    player.sendSystemMessage(Component.translatable("entity.fauna_plus.coyote.message.currently_hostile"));
                }
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public EntityTypeContainerBAPTameable<? extends EntityCoyote> getContainer() {
        return ModEntities.COYOTE;
    }

    @Override
    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if(!(target instanceof Creeper) && !(target instanceof Ghast) && (this.isTame() || !this.isDaytime() || isHostileDaytime())) {
            if(target instanceof EntityCoyote) {
                EntityCoyote coyote = (EntityCoyote) target;

                if(coyote.isTame() && coyote.getOwner() == owner) {
                    return false;
                }
            }

            if(target instanceof Player && owner instanceof Player && !((Player) owner).canHarmPlayer((Player) target)) {
                return false;
            } else {
                return !(target instanceof AbstractHorse) || !((AbstractHorse) target).isTamed();
            }
        } else {
            return false;
        }
    }

    public boolean isHostileDaytime() {
        return this.level().isClientSide() ? EntityCoyote.client_hostile_override : getContainer().getCustomConfiguration().getBoolean(HOSTILE_DAYTIME_KEY);
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel world, AgeableMob ageable) {
        EntityCoyote coyote = getContainer().getEntityType().create(world, EntitySpawnReason.BREEDING);

        if(this.isTame()) {
            coyote.setTame(true, true);
            coyote.setOwnerReference(this.getOwnerReference());
        }
        return coyote;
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
    public void die(DamageSource cause) {
        super.die(cause);
        this.doHeadDrop();
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        this.entityData.set(EntityCoyote.DATA_HEALTH_ID, this.getHealth());
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_HEALTH_ID, 1.0F);
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState blockStateIn) {
        this.playSound(SoundEvents.WOLF_STEP.value(), 0.15F, 1.0F);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
        return WOLF_SOUNDS.hurtSound().value();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return WOLF_SOUNDS.deathSound().value();
    }

    @Override
    protected float getSoundVolume() {
        return 0.4F;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.tickCount % 20 == 0) {
            this.incrementHunger();
        }
    }

    @Override
    public int getMaxHeadXRot() {
        return this.isInSittingPose() ? 20 : super.getMaxHeadXRot();
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        Entity entity = source.getEntity();

        if(this.isInSittingPose()) { // sitting
            this.setOrderedToSit(false);
        }

        if(entity != null && !(entity instanceof Player) && !(entity instanceof AbstractArrow)) {
            amount = (amount + 1.0F) / 2.0F;
        }

        return super.hurtServer(level, source, amount);
    }

    @Override
    public void setTame(boolean tamed, boolean updateAttributes) {
        super.setTame(tamed, updateAttributes);
        if(tamed) {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(TAMED_HEALTH);
        } else {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(UNTAMED_HEALTH);
        }
    }

    @Override
    public boolean canBreed() {
        return this.isTame() && super.canBreed();
    }

    public float getTailRotation() {
        if(!this.isTame()) {
            return -0.15F;
        } else {
            return this.isTame() ? 0.25F - (this.getMaxHealth() - this.getEntityData().get(EntityCoyote.DATA_HEALTH_ID)) * 0.04F : -0.85F;
        }
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(ModItems.ANTLER.get());
    }

    @Override
    public boolean canBeLeashed() {
        return this.isTame() && super.canBeLeashed();
    }

}
