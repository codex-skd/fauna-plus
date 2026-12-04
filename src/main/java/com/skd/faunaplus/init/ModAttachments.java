/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.mojang.serialization.Codec;
import com.skd.faunaplus.FaunaPlus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModAttachments {

    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, FaunaPlus.MODID);

    /** Squirrels killed by a player, cycles 1..100 for the squirrel_kill_100 advancement. */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> SQUIRREL_KILLS = ATTACHMENTS.register("squirrel_kills",
            () -> AttachmentType.builder(() -> 0).serialize(Codec.INT.fieldOf("squirrel_kills")).copyOnDeath().build());

    public static void init(IEventBus bus) {
        ATTACHMENTS.register(bus);
    }
}
