/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.mojang.serialization.Codec;
import com.skd.faunaplus.FaunaPlus;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.ResourceLocation;

public class ModAttachments {

    /** Squirrels killed by a player, cycles 1..100 for the squirrel_kill_100 advancement. */
    public static final AttachmentType<Integer> SQUIRREL_KILLS = AttachmentRegistry.<Integer>builder()
            .initializer(() -> 0)
            .persistent(Codec.INT)
            .copyOnDeath()
            .buildAndRegister(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "squirrel_kills"));

    public static void init() {
        // Ensures the class is loaded (and its attachments registered) at mod init time.
    }
}
