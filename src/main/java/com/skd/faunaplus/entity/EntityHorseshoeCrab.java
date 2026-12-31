/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.entity.util.EntityUtil;
import com.skd.faunaplus.entity.util.abstracts.EntityCrabLikeBase;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.init.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

public class EntityHorseshoeCrab extends EntityCrabLikeBase {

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
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    protected EntityHorseshoeCrab getBaseChild() {
        return getContainer().getEntityType().create(this.level());
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, SpawnGroupData livingdata, CompoundTag dataTag) {
        return EntityUtil.childChance(this, reason, super.finalizeSpawn(world, difficulty, reason, livingdata, dataTag), 0.25F);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.bloodLeft = compound.getInt("BloodLeft");
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("BloodLeft", this.bloodLeft);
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
