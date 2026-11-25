/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.EntityPheasant;
import com.skd.faunaplus.imdlib.entity.EntityRegistrarHandler;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.BiomeTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.LinkedHashMap;

public class ModEntities {

    private static final EntityRegistrarHandler H = new EntityRegistrarHandler(FaunaPlus.MODID);

    public static final EntityTypeContainer<EntityPheasant> PHEASANT = H.add(EntityPheasant.class, EntityPheasant::new, "pheasant", () -> Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 4.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.25D), b -> b
            .spawn(MobCategory.CREATURE, 12, 1, 3)
            .defaultPlacement(Mob::checkMobSpawnRules)
            .egg(0x8e6b0b, 0xd8af3c)
            .size(1F, 1F)
            .biomesOverworld(BiomeTypes.FOREST, BiomeTypes.PLAINS, BiomeTypes.SAVANNA)
            .variants(2));

    public static LinkedHashMap<String, EntityTypeContainer<? extends Mob>> getEntities() {
        return H.ENTITIES;
    }

    public static void init() {
        H.init();
    }

}
