/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.entity.util.abstracts.EntityAnimalWithTypes;
import com.skd.faunaplus.entity.util.abstracts.EntityCrocidilian;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class EntityAlligator extends EntityCrocidilian {

    public EntityAlligator(EntityType<? extends EntityAlligator> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public EntityTypeContainer<? extends EntityAnimalWithTypes> getContainer() {
        return ModEntities.ALLIGATOR;
    }

    @Override
    public IVariant getRandomType() {
        if(this.getRandom().nextFloat() <= 0.125F) {
            return getContainer().getVariantForName("albino").orElse(null);
        }
        return getContainer().getVariantForName("american").orElse(null);
    }
}
