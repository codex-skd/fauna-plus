/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.entity.util.EntityUtil;
import com.skd.faunaplus.entity.util.abstracts.EntityAnimalWithSelectiveTypes;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.BiomeTypes;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;

import java.util.Set;

public class EntityBadger extends EntityAnimalWithSelectiveTypes implements Enemy {

    private static final String[] SAVANNA_TYPES = new String[] { "honey" };
    private static final String[] FOREST_TYPES = new String[] { "european" };
    private static final String[] CONIFEROUS_TYPES = new String[] { "american" };
    private static final String[] ALL_TYPES = new String[] { "american", "european", "honey" };

    public EntityBadger(EntityType<? extends EntityBadger> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        if (!this.isBaby() && this.level().getDifficulty() != Difficulty.PEACEFUL) {
            // TODO(badger-dirt): later
            this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 0.5D, true));
        }
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.4D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 6.0F));
        if (!this.isBaby() && this.level().getDifficulty() != Difficulty.PEACEFUL) {
            this.targetSelector.addGoal(0, new HurtByTargetGoal(this));
            this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Animal.class, 90, true, true, (LivingEntity in) -> in instanceof Chicken || in instanceof EntityPheasant || (in instanceof Animal && in.isBaby() && !(in instanceof EntityBadger))));
        }
    }

    @Override
    protected EntityBadger getBaseChild() {
        return new EntityBadger(this.getContainer().getEntityType(), this.level());
    }

    @Override
    public String[] getTypesFor(ResourceKey<Biome> biomeKey, Biome biome, Set<BiomeTypes.Type> types, MobSpawnType reason) {
        if(types.contains(BiomeTypes.SAVANNA)) {
            return SAVANNA_TYPES;
        } else if(types.contains(BiomeTypes.FOREST) && !types.contains(BiomeTypes.CONIFEROUS)) {
            return FOREST_TYPES;
        } else if(types.contains(BiomeTypes.CONIFEROUS)) {
            return CONIFEROUS_TYPES;
        } else {
            return ALL_TYPES;
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, SpawnGroupData livingdata) {
        return EntityUtil.childChance(this, reason, super.finalizeSpawn(world, difficulty, reason, livingdata), 0.25F);
    }

    @Override
    public EntityTypeContainer<EntityBadger> getContainer() {
        return ModEntities.BADGER;
    }


    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

}
