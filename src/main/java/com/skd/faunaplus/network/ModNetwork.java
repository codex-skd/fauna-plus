/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.network;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.EntityCoyote;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.network.Channel;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;

import java.util.Map;
import java.util.stream.Collectors;

public class ModNetwork {

    private static final Channel<CustomPacketPayload> CHANNEL = ChannelBuilder
            .named(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "main"))
            .networkProtocolVersion(1)
            .payloadChannel()
            .any()
            .clientbound()
            .add(ClientConfigurationPacket.TYPE, ClientConfigurationPacket.STREAM_CODEC,
                    (payload, context) -> context.enqueueWork(() -> ClientConfigurationPacket.handle(payload)))
            .build();

    public static void init(net.minecraftforge.eventbus.api.bus.BusGroup modBus) {
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(ModNetwork::onPlayerJoin);
    }

    private static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Map<String, String[]> tameItems = ModEntities.getEntities().values().stream()
                .filter(c -> c instanceof EntityTypeContainerBAPTameable)
                .map(c -> (EntityTypeContainerBAPTameable<?>) c)
                .collect(Collectors.toMap(EntityTypeContainer::getEntityName, EntityTypeContainerBAPTameable::getTameItems));
        CHANNEL.send(new ClientConfigurationPacket(ModEntities.COYOTE.getCustomConfiguration().getBoolean(EntityCoyote.HOSTILE_DAYTIME_KEY), tameItems),
                PacketDistributor.PLAYER.with(player));
    }

}
