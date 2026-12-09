/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.ai.HungerNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.ai.HungerNonTamedTargetGoal;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.entity.util.EntityUtil;
import com.skd.faunaplus.entity.util.IHaveHunger;
import com.skd.faunaplus.entity.util.abstracts.EntityTameableBetterAnimalsPlus;
import com.skd.faunaplus.entity.util.abstracts.EntityTameableWithSelectiveTypes;
import com.skd.faunaplus.imdlib.entity.util.BiomeTypes;
import com.skd.faunaplus.imdlib.entity.util.variant.EntityVariant;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.ForgeEventFactory;

import java.util.Set;

public class EntityFeralWolf extends EntityTameableWithSelectiveTypes implements IHaveHunger<EntityTameableBetterAnimalsPlus> {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntityFeralWolf.class, EntityDataSerializers.STRING);


    public static final TagKey<Item> FERAL_WOLF_TAME_ARMOR = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "feral_wolf_tame_armor"));
    public static final double TAMED_HEALTH = 30D;
    public static final double UNTAMED_HEALTH = 10D;
    protected static final EntityDataAccessor<Float> DATA_HEALTH_ID = SynchedEntityData.defineId(EntityFeralWolf.class, EntityDataSerializers.FLOAT);
    private static final WolfSoundVariant.WolfSoundSet WOLF_SOUNDS = SoundEvents.WOLF_SOUNDS.get(WolfSoundVariants.SoundSet.CLASSIC).adultSounds();
    private static final String[] SNOWY_CONIFEROUS_TYPES = new String[] {"snowy", "timber"};
    private static final String[] CONIFEROUS_FOREST_TYPES = new String[] {"brown", "red", "timber", "black"};
    private static final String[] ALL_TYPES = new String[] {"black", "snowy", "timber", "arctic", "brown", "red"};

    private int hunger;

    public EntityFeralWolf(EntityType<? extends EntityFeralWolf> entityType, Level worldIn) {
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
    protected void dropFromLootTable(ServerLevel level, DamageSource source, boolean playerKilled) {
        this.dropFromLootTable(level, source, playerKilled, this.getDefaultLootTable());
    }

    private ResourceKey<LootTable> getDefaultLootTable() {
        String variant = this.getVariantNameOrEmpty().replaceFirst("^feralwolf_", "");
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "entities/feralwolf_" + (variant.isEmpty() ? "brown" : variant)));
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        this.entityData.set(EntityFeralWolf.DATA_HEALTH_ID, this.getHealth());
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
    protected SoundEvent getAmbientSound() {
        if(!this.isTame() || this.getTarget() != null) {
            return WOLF_SOUNDS.growlSound().value();
        } else if(this.random.nextInt(3) == 0) {
            return this.isTame() && this.entityData.get(EntityFeralWolf.DATA_HEALTH_ID) < TAMED_HEALTH / 2D ? WOLF_SOUNDS.whineSound().value() : WOLF_SOUNDS.pantSound().value();
        } else {
            return WOLF_SOUNDS.ambientSound().value();
        }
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
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if(this.isTame()) {
            if(!itemstack.isEmpty()) {
                FoodProperties food = itemstack.get(DataComponents.FOOD);
                if(food != null && itemstack.is(ItemTags.MEAT) && this.entityData.get(EntityFeralWolf.DATA_HEALTH_ID) < TAMED_HEALTH) {
                    if(!player.isCreative()) {
                        itemstack.shrink(1);
                    }
                    this.heal(food.nutrition());
                    return InteractionResult.SUCCESS;
                }
            }

            if(this.isOwnedBy(player) && !this.level().isClientSide() && !this.isFood(itemstack) && (!itemstack.has(DataComponents.FOOD) || !itemstack.is(ItemTags.MEAT))) {
                this.setOrderedToSit(!this.isInSittingPose());
                this.jumping = false;
                this.navigation.stop();
                this.setTarget(null);
            }
        } else if(this.isTamingItem(itemstack.getItem())) {
            ItemStack stack = player.getItemBySlot(EquipmentSlot.HEAD);
            if(stack.is(FERAL_WOLF_TAME_ARMOR)) {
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
                    player.sendSystemMessage(Component.translatable("entity.fauna_plus.feralwolf.message.wear_head"));
                }
            }
        }

        return super.mobInteract(player, hand);
    }

    @Override
    public boolean canBreed() {
        return this.isTame() && super.canBreed();
    }

    public float getTailRotation() {
        if(!this.isTame()) {
            return -0.15F;
        } else {
            return this.isTame()
            ? 0.25F - (this.getMaxHealth() - this.entityData.get(EntityFeralWolf.DATA_HEALTH_ID))
            * 0.04F
            : -0.85F;
        }
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(ModItems.ANTLER.get());
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return 8;
    }

    @Override
    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if(!(target instanceof Creeper) && !(target instanceof Ghast)) {
            if(target instanceof EntityFeralWolf) {
                EntityFeralWolf entityferalwolf = (EntityFeralWolf) target;

                if(entityferalwolf.isTame() && entityferalwolf.getOwner() == owner) {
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

    @Override
    public boolean canBeLeashed() {
        return this.isTame() && super.canBeLeashed();
    }

    @Override
    protected EntityFeralWolf getBaseChild() {
        EntityFeralWolf wolf = getContainer().getEntityType().create(level(), EntitySpawnReason.BREEDING);
        if(this.isTame()) {
            wolf.setTame(true, true);
            wolf.setOwnerReference(this.getOwnerReference());
        }
        return wolf;
    }

    @Override
    public String[] getTypesFor(ResourceKey<Biome> biomeKey, Biome biome, Set<BiomeTypes.Type> types, EntitySpawnReason reason) {
        if(types.contains(BiomeTypes.FOREST) && !types.contains(BiomeTypes.CONIFEROUS)) {
            return new String[] {"timber", "red"};
        } else if(types.contains(BiomeTypes.CONIFEROUS)) {
            if(types.contains(BiomeTypes.SNOWY)) {
                return SNOWY_CONIFEROUS_TYPES;
            } else {
                return new String[] {"black", "timber", "red"};
            }
        } else if(types.contains(BiomeTypes.SNOWY) && !types.contains(BiomeTypes.FOREST)) {
            return new String[] {"snowy", "arctic"};
        } else if(types.contains(BiomeTypes.FOREST) && types.contains(BiomeTypes.CONIFEROUS) && !types.contains(BiomeTypes.SNOWY)) {
            return CONIFEROUS_FOREST_TYPES;
        } else {
            return ALL_TYPES;
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        this.setInitialHunger();
        return EntityUtil.childChance(this, reason, super.finalizeSpawn(world, difficulty, reason, livingdata), 0.25F);
    }

    public static class WolfVariant extends EntityVariant {
        private final Identifier neutralTexture;
        private final Identifier lootTable;

        public WolfVariant(String nameTexture) {
            super(FaunaPlus.MODID, nameTexture, "feralwolf_" + nameTexture);
            this.neutralTexture = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/feralwolf_" + nameTexture + "_neutral.png");
            this.lootTable = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "entities/feralwolf_" + nameTexture);
        }

        @Override
        public Identifier getTexture(Entity entity) {
            if(entity instanceof EntityFeralWolf && ((EntityFeralWolf) entity).isTame()) {
                return neutralTexture;
            }
            return super.getTexture(entity);
        }

        public Identifier getLootTable() {
            return lootTable;
        }
    }

    @Override
    public EntityTypeContainerBAPTameable<? extends EntityFeralWolf> getContainer() {
        return ModEntities.FERAL_WOLF;
    }

}
