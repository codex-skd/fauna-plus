/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity.util.abstracts;

import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.interfaces.IContainerEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public abstract class EntityTameableBetterAnimalsPlus extends TamableAnimal implements IContainerEntity<EntityTameableBetterAnimalsPlus> {

    protected EntityTameableBetterAnimalsPlus(EntityType<? extends EntityTameableBetterAnimalsPlus> type, Level world) {
        super(type, world);
    }

    @Override
    public boolean canAttack(LivingEntity livingEntity) {
        LivingEntity owner = this.getOwner();
        return super.canAttack(livingEntity) && (owner == null || (!(livingEntity instanceof TamableAnimal) || !owner.equals(((TamableAnimal) livingEntity).getOwner())));
    }

    @Override
    public void tick() {
        super.tick();
        if(!this.level().isClientSide && this.isInSittingPose() != this.isOrderedToSit()) {
            this.setInSittingPose(this.isOrderedToSit());
        }
    }

    public boolean isTamingItem(Item item) {
        EntityTypeContainer<?> container = getContainer();
        if(container instanceof EntityTypeContainerBAPTameable<?>) {
            String[] items = ((EntityTypeContainerBAPTameable<?>) container).getTameItems();
            if(items == null) {
                return false;
            }
            String id = BuiltInRegistries.ITEM.getKey(item).toString();
            for(String itemsId : items) {
                if(itemsId.startsWith("#")) {
                    if(item.builtInRegistryHolder().is(TagKey.create(Registries.ITEM, ResourceLocation.parse(itemsId.substring(1))))) {
                        return true;
                    }
                } else if(id.equals(itemsId)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double range) {
        return despawn(range);
    }

    @Override
    public EntityTameableBetterAnimalsPlus getImplementation() {
        return this;
    }

}
