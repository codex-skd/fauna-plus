/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity.util;

import com.skd.faunaplus.imdlib.entity.interfaces.IVariantTypes;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;

public class EntityUtil {

    public static SpawnGroupData childChance(AgeableMob e, MobSpawnType reason, SpawnGroupData livingdata, float chance) {
        if(livingdata instanceof IVariantTypes.AgeableTypeData) {
            ((IVariantTypes.AgeableTypeData) livingdata).setBabySpawnChance(chance);
        }
        return livingdata;
    }

    // NOTE(port): replaces NeoForge ForgeEventFactory.getMobGriefingEvent (mob griefing gamerule check).
    public static boolean canEntityGrief(Level level, Mob mob) {
        return level.getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING);
    }

}
