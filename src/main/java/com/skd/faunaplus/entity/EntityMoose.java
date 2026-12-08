/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import com.skd.faunaplus.entity.ai.EntityAIEatGrassCustom;
import com.skd.faunaplus.entity.ai.PeacefulNearestAttackableTargetGoal;
import com.skd.faunaplus.entity.util.abstracts.EntityAnimalEatsGrassWithTypes;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class EntityMoose extends EntityAnimalEatsGrassWithTypes {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntityMoose.class, EntityDataSerializers.STRING);


    public EntityMoose(EntityType<? extends EntityMoose> entityType, Level worldIn) {
        super(entityType, worldIn, 5);
        // step height 1.0 is set via Attributes.STEP_HEIGHT in ModEntities
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new RandomStrollGoal(this, 0.65D));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 0.65D, false));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return EntityMoose.this.level().getDifficulty() != Difficulty.PEACEFUL && super.canUse();
            }
        });
        this.targetSelector.addGoal(1, new PeacefulNearestAttackableTargetGoal<>(this, Player.class, 75, true, true, (e, level) -> e.distanceTo(this) < 15));
    }

    @Override
    protected float getWaterSlowDown() {
        return 0.9F;
    }

    @Override
    protected void pushEntities() {
        // prevent pushing
    }

    @Override
    public void baseTick() {
        super.baseTick();
        this.checkLilyPadsInsideBlocks();
    }

    @SuppressWarnings("deprecation")
    private void checkLilyPadsInsideBlocks() {
        AABB axisalignedbb = this.getBoundingBox();
        BlockPos blockpos = new BlockPos((int) (axisalignedbb.minX + 0.001D), (int) (axisalignedbb.minY + 0.001D), (int) (axisalignedbb.minZ + 0.001D));
        BlockPos blockpos1 = new BlockPos((int) (axisalignedbb.maxX - 0.001D), (int) (axisalignedbb.maxY - 0.001D), (int) (axisalignedbb.maxZ - 0.001D));
        if(this.level().hasChunksAt(blockpos, blockpos1)) {
            BlockPos.MutableBlockPos blockpos$mutable = new BlockPos.MutableBlockPos();
            for(int i = blockpos.getX(); i <= blockpos1.getX(); ++i) {
                for(int j = blockpos.getY(); j <= blockpos1.getY(); ++j) {
                    for(int k = blockpos.getZ(); k <= blockpos1.getZ(); ++k) {
                        blockpos$mutable.set(i, j, k);
                        BlockState blockstate = this.level().getBlockState(blockpos$mutable);

                        if(blockstate.getBlock() == Blocks.LILY_PAD) {
                            Block.dropResources(blockstate, this.level(), blockpos$mutable.immutable());
                            this.level().setBlockAndUpdate(blockpos$mutable.immutable(), Blocks.AIR.defaultBlockState());
                        }
                    }
                }
            }
        }
    }

    @Override
    protected EntityAIEatGrassCustom provideEatTask() {
        return new EntityAIEatGrassCustom(this, 200, 1000, eater -> {
            Direction facing = eater.getDirection();
            return eater.blockPosition().relative(facing).relative(facing);
        });
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity entityIn) {
        Vec3 pos = this.position();
        Vec3 targetPos = entityIn.position();
        ((LivingEntity) entityIn).knockback(1F, pos.x - targetPos.x, pos.z - targetPos.z, this.damageSources().mobAttack(this), 0.0F);
        float f = (float) this.getAttribute(Attributes.ATTACK_DAMAGE).getValue();
        return entityIn.hurtServer(level, this.damageSources().mobAttack(this), f);
    }

    @Override
    public void die(DamageSource cause) {
        super.die(cause);
        this.doHeadDrop();
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    // TODO: original MobType.WATER (impaling sensitivity) has no direct 1.21.1 equivalent; tag-based, pending

    @Override
    protected EntityMoose getBaseChild() {
        return null;
    }

    @Override
    public EntityTypeContainer<EntityMoose> getContainer() {
        return ModEntities.MOOSE;
    }

    @Override
    public IVariant getRandomType() {
        int[] validTypes = new int[] {1, 2, 3, 4};
        int r = validTypes[this.getRandom().nextInt(validTypes.length)];
        if(r > 2) {
            r = validTypes[this.getRandom().nextInt(validTypes.length)];
        }
        if(r > 2) {
            r = validTypes[this.getRandom().nextInt(validTypes.length)];
        }
        return this.getContainer().getVariantForName(String.valueOf(r)).orElse(super.getRandomType());
    }

}
