/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.bus.BusGroup;

/**
 * Forge has no data attachments; the squirrel kill counter is stored in the
 * player's persistent NBT (survives death, matching NeoForge copyOnDeath).
 */
public class ModAttachments {

    private static final String PERSIST_KEY = "PlayerPersistTag";
    private static final String SQUIRREL_KILLS_KEY = FaunaPlus.MODID + ":squirrel_kills";

    /** Squirrel kills counter for the squirrel_kill_100 advancement (cycles 1..100). */
    public static final SquirrelKillsAttachment SQUIRREL_KILLS = new SquirrelKillsAttachment();

    /** No-op on Forge: there is no attachment type registry to register with. */
    public static void init(BusGroup bus) {
    }

    public static class SquirrelKillsAttachment {

        public int get(Player player) {
            CompoundTag persist = player.getPersistentData().getCompound(PERSIST_KEY).orElseGet(CompoundTag::new);
            return persist.getInt(SQUIRREL_KILLS_KEY).orElse(0);
        }

        public void set(Player player, int kills) {
            CompoundTag root = player.getPersistentData();
            CompoundTag persist = root.getCompound(PERSIST_KEY).orElseGet(CompoundTag::new);
            persist.putInt(SQUIRREL_KILLS_KEY, kills);
            root.put(PERSIST_KEY, persist);
        }

        public void set(Entity entity, int kills) {
            if (entity instanceof Player player) {
                set(player, kills);
            }
        }
    }
}
