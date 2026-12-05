/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.util.EntityUtil;
import com.skd.faunaplus.entity.util.abstracts.EntityAnimalEatsGrassWithTypes;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.variant.EntityVariant;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Calendar;

public class EntityDeer extends EntityAnimalEatsGrassWithTypes {
    public static final EntityDataAccessor<String> VARIANT_DATA_KEY = SynchedEntityData.defineId(EntityDeer.class, EntityDataSerializers.STRING);


    public EntityDeer(EntityType<? extends EntityDeer> entityType, Level worldIn) {
        super(entityType, worldIn, 6);
    }

    @Override
    public int getEatTime() {
        return eatTimer;
    }

    @Override
    public void handleEntityEvent(byte id) {
        if(id == 10) {
            this.eatTimer = 40;
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public void baseTick() {
        super.baseTick();
        if(this.level().isClientSide()) {
            this.eatTimer = Math.max(0, this.eatTimer - 1);
        }
    }

    @Override
    public boolean isFood(ItemStack stack) {
        Item i = stack.getItem();
        return i == Items.WHEAT || i == Items.CARROT || i == Items.GOLDEN_CARROT ||  i == Items.APPLE || i == Items.GOLDEN_APPLE;
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return 4;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.SHEEP_STEP, 0.15F, 1.0F);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BreedGoal(this, 0.45D));
        this.goalSelector.addGoal(2, new PanicGoal(this, 0.65D));
        ItemLike[] temptItems = new ItemLike[] {Items.APPLE, Items.GOLDEN_APPLE, Items.CARROT, Items.CARROT_ON_A_STICK, Items.GOLDEN_CARROT, Items.WHEAT};
        this.goalSelector.addGoal(3, new TemptGoal(this, 0.45D, Ingredient.of(temptItems), false));
        this.goalSelector.addGoal(4, new AvoidEntityGoal<>(this, Player.class, 20, 0.55D, 0.7D));
        this.goalSelector.addGoal(5, new FollowParentGoal(this, 1D));
        // Eat Grass at Priority 6
        this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.45D));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    @Override
    public void ate() {
        super.ate();
        this.ageUp(60);
    }

    @Override
    public void die(DamageSource cause) {
        super.die(cause);
        this.doHeadDrop();
    }

    @Override
    protected EntityDeer getBaseChild() {
        return getContainer().getEntityType().create(this.level(), EntitySpawnReason.BREEDING);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData livingdata) {
        return EntityUtil.childChance(this, reason, super.finalizeSpawn(world, difficulty, reason, livingdata), 0.25F);
    }

    @Override
    public EntityTypeContainer<EntityDeer> getContainer() {
        return ModEntities.DEER;
    }

    @Override
    public IVariant getRandomType() {
        int[] validTypes = new int[] { 1, 2, 3, 4 };
        int r = validTypes[this.getRandom().nextInt(validTypes.length)];
        if(r > 2) {
            r = validTypes[this.getRandom().nextInt(validTypes.length)];
        }
        if(r > 2) {
            r = validTypes[this.getRandom().nextInt(validTypes.length)];
        }
        return this.getContainer().getVariantForName(String.valueOf(r)).orElse(super.getRandomType());
    }

    public static class EntityDeerVariant extends EntityVariant {

        public static boolean isChristmas = false;

        static {
            Calendar calendar = Calendar.getInstance();

            if(calendar.get(Calendar.MONTH) + 1 == 12 && calendar.get(Calendar.DATE) >= 24 && calendar.get(Calendar.DATE) <= 26) {
                isChristmas = true;
            }
        }

        private final Identifier christmasTexture;

        public EntityDeerVariant(String nameTexture) {
            super(FaunaPlus.MODID, nameTexture, "deer_" + nameTexture);
            this.christmasTexture = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/deer_" + nameTexture + "_christmas.png");
        }

        @Override
        public Identifier getTexture(Entity entity) {
            return isChristmas ? christmasTexture : texture;
        }

    }

}
