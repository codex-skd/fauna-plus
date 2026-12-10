package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.advancement.CustomTrigger;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class ModTriggers {

    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(Registries.TRIGGER_TYPE, FaunaPlus.MODID);

    public static final RegistryObject<CustomTrigger> CUSTOM = TRIGGERS.register("custom", CustomTrigger::new);

    public static void init(IEventBus bus) {
        TRIGGERS.register(bus);
    }

    public static void fire(Entity entity, String id) {
        if(entity instanceof ServerPlayer player) {
            CUSTOM.get().trigger(player, id);
        }
    }
}
