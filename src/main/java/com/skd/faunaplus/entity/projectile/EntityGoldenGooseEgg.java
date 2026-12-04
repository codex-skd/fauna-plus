/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity.projectile;

import com.skd.faunaplus.entity.EntityGoose;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.init.ModItems;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class EntityGoldenGooseEgg extends EntityModEgg {

    public EntityGoldenGooseEgg(EntityType<? extends EntityGoldenGooseEgg> entityType, Level level) {
        super(entityType, level);
    }

    public EntityGoldenGooseEgg(EntityType<? extends EntityGoldenGooseEgg> entityType, Level level, LivingEntity thrower) {
        super(entityType, level, thrower);
    }

    public EntityGoldenGooseEgg(EntityType<? extends EntityGoldenGooseEgg> entityType, Level level, double x, double y, double z) {
        super(entityType, level, x, y, z);
    }

    @Override
    public Item getDefaultItem() {
        return ModItems.GOLDEN_GOOSE_EGG.get();
    }

    @Override
    protected Entity createEntity() {
        EntityGoose goose = ModEntities.GOOSE.getEntityType().create(this.level(), EntitySpawnReason.TRIGGERED);
        goose.setAge(-24000);
        goose.snapTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
        goose.setType("1");
        return goose;
    }

}
