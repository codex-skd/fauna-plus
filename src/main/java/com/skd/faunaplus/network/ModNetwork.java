/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 26.3 in Fauna Plus. */
package com.skd.faunaplus.network;

import com.skd.faunaplus.entity.EntityCoyote;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.init.ModEntities;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.level.ServerPlayer;

import java.util.Map;
import java.util.stream.Collectors;

public class ModNetwork {

    public static void init() {
        PayloadTypeRegistry.clientboundPlay().register(ClientConfigurationPacket.TYPE, ClientConfigurationPacket.STREAM_CODEC);
        ClientPlayNetworking.registerGlobalReceiver(ClientConfigurationPacket.TYPE,
                (payload, context) -> context.client().execute(() -> ClientConfigurationPacket.handle(payload)));
        // Replaces the NeoForge PlayerLoggedInEvent: the client configuration payload is sent on join.
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> sendToPlayer(handler.player));
    }

    private static void sendToPlayer(ServerPlayer player) {
        Map<String, String[]> tameItems = ModEntities.getEntities().values().stream()
                .filter(c -> c instanceof EntityTypeContainerBAPTameable)
                .map(c -> (EntityTypeContainerBAPTameable<?>) c)
                .collect(Collectors.toMap(EntityTypeContainer::getEntityName, EntityTypeContainerBAPTameable::getTameItems));
        ServerPlayNetworking.send(player, new ClientConfigurationPacket(ModEntities.COYOTE.getCustomConfiguration().getBoolean(EntityCoyote.HOSTILE_DAYTIME_KEY), tameItems));
    }

}
