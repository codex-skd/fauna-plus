/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.util.abstracts.EntityAnimalWithTypes;
import com.skd.faunaplus.entity.util.abstracts.EntityAnimalWithTypesAndSizeContainable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.BiomeTypes;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class EntityButterfly extends EntityAnimalWithTypesAndSizeContainable {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntityButterfly.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<Boolean> FROM_CONTAINER_DATA_KEY = SynchedEntityData.defineId(EntityButterfly.class, EntityDataSerializers.BOOLEAN);


    public static final TagKey<Block> BUTTERFLY_GROWABLES = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "butterfly_growables"));
    private static final EntityDataAccessor<Boolean> HAS_NECTAR = SynchedEntityData.defineId(EntityButterfly.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> LANDED = SynchedEntityData.defineId(EntityButterfly.class, EntityDataSerializers.INT);
    private static final TargetingConditions playerPredicate = TargetingConditions.forNonCombat().range(4.0D).ignoreLineOfSight();
    private BlockPos targetPosition;
    private int rainTicks = 0;
    private int ticksUntilNextGrow = 0;

    public EntityButterfly(EntityType<? extends EntityButterfly> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(LANDED, 1);
        builder.define(HAS_NECTAR, false);
    }

    @Override
    public boolean isInvulnerableTo(ServerLevel level, DamageSource source) {
        return super.isInvulnerableTo(level, source) || source.is(DamageTypes.SWEET_BERRY_BUSH);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void doPush(Entity entityIn) {
    }

    @Override
    protected void pushEntities() {
    }

    public boolean isLanded() {
        return this.entityData.get(LANDED) != 1;
    }

    public int getLandedInteger() {
        return this.entityData.get(LANDED);
    }

    public void setLanded(Direction direction) {
        if (direction == Direction.UP) {
            throw new RuntimeException("Invalid landing direction!");
        }
        this.entityData.set(LANDED, direction.ordinal());
    }

    public void setNotLanded() {
        this.entityData.set(LANDED, 1);
        this.teleportTo(this.blockPosition().getX() + 0.5D, this.blockPosition().getY() + 0.5D, this.blockPosition().getZ() + 0.5D);
    }

    public boolean hasNectar() {
        return this.entityData.get(HAS_NECTAR);
    }

    public void setHasNectar(boolean value) {
        this.entityData.set(HAS_NECTAR, value);
    }

    // TODO(mobtype): MobType.ARTHROPOD was removed in 1.21.1, entity is tagged in minecraft:arthropod instead

    @Override
    public void tick() {
        super.tick();
        if (this.isLanded()) {
            this.setDeltaMovement(Vec3.ZERO);
            if (Direction.from3DDataValue(this.getLandedInteger()) != Direction.DOWN) {
                double x = Math.floor(this.getX()) + 0.5D;
                double z = Math.floor(this.getZ()) + 0.5D;
                BlockPos pos = BlockPos.containing(x, Math.floor(this.getY()) + 0.5D, z);
                BlockPos offset = pos.relative(Direction.from3DDataValue(this.getLandedInteger()));
                BlockPos diff = pos.subtract(offset);
                this.teleportTo(x - ((double) diff.getX()) / 2.778D, Math.floor(this.getY()) + 0.5D, z - ((double) diff.getZ()) / 2.778D);
                this.setYRot(0);
                this.yHeadRot = 0;
            } else {
                this.teleportTo(this.getX(), Math.floor(this.getY()), this.getZ());
            }
        } else {
            this.setDeltaMovement(this.getDeltaMovement().multiply(1.0D, 0.6D, 1.0D));
        }
        if (this.hasNectar() && this.random.nextFloat() < 0.05F) {
            for (int i = 0; i < this.random.nextInt(2) + 1; ++i) {
                addParticle(this.level(), this.getX() - (double) 0.3F, this.getX() + (double) 0.3F, this.getZ() - (double) 0.3F, this.getZ() + (double) 0.3F, this.getY() + 0.5D, new BlockParticleOption(ParticleTypes.FALLING_DUST, Blocks.SAND.defaultBlockState()));
            }
        }
    }

    private static void addParticle(Level worldIn, double xStart, double xEnd, double zStart, double zEnd, double posY, ParticleOptions particleData) {
        worldIn.addParticle(particleData, Mth.lerp(worldIn.getRandom().nextDouble(), xStart, xEnd), posY, Mth.lerp(worldIn.getRandom().nextDouble(), zStart, zEnd), 0.0D, 0.0D, 0.0D);
    }

    public boolean isRainingAt(BlockPos position) {
        if (!this.level().isRaining()) {
            return false;
        } else if (position == null) {
            return true;
        } else if (!this.level().isLoaded(position) || !this.level().canSeeSkyFromBelowWater(position)) {
            return false;
        } else {
            return this.level().getBiome(position).value().getPrecipitationAt(position, this.level().getSeaLevel()) == Biome.Precipitation.RAIN;
        }
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        BlockPos blockpos = this.blockPosition();
        if (this.isLanded()) {
            Direction direction = Direction.from3DDataValue(this.getLandedInteger());
            BlockPos offset = blockpos.relative(direction);
            if (this.level().getBlockState(offset).isFaceSturdy(this.level(), offset, direction.getOpposite(), SupportType.CENTER)) {
                if (level.getNearestPlayer(playerPredicate, this) != null || this.getRandom().nextInt(500) == 0) {
                    this.setNotLanded();
                }
            } else {
                this.setNotLanded();
            }
        }
        if (isRainingAt(this.blockPosition())) {
            rainTicks++;
            if (this.isLanded()) {
                this.setNotLanded();
            }
            if (this.targetPosition == null || isRainingAt(this.targetPosition)) {
                this.targetPosition = tryToFindPositionBlock(pos -> {
                    if (pos != null && !isRainingAt(pos) && this.level().isEmptyBlock(pos)) {
                        for (Direction direction : Direction.values()) {
                            if (direction != Direction.UP) {
                                BlockPos offset = pos.relative(direction);
                                if (this.level().getBlockState(offset).isFaceSturdy(this.level(), offset, direction.getOpposite(), SupportType.CENTER)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    return false;
                });
            }
            if (this.getRandom().nextFloat() < 0.0025F && rainTicks > 100) {
                this.hurtServer(level, this.damageSources().drown(), 1F);
            }
        } else {
            rainTicks = 0;
            if (this.targetPosition == null || this.random.nextInt(30) == 0 || (this.targetPosition.closerThan(this.blockPosition(), 1.0D) && !isFlowers(this.targetPosition) && !isGrowable(this.targetPosition))) {
                if (this.level().isRaining() && this.level().getBiome(this.blockPosition()).value().getPrecipitationAt(this.blockPosition(), this.level().getSeaLevel()) == Biome.Precipitation.RAIN) {
                    // attempt to land
                    boolean found = false;
                    for (Direction direction : Direction.values()) {
                        if (direction != Direction.UP) {
                            BlockPos offset = blockpos.relative(direction);
                            if (this.level().getBlockState(offset).isFaceSturdy(this.level(), offset, direction.getOpposite(), SupportType.CENTER) && this.level().isEmptyBlock(blockpos)) {
                                this.setLanded(direction);
                                this.targetPosition = null;
                                found = true;
                                break;
                            }
                        }
                    }
                    if (!found) {
                        BlockPos temp = BlockPos.containing(this.getX() + (double) this.random.nextInt(5) - (double) this.random.nextInt(5), this.getY() + (double) this.random.nextInt(4) - 1.0D, this.getZ() + (double) this.random.nextInt(5) - (double) this.random.nextInt(5));
                        if (!isRainingAt(temp)) {
                            this.targetPosition = temp;
                        }
                    }
                } else {
                    BlockPos destinationBlock = null;
                    boolean ranGrowable = false;
                    if (this.ticksUntilNextGrow <= 0) {
                        if (!this.hasNectar()) {
                            destinationBlock = tryToFindPositionBlock(this::isFlowers);
                        } else {
                            destinationBlock = tryToFindPositionBlock(this::isGrowable);
                            ranGrowable = true;
                        }
                    } else {
                        this.ticksUntilNextGrow--;
                    }
                    if (destinationBlock != null) {
                        this.targetPosition = destinationBlock;
                        this.setNotLanded();
                    } else {
                        boolean found = false;
                        if (level.getNearestPlayer(playerPredicate, this) == null && (!this.hasNectar() || ranGrowable)) {
                            for (Direction direction : Direction.values()) {
                                if (direction != Direction.UP) {
                                    BlockPos offset = blockpos.relative(direction);
                                    if (this.level().getBlockState(offset).isFaceSturdy(this.level(), offset, direction.getOpposite(), SupportType.CENTER) && this.level().isEmptyBlock(blockpos)) {
                                        this.setLanded(direction);
                                        this.targetPosition = null;
                                        found = true;
                                        break;
                                    }
                                }
                            }
                        }
                        if (!found) {
                            int attempts = 0;
                            while (attempts < 5 && (targetPosition == null || !this.level().isEmptyBlock(targetPosition))) {
                                this.targetPosition = BlockPos.containing(this.getX() + (double) this.random.nextInt(5) - (double) this.random.nextInt(5), this.getY() + (double) this.random.nextInt(4) - 1.0D, this.getZ() + (double) this.random.nextInt(5) - (double) this.random.nextInt(5));
                                attempts++;
                            }
                        }
                    }
                }
            }
            if (this.targetPosition != null && this.targetPosition.closerThan(this.blockPosition(), 1.0D)) {
                if (this.isFlowers(targetPosition) && !this.hasNectar()) {
                    this.setHasNectar(true);
                    this.targetPosition = null;
                } else if (this.isGrowable(targetPosition) && this.hasNectar()) {
                    BlockState blockstate = this.level().getBlockState(targetPosition);
                    Block block = blockstate.getBlock();
                    IntegerProperty age = null;
                    if (block instanceof CropBlock) {
                        age = getCropAgeProperty(blockstate);
                    } else if (block instanceof StemBlock) {
                        age = StemBlock.AGE;
                    } else if (block == Blocks.SWEET_BERRY_BUSH) {
                        age = SweetBerryBushBlock.AGE;
                    }
                    if (age != null && age.getPossibleValues().contains(blockstate.getValue(age) + 1)) {
                        this.level().levelEvent(2005, targetPosition, 0);
                        this.level().setBlockAndUpdate(targetPosition, blockstate.setValue(age, blockstate.getValue(age) + 1));
                        this.setHasNectar(false);
                        this.targetPosition = null;
                        this.ticksUntilNextGrow = this.getRandom().nextInt(150 * 20) + (30 * 20);
                    }
                } else {
                    this.targetPosition = null;
                }
            }
        }
        if (!this.isLanded() && targetPosition != null) {
            if (this.isInWall()) {
                this.targetPosition = this.tryToFindPositionSlow(pos -> {
                    AABB abb = this.getBoundingBox();
                    Vec3 diff = new Vec3(pos.getX() + 0.5D, pos.getY() + 0.1D, pos.getZ() + 0.5D).subtract(this.position());
                    double length = diff.length();
                    diff = diff.normalize();
                    for (int i = 1; i < length; ++i) {
                        abb = abb.move(diff);
                        if (!this.level().noCollision(this, abb)) {
                            return false;
                        }
                    }
                    return true;
                });

            }
            double d0 = (double) this.targetPosition.getX() + 0.5D - this.getX();
            double d1 = (double) this.targetPosition.getY() + 0.1D - this.getY();
            double d2 = (double) this.targetPosition.getZ() + 0.5D - this.getZ();
            Vec3 vec3d = this.getDeltaMovement();
            Vec3 vec3d1 = vec3d.add((Math.signum(d0) * 0.5D - vec3d.x) * (double) 0.1F, (Math.signum(d1) * (double) 0.7F - vec3d.y) * (double) 0.1F, (Math.signum(d2) * 0.5D - vec3d.z) * (double) 0.1F);
            this.setDeltaMovement(vec3d1);
            float f = (float) (Mth.atan2(vec3d1.z, vec3d1.x) * (double) (180F / (float) Math.PI)) - 90.0F;
            float f1 = Mth.wrapDegrees(f - this.getYRot());
            this.zza = 0.5F;
            this.setYRot(this.getYRot() + f1);
        }
    }

    private BlockPos tryToFindPositionBlock(Predicate<BlockPos> condition) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int i = 12;
        int j = 2;
        for (int k = 0; k <= j; k = k > 0 ? -k : 1 - k) {
            for (int l = 0; l < i; ++l) {
                for (int i1 = 0; i1 <= l; i1 = i1 > 0 ? -i1 : 1 - i1) {
                    for (int j1 = i1 < l && i1 > -l ? l : 0; j1 <= l; j1 = j1 > 0 ? -j1 : 1 - j1) {
                        pos.set(this.blockPosition()).move(i1, k - 1, j1);
                        if (condition.test(pos.immutable())) {
                            return pos.immutable();
                        }
                    }
                }
            }
        }
        return null;
    }

    private BlockPos tryToFindPositionSlow(Predicate<BlockPos> condition) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int i = 12;
        int j = 2;
        boolean down = false;
        while (!down) {
            for (int k = down ? -1 : 0; down ? k >= -j : k <= j; k += down ? -1 : 1) {
                for (int l = 0; l < i; ++l) {
                    for (int i1 = 0; i1 <= l; i1 = i1 > 0 ? -i1 : 1 - i1) {
                        for (int j1 = i1 < l && i1 > -l ? l : 0; j1 <= l; j1 = j1 > 0 ? -j1 : 1 - j1) {
                            pos.set(this.blockPosition()).move(i1, k, j1);
                            if (condition.test(pos.immutable())) {
                                return pos.immutable();
                            }
                        }
                    }
                }
            }
            down = true;
        }
        return null;
    }

    private static IntegerProperty getCropAgeProperty(BlockState blockstate) {
        for (net.minecraft.world.level.block.state.properties.Property<?> property : blockstate.getProperties()) {
            if (property instanceof IntegerProperty && property.getName().equals("age")) {
                return (IntegerProperty) property;
            }
        }
        return null;
    }

    private boolean isGrowable(BlockPos blockpos) {
        BlockState blockstate = this.level().getBlockState(blockpos);
        Block block = blockstate.getBlock();
        if (block instanceof CropBlock) {
            CropBlock cropsblock = (CropBlock) block;
            if (!cropsblock.isMaxAge(blockstate)) {
                return blockstate.is(BUTTERFLY_GROWABLES);
            }
        } else if (block instanceof StemBlock) {
            int j = blockstate.getValue(StemBlock.AGE);
            if (j < 7) {
                return blockstate.is(BUTTERFLY_GROWABLES);
            }
        } else if (block == Blocks.SWEET_BERRY_BUSH) {
            int k = blockstate.getValue(SweetBerryBushBlock.AGE);
            if (k < 3) {
                return blockstate.is(BUTTERFLY_GROWABLES);
            }
        }
        return false;
    }

    private boolean isFlowers(BlockPos pos) {
        BlockState state = this.level().getBlockState(pos);
        if (state.is(BlockTags.FLOWERS)) {
            if (state.getBlock() == Blocks.SUNFLOWER) {
                return state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER;
            }
            return true;
        }
        return false;
    }

    @Override
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.NONE;
    }

    @Override
    public boolean causeFallDamage(double f, float g, DamageSource damageSource) {
        return false;
    }

    @Override
    protected void checkFallDamage(double y, boolean onGroundIn, BlockState state, BlockPos pos) {
    }

    @Override
    public boolean isIgnoringBlockTriggers() {
        return true;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (this.isInvulnerableTo(level, source)) {
            return false;
        } else {
            if (this.isLanded()) {
                this.setNotLanded();
            }
            return super.hurtServer(level, source, amount);
        }
    }

    @Override
    protected void readAdditionalSaveData(ValueInput compound) {
        super.readAdditionalSaveData(compound);
        this.entityData.set(LANDED, compound.getIntOr("Landed", 1));
        this.entityData.set(HAS_NECTAR, compound.getBooleanOr("HasNectar", false));
        this.ticksUntilNextGrow = compound.getIntOr("TimeUntilNextGrow", 0);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Landed", this.entityData.get(LANDED));
        compound.putBoolean("HasNectar", this.entityData.get(HAS_NECTAR));
        compound.putInt("TimeUntilNextGrow", this.ticksUntilNextGrow);
    }

    @Override
    protected float getRandomizedSize() {
        return (this.random.nextInt(30) + 1F) / 100F + 0.15F;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    @Override
    public boolean canBeLeashed() {
        return false;
    }

    @Override
    public EntityTypeContainer<? extends EntityButterfly> getContainer() {
        return ModEntities.BUTTERFLY;
    }

    @Override
    protected EntityAnimalWithTypes getBaseChild() {
        return null;
    }

    @Override
    public EntityTypeContainerContainable<?, ?> getContainableContainer() {
        return ModEntities.BUTTERFLY;
    }

    @Override
    public void setContainerData(ItemStack bucket) {
        super.setContainerData(bucket);
        CompoundTag tag = bucket.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        tag.putFloat("SizeTag", this.entityData.get(SIZE));
        tag.putBoolean("HasNectar", this.entityData.get(HAS_NECTAR));
        bucket.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }

    @Override
    public void readFromContainerTag(CompoundTag tag) {
        super.readFromContainerTag(tag);
        if (tag.contains("SizeTag")) {
            this.setSize(tag.getFloatOr("SizeTag", 1F));
            this.setHasNectar(tag.getBooleanOr("HasNectar", false));
        }
    }

    public static void bottleTooltip(EntityTypeContainerContainable<? extends Mob, ?> container, ItemStack stack, Level worldIn, List<Component> tooltip) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (!tag.isEmpty()) {
            if (tag.getFloat("SizeTag").isPresent()) {
                tooltip.add(Component.translatable("tooltip.fauna_plus.size", tag.getFloatOr("SizeTag", 0F)).withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.GRAY));
            }
            if (tag.contains("HasNectar") && tag.getBooleanOr("HasNectar", false)) {
                tooltip.add(Component.translatable("tooltip.fauna_plus.nectar").withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.YELLOW));
            }
        }
    }

    public static ResourceKey<Biome>[] getSpawnBiomes() {
        Set<ResourceKey<Biome>> set = new HashSet<>();
        set.addAll(BiomeTypes.getBiomes(BiomeTypes.FOREST));
        set.addAll(BiomeTypes.getBiomes(BiomeTypes.JUNGLE));
        set.addAll(BiomeTypes.getBiomes(BiomeTypes.MAGICAL));
        set.removeIf(b -> BiomeTypes.COLD.hasType(b) || !BiomeTypes.OVERWORLD.hasType(b));
        return set.toArray(new ResourceKey[0]);
    }
}
