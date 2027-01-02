/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.util;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.imdlib.entity.EntityRegistrarHandler;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

import java.util.function.Function;
import java.util.function.Supplier;

public class EntityRegistrarHandlerBAP extends EntityRegistrarHandler {

    public EntityRegistrarHandlerBAP() {
        super(FaunaPlus.MODID);
    }

    public <T extends TamableAnimal> EntityTypeContainerBAPTameable<T> addTame(Class<T> entityClass, EntityType.EntityFactory<T> factory, String name, Supplier<AttributeSupplier.Builder> attributeMap, Function<EntityTypeContainerBAPTameable.Builder<T>, EntityTypeContainerBAPTameable.Builder<T>> transformer) {
        return add(transformer.apply(EntityTypeContainerBAPTameable.Builder.create(entityClass, factory, name, attributeMap, modid)));
    }
}
