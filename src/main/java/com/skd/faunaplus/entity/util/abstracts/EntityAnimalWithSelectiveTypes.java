/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity.util.abstracts;

import com.skd.faunaplus.imdlib.entity.interfaces.ISelectiveVariantTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public abstract class EntityAnimalWithSelectiveTypes extends EntityAnimalWithTypes implements ISelectiveVariantTypes<EntityAnimalWithTypes> {

    public EntityAnimalWithSelectiveTypes(EntityType<? extends EntityAnimalWithSelectiveTypes> type, Level world) {
        super(type, world);
    }

}
