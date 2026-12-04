/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity.util.abstracts;

import com.skd.faunaplus.imdlib.entity.interfaces.IVariantTypes;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public abstract class EntityWaterMobWithTypes extends WaterAnimal implements IVariantTypes<EntityWaterMobWithTypes> {

    public EntityWaterMobWithTypes(EntityType<? extends WaterAnimal> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        this.registerTypeKey(builder);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        String variantKey = this.getVariantNameOrEmpty();
        if (variantKey.isEmpty()) {
            variantKey = this.getRandomType().getName();
        }
        output.putString("VariantId", variantKey);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        input.getString("VariantId").ifPresent(this::setType);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        return this.initData(world, reason, super.finalizeSpawn(world, difficulty, reason, livingdata));
    }

    @Override
    public boolean removeWhenFarAway(double range) {
        return despawn(range);
    }

    @Override
    public EntityWaterMobWithTypes getImplementation() {
        return this;
    }

}
