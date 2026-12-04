/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, FaunaPlus.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> GOOSE_AMBIENT = SOUND_EVENTS.register("entity.goose.ambient", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "entity.goose.ambient")));
    public static final DeferredHolder<SoundEvent, SoundEvent> GOOSE_HURT = SOUND_EVENTS.register("entity.goose.hurt", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "entity.goose.hurt")));
    public static final DeferredHolder<SoundEvent, SoundEvent> GOOSE_DEATH = SOUND_EVENTS.register("entity.goose.death", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "entity.goose.death")));
    public static final DeferredHolder<SoundEvent, SoundEvent> WALRUS_TUNE = SOUND_EVENTS.register("walrus.tune", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "walrus.tune")));

    public static void init(IEventBus bus) {
        SOUND_EVENTS.register(bus);
    }

}
