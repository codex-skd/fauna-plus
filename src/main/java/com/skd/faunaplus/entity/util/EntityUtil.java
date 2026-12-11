/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity.util;

import com.skd.faunaplus.imdlib.entity.interfaces.IVariantTypes;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;

public class EntityUtil {

    public static SpawnGroupData childChance(AgeableMob e, EntitySpawnReason reason, SpawnGroupData livingdata, float chance) {
        if(livingdata instanceof IVariantTypes.AgeableTypeData) {
            ((IVariantTypes.AgeableTypeData) livingdata).setBabySpawnChance(chance);
        }
        return livingdata;
    }

    // NOTE(port): replaces NeoForge EventHooks.canEntityGrief (mob griefing gamerule check).
    // 26.3 moved the gamerule accessor to ServerLevel#getGameRules.
    public static boolean canEntityGrief(Level level, Mob mob) {
        return level instanceof ServerLevel serverLevel && serverLevel.getGameRules().get(GameRules.MOB_GRIEFING);
    }

}
