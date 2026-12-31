/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.20.1 in Fauna Plus. */
package com.skd.faunaplus.network;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.EntityCoyote;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Map;
import java.util.stream.Collectors;

public class ModNetwork {

    private static final String PROTOCOL_VERSION = "1";

    private static SimpleChannel CHANNEL;

    public static void init(IEventBus modBus) {
        CHANNEL = NetworkRegistry.newSimpleChannel(
                new ResourceLocation(FaunaPlus.MODID, "main"),
                () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals);
        CHANNEL.messageBuilder(ClientConfigurationPacket.class, 0, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(ClientConfigurationPacket::encode)
                .decoder(ClientConfigurationPacket::decode)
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
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player),
                new ClientConfigurationPacket(ModEntities.COYOTE.getCustomConfiguration().getBoolean(EntityCoyote.HOSTILE_DAYTIME_KEY), tameItems));
    }

}
