/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity;

import com.skd.faunaplus.entity.util.abstracts.EntityAnimalWithTypes;
import com.skd.faunaplus.entity.util.abstracts.EntityCrocidilian;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.interfaces.ISelectiveVariantTypes;
import com.skd.faunaplus.imdlib.entity.util.BiomeTypes;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

import java.util.Set;

public class EntityCrocodile extends EntityCrocidilian implements ISelectiveVariantTypes<EntityAnimalWithTypes> {

    private static final String[] ALL_TYPE = {"american", "nile"};
    private static final String[] SAVANNA_TYPE = {"nile"};

    public EntityCrocodile(EntityType<? extends EntityCrocodile> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public EntityTypeContainer<? extends EntityAnimalWithTypes> getContainer() {
        return ModEntities.CROCODILE;
    }

    @Override
    public String[] getTypesFor(ResourceKey<Biome> biomeKey, Biome biome, Set<BiomeTypes.Type> types, MobSpawnType reason) {
        if (types.contains(BiomeTypes.SAVANNA)) {
            return SAVANNA_TYPE;
        } else if (types.contains(BiomeTypes.SWAMP)) {
            return ALL_TYPE;
        }
        return ALL_TYPE;
    }
}
