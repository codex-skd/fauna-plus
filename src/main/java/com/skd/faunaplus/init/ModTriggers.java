package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.advancement.CustomTrigger;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTriggers {

    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(BuiltInRegistries.TRIGGER_TYPES.key(), FaunaPlus.MODID);

    public static final RegistryObject<CustomTrigger> CUSTOM = TRIGGERS.register("custom", CustomTrigger::new);

    public static void init(BusGroup bus) {
        TRIGGERS.register(bus);
    }

    public static void fire(Entity entity, String id) {
        if(entity instanceof ServerPlayer player) {
            CUSTOM.get().trigger(player, id);
        }
    }
}
