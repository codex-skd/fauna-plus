/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

    public static final RegistrySupplier<SoundEvent> GOOSE_AMBIENT = register("entity.goose.ambient");
    public static final RegistrySupplier<SoundEvent> GOOSE_HURT = register("entity.goose.hurt");
    public static final RegistrySupplier<SoundEvent> GOOSE_DEATH = register("entity.goose.death");
    public static final RegistrySupplier<SoundEvent> WALRUS_TUNE = register("walrus.tune");

    private static RegistrySupplier<SoundEvent> register(String path) {
        return IMDLib.getRegistry(Registries.SOUND_EVENT).register(
                ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, path),
                () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, path)));
    }

    public static void init() {
        // Ensures the class is loaded (and its sounds registered) at mod init time.
    }

}
