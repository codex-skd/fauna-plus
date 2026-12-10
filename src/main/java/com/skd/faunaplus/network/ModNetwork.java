/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.network;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.EntityCoyote;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

import java.util.Map;
import java.util.stream.Collectors;

public class ModNetwork {

    private static SimpleChannel CHANNEL;

    public static void init(IEventBus modBus) {
        CHANNEL = ChannelBuilder
                .named(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "main"))
                .networkProtocolVersion(1)
                .simpleChannel();
        CHANNEL.messageBuilder(ClientConfigurationPacket.class)
                .direction(PacketFlow.CLIENTBOUND)
                .codec(ClientConfigurationPacket.STREAM_CODEC)
                .consumerMainThread((payload, context) -> ClientConfigurationPacket.handle(payload))
                .add();
        MinecraftForge.EVENT_BUS.addListener(ModNetwork::onPlayerJoin);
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
