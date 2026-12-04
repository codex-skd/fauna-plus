/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity.util.abstracts;

import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public abstract class EntityAnimalWithTypesAndSize extends EntityAnimalWithTypes {

    protected static final EntityDataAccessor<Float> SIZE = SynchedEntityData.defineId(EntityAnimalWithTypesAndSize.class, EntityDataSerializers.FLOAT);

    public EntityAnimalWithTypesAndSize(EntityType<? extends EntityAnimalWithTypes> entityType, Level worldIn) {
        super(entityType, worldIn);
        this.setSize(0.35F);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SIZE, 1F);
    }

    @Override
    protected EntityDimensions getDefaultDimensions(Pose pose) {
        float size = this.entityData.get(SIZE);
        return EntityDimensions.scalable(size, size);
    }

    public void setSize(float size) {
        this.entityData.set(SIZE, size);
        this.refreshDimensions();
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putFloat("Size", this.getDimensions(Pose.STANDING).width());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        float size = input.getFloatOr("Size", 0.0F);
        this.setSize(size);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        livingdata = super.finalizeSpawn(world, difficulty, reason, livingdata);
        if (!this.isBaby()) {
            IVariant i = this.getRandomType();
            float rand = this.getRandomizedSize();

            if (livingdata instanceof AgeableSizeTypeData) {
                i = ((AgeableSizeTypeData) livingdata).typeData;
                rand = ((AgeableSizeTypeData) livingdata).size;
            } else {
                livingdata = new AgeableSizeTypeData(i, rand);
            }

            this.setType(i);
            this.setSize(rand);
        }
        return livingdata;
    }

    protected abstract float getRandomizedSize();

    public static class AgeableSizeTypeData extends AgeableTypeData {

        public float size;

        public AgeableSizeTypeData(IVariant type, float size) {
            super(type);
            this.size = size;
        }

        public AgeableSizeTypeData(AgeableMob.AgeableMobGroupData ageable, IVariant type, float size) {
            super(ageable, type);
            this.size = size;
        }
    }

}
