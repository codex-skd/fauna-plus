package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.advancement.CustomTrigger;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;

public class ModTriggers {

    public static final RegistrySupplier<CustomTrigger> CUSTOM =
            IMDLib.getRegistry(Registries.TRIGGER_TYPE).register(
                    ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "custom"), CustomTrigger::new);

    public static void init() {
        // Ensures the class is loaded (and its triggers registered) at mod init time.
    }

    public static void fire(Entity entity, String id) {
        if(entity instanceof ServerPlayer player) {
            CUSTOM.get().trigger(player, id);
        }
    }
}
