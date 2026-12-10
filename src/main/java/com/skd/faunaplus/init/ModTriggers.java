package com.skd.faunaplus.init;

import com.skd.faunaplus.advancement.CustomTrigger;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.IEventBus;

public class ModTriggers {

    /** 1.20.1 has no criterion trigger registry: triggers register via CriteriaTriggers. */
    public static final CustomTrigger CUSTOM = new CustomTrigger();

    public static void init(IEventBus bus) {
        CriteriaTriggers.register(CUSTOM);
    }

    public static void fire(Entity entity, String id) {
        if(entity instanceof ServerPlayer player) {
            CUSTOM.trigger(player, id);
        }
    }
}
