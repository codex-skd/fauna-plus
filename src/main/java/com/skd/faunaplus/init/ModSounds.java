/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, FaunaPlus.MODID);

    public static final RegistryObject<SoundEvent> GOOSE_AMBIENT = SOUND_EVENTS.register("entity.goose.ambient", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "entity.goose.ambient")));
    public static final RegistryObject<SoundEvent> GOOSE_HURT = SOUND_EVENTS.register("entity.goose.hurt", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "entity.goose.hurt")));
    public static final RegistryObject<SoundEvent> GOOSE_DEATH = SOUND_EVENTS.register("entity.goose.death", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "entity.goose.death")));
    public static final RegistryObject<SoundEvent> WALRUS_TUNE = SOUND_EVENTS.register("walrus.tune", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "walrus.tune")));

    public static void init(BusGroup bus) {
        SOUND_EVENTS.register(bus);
    }

}
