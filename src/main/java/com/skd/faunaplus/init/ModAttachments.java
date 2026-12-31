/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.IEventBus;

/**
 * Forge 1.21.1 has no data attachments; the squirrel kill counter is stored in the
 * entity's persistent NBT (survives death, matching NeoForge copyOnDeath).
 */
public class ModAttachments {

    private static final String PERSIST_KEY = "PlayerPersistTag";
    private static final String SQUIRREL_KILLS_KEY = FaunaPlus.MODID + ":squirrel_kills";

    /** Squirrel kills counter for the squirrel_kill_100 advancement (cycles 1..100). */
    public static final SquirrelKillsAttachment SQUIRREL_KILLS = new SquirrelKillsAttachment();

    /** No-op on Forge: there is no attachment type registry to register with. */
    public static void init(IEventBus bus) {
    }

    public static class SquirrelKillsAttachment {

        public int get(Player player) {
            return player.getPersistentData().getCompound(PERSIST_KEY).getInt(SQUIRREL_KILLS_KEY);
        }

        public void set(Player player, int kills) {
            CompoundTag root = player.getPersistentData();
            CompoundTag persist = root.getCompound(PERSIST_KEY);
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
