/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import com.skd.faunaplus.entity.util.EntityUtil;
import com.skd.faunaplus.entity.util.abstracts.EntityCrabLikeBase;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.init.ModItems;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

public class EntityHorseshoeCrab extends EntityCrabLikeBase {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntityHorseshoeCrab.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<Boolean> FROM_CONTAINER_DATA_KEY = SynchedEntityData.defineId(EntityHorseshoeCrab.class, EntityDataSerializers.BOOLEAN);


    private int bloodLeft = this.random.nextInt(3) + 3;

    public EntityHorseshoeCrab(EntityType<? extends EntityHorseshoeCrab> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 20F, 0.44F, 0.55F));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.3D));
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if(player.getItemInHand(hand).getItem() == Items.GLASS_BOTTLE && this.bloodLeft > 0) {
            this.hurt(this.damageSources().playerAttack(player), 1.3F);
            this.bloodLeft--;
            if(this.bloodLeft == 0 && this.getHealth() >= 0F) {
                this.hurt(this.damageSources().playerAttack(player), this.getHealth() * 10F);
            }
            player.getItemInHand(hand).shrink(1);
            player.addItem(new ItemStack(ModItems.HORSESHOE_CRAB_BLOOD.get()));
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    protected EntityHorseshoeCrab getBaseChild() {
        return getContainer().getEntityType().create(this.level(), EntitySpawnReason.BREEDING);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        return EntityUtil.childChance(this, reason, super.finalizeSpawn(world, difficulty, reason, livingdata), 0.25F);
    }

    @Override
    public void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.bloodLeft = input.getIntOr("BloodLeft", 3);
    }

    @Override
    public void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("BloodLeft", this.bloodLeft);
    }

    @Override
    public EntityTypeContainer<EntityHorseshoeCrab> getContainer() {
        return ModEntities.HORSESHOE_CRAB;
    }

    @Override
    public EntityTypeContainerContainable<?, ?> getContainableContainer() {
        return ModEntities.HORSESHOE_CRAB;
    }
}
