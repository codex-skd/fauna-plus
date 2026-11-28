/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.network;

import com.skd.faunaplus.entity.EntityCoyote;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

import java.util.Map;
import java.util.stream.Collectors;

public class ModNetwork {

    public static void init(IEventBus modBus) {
        modBus.addListener(ModNetwork::registerPayloads);
        NeoForge.EVENT_BUS.addListener(PlayerEvent.PlayerLoggedInEvent.class, ModNetwork::onPlayerJoin);
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(ClientConfigurationPacket.TYPE, ClientConfigurationPacket.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> ClientConfigurationPacket.handle(payload)));
    }

    private static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Map<String, String[]> tameItems = ModEntities.getEntities().values().stream()
                .filter(c -> c instanceof EntityTypeContainerBAPTameable)
                .map(c -> (EntityTypeContainerBAPTameable<?>) c)
                .collect(Collectors.toMap(EntityTypeContainer::getEntityName, EntityTypeContainerBAPTameable::getTameItems));
        PacketDistributor.sendToPlayer(player, new ClientConfigurationPacket(ModEntities.COYOTE.getCustomConfiguration().getBoolean(EntityCoyote.HOSTILE_DAYTIME_KEY), tameItems));
    }

}
