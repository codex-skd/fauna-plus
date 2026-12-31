/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import com.skd.faunaplus.entity.ai.EfficientMoveTowardsTargetGoal;
import com.skd.faunaplus.entity.ai.HungerNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.ai.PeacefulNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.util.IPeacefulAware;
import com.skd.faunaplus.entity.util.abstracts.EntitySharkBase;
import com.skd.faunaplus.entity.util.abstracts.EntityWaterMobPathing;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.interfaces.IVariantTypes;
import com.skd.faunaplus.imdlib.entity.util.BiomeTypes;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.util.OceanBiomeHelper;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class EntityShark extends EntitySharkBase implements IPeacefulAware {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntityShark.class, EntityDataSerializers.STRING);


    private float lastAttack = 0;
    private float lastGrab = 0;
    private float lastTickHealth = 0;
    private static final EntityDimensions BASKING_DIMENSIONS = EntityDimensions.scalable(8.5F, 3F);
    private boolean isPeaceful = false;
    public float lastRotX = 0F;
    public float rotX = 0F;

    public EntityShark(EntityType<? extends EntityShark> entityType, Level worldIn) {
        super(entityType, worldIn);
        this.moveControl = new SmoothSwimmingMoveControl(this, 15, 6, 0.02F, 0.005F, true);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new EfficientMoveTowardsTargetGoal(this, 1D, true));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, LivingEntity.class, 15F));
        this.goalSelector.addGoal(1, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(2, new RandomSwimmingGoal(this, 1D, 1));
        this.targetSelector.addGoal(1, new HungerNearestAttackableTargetGoal<>(this, LivingEntity.class, 5, false, false, (e, level) -> !(e instanceof EntitySharkBase || e instanceof EntityBobbitWorm || e instanceof Player)));
        this.targetSelector.addGoal(2, new PeacefulNearestAttackableTargetGoal<>(this, Player.class, 5, false, false, (e, level) -> shouldAttackForHealth(e.getHealth())));
    }

    @Override
    public void tick() {
        if((Math.abs(this.getDeltaMovement().y()) > 0 && (Math.abs(this.getDeltaMovement().x()) > 0.05 || Math.abs(this.getDeltaMovement().z()) > 0.05)) || Math.abs(this.getDeltaMovement().y()) > 0.25) {
            float x = -((float) Math.atan2(this.getDeltaMovement().y(), Math.sqrt(Math.pow(this.getDeltaMovement().x(), 2) + Math.pow(this.getDeltaMovement().z(), 2))) / 1.5F);
            if(x < 0) {
                x /= 2;
            }
            rotX = x + 0.022863813201125717F;
        } else {
            rotX = 0.022863813201125717F;
        }
        super.tick();
        lastRotX = rotX;
    }

    @Override
    public boolean isPeaceful() {
        return super.isPeaceful() || this.isPeaceful;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if(super.hurtServer(level, source, amount)) {
            if(source.getDirectEntity() instanceof Player && !this.isPeaceful()) {
                Player player = (Player) source.getDirectEntity();
                if(!player.isCreative() && !player.isInvisible()) {
                    this.setTarget(player);
                }
            }
            return true;
        }
        return false;
    }

    private void updateAttributes(String name) {
        if("hammerhead".equals(name)) {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(45D);
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(9D);
        } else if("mako".equals(name)) {
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(3D);
        } else if("great_white".equals(name)) {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(60D);
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(12D);
        } else {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(30D);
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(6D);
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(1.5D);
        }
        this.setHealth(this.getMaxHealth());
        this.isPeaceful = "basking".equals(name) || "whale".equals(name);
    }

    public boolean shouldAttackForHealth(float health) {
        switch(this.getVariantNameOrEmpty()) {
            case "blue":
            case "greenland":
            case "hammerhead":
            case "goblin":
                return health <= 8F;
            case "bull":
            case "mako":
            case "great_white":
                return health <= 13F;
            case "tiger":
                return health <= 10F;
            case "whitetip":
                return health <= 16F;
            case "basking":
            case "whale":
            default:
                return false;
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if(this.getTarget() != null && !this.getTarget().isAlive()) {
            this.setTarget(null);
        }
        if(!this.level().isClientSide() && this.getTarget() != null && this.getTarget().isAlive() && this.isAlive() && !this.isPeaceful()) {
            ServerLevel serverLevel = (ServerLevel) this.level();
            boolean isBoat = this.getTarget() instanceof Player && this.getTarget().getVehicle() != null && this.getTarget().getVehicle() instanceof Boat;
            float grabDelay = isBoat ? 20F : 60F;
            if(this.getPassengers().contains(this.getTarget())) {
                float time = 30F * ((float) Math.random() + 1F);
                if(this.lastAttack + time < this.tickCount) {
                    this.doHurtTarget(serverLevel, this.getTarget());
                }
            } else if(lastGrab + grabDelay < this.tickCount && this.distanceToSqr(this.getTarget()) < 5) {
                if(isBoat) {
                    Boat boat = (Boat) this.getTarget().getVehicle();
                    boat.hurtServer(serverLevel, this.damageSources().mobAttack(this), 3F);
                } else if(!this.getTarget().isInvulnerable() && this.getTarget().getBbWidth() < 2.5 && this.getTarget().getBbHeight() < 2.5) {
                    if (this.getTarget() instanceof Mob) {
                        Mob el = (Mob) this.getTarget();
                        el.setTarget(null);
                        el.setLastHurtByMob(null);
                        el.getNavigation().stop();
                        el.setNoAi(true);
                    }
                    this.getTarget().startRiding(this, false, true);
                } else if(!this.getTarget().isInvulnerable()) {
                    this.doHurtTarget(serverLevel, this.getTarget());
                }
                lastGrab = this.tickCount;
            }
            if(lastTickHealth - 4F > this.getHealth()) {
                // The target can be cleared during this tick (e.g. killed by the hurt calls above), so release
                // whatever is riding the shark instead of dereferencing getTarget().
                for (Entity rider : new java.util.ArrayList<>(this.getPassengers())) {
                    rider.stopRiding();
                    if (rider instanceof Mob el) {
                        el.setNoAi(false);
                    }
                }
            }
        }
        this.lastTickHealth = this.getHealth();
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity entityIn) {
        if(super.doHurtTarget(level, entityIn)) {
            this.lastAttack = this.tickCount;
            return true;
        }
        return false;
    }

    @Override
    public IVariantTypes<EntityWaterMobPathing> setType(String variantKey) {
        IVariantTypes<EntityWaterMobPathing> result = super.setType(variantKey);
        this.refreshDimensions();
        updateAttributes(this.getVariantNameOrEmpty());
        return result;
    }

    @Override
    public IVariantTypes<EntityWaterMobPathing> setType(IVariant variant) {
        IVariantTypes<EntityWaterMobPathing> result = super.setType(variant);
        this.refreshDimensions();
        updateAttributes(this.getVariantNameOrEmpty());
        return result;
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> entityDataAccessor) {
        // Update on variant change for the client
        if (this.getContainer().getVariantDataKey().equals(entityDataAccessor)) {
            this.refreshDimensions();
        }
        super.onSyncedDataUpdated(entityDataAccessor);
    }

    @Override
    protected EntityDimensions getDefaultDimensions(Pose pose) {
        String variantName = this.getVariantNameOrEmpty();
        switch(variantName) {
            case "whale":
            case "basking":
                return BASKING_DIMENSIONS.scale(this.getScale());
            default:
                return this.getType().getDimensions().scale(this.getScale());
        }
    }

    @Override
    public boolean isPushable() {
        return this.getDimensions(Pose.STANDING).width() < 3F;
    }

    @Override
    public EntityTypeContainer<EntityShark> getContainer() {
        return ModEntities.SHARK;
    }

    @Override
    public String[] getTypesFor(ResourceKey<Biome> biomeKey, Biome biome, Set<BiomeTypes.Type> types, EntitySpawnReason reason) {
        // types always contains OCEAN
        List<String> list = new ArrayList<>();
        OceanBiomeHelper.Wrapper b = new OceanBiomeHelper.Wrapper(biomeKey);
        if(b.isColdOrFrozen()) {
            list.add("greenland");
        } else {
            list.add("bull");
            list.add("blue");
            list.add("whitetip");
            list.add("tiger");
        }
        if(!b.isFrozen()) {
            list.add("great_white");
        }
        if(b.isDeep()) {
            list.add("goblin");
            if(!b.isFrozen()) {
                list.add("mako");
            }
        } else if(b.isLukewarm() || b.isColdOrFrozen()) {
            list.add("basking");
        }
        if(b.isWarm()) {
            list.add("mako");
            list.add("hammerhead");
            list.add("whale");
        }
        return list.toArray(new String[0]);
    }

    @Override
    public IVariant getRandomVariantForBiome(LevelAccessor world, EntitySpawnReason reason) {
        Holder<Biome> biome = world.getBiome(this.getImplementation().blockPosition());
        Optional<ResourceKey<Biome>> biomeKey = biome.unwrapKey();
        biomeKey.orElseThrow(() -> new RuntimeException("Biome provided to selective type generation has no ID found."));
        String[] validTypes = this.getTypesFor(biomeKey.get(), biome.value(), BiomeTypes.getTypes(biomeKey.get()), reason);
        String varStr = validTypes[this.getImplementation().getRandom().nextInt(validTypes.length)];
        for(int i = 0; i < 2; i++) {
            if("great_white".equals(varStr) || "goblin".equals(varStr)) {
                varStr = validTypes[this.getImplementation().getRandom().nextInt(validTypes.length)];
            }
        }
        if(world instanceof Level && ((Level) world).isBrightOutside()) {
            if(validTypes.length > 1 && "goblin".equals(varStr)) {
                for(int i = 0; i < validTypes.length && "goblin".equals(varStr); i++) {
                    varStr = validTypes[i];
                }
            }
        }
        Optional<IVariant> variant = this.getContainer().getVariantForName(varStr);
        if(variant.isEmpty() || !varStr.equals(variant.get().getName())) {
            throw new RuntimeException("Received invalid variant \"" + varStr + "\" from selective type on entity " + this.getContainer().getEntityName());
        }
        return variant.get();
    }
}
