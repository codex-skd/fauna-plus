package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.advancement.CustomTrigger;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTriggers {

    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(BuiltInRegistries.TRIGGER_TYPES, FaunaPlus.MODID);

    public static final DeferredHolder<CriterionTrigger<?>, CustomTrigger> CUSTOM = TRIGGERS.register("custom", CustomTrigger::new);

    public static void init(IEventBus bus) {
        TRIGGERS.register(bus);
    }

    public static void fire(Entity entity, String id) {
        if(entity instanceof ServerPlayer player) {
            CUSTOM.get().trigger(player, id);
        }
    }
}
