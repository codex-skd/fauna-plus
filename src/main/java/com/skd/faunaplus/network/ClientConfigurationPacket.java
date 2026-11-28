/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.network;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.EntityCoyote;
import com.skd.faunaplus.entity.util.EntityTypeContainerBAPTameable;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public record ClientConfigurationPacket(boolean coyotesHostileDaytime, Map<String, String[]> tameItems) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<ClientConfigurationPacket> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "client_configuration"));
    public static final StreamCodec<FriendlyByteBuf, ClientConfigurationPacket> STREAM_CODEC = StreamCodec.of(ClientConfigurationPacket::encode, ClientConfigurationPacket::decode);

    public static void encode(FriendlyByteBuf buf, ClientConfigurationPacket pkt) {
        buf.writeBoolean(ModEntities.COYOTE.getCustomConfiguration().getBoolean(EntityCoyote.HOSTILE_DAYTIME_KEY));
        buf.writeInt(pkt.tameItems.size());
        for (String key : pkt.tameItems.keySet()) {
            buf.writeInt(key.length());
            buf.writeCharSequence(key, StandardCharsets.UTF_8);
            String[] items = pkt.tameItems.get(key);
            if (items != null) {
                buf.writeInt(items.length);
                for (String value : items) {
                    buf.writeInt(value.length());
                    buf.writeCharSequence(value, StandardCharsets.UTF_8);
                }
            } else {
                buf.writeInt(0);
            }
        }
    }

    public static ClientConfigurationPacket decode(FriendlyByteBuf buf) {
        boolean coyoteHostile = buf.readBoolean();
        Map<String, String[]> tames = new HashMap<>();
        int mapSize = buf.readInt();
        for (int l = 0; l < mapSize; l++) {
            int keyL = buf.readInt();
            String key = String.valueOf(buf.readCharSequence(keyL, StandardCharsets.UTF_8));
            int tameItemSize = buf.readInt();
            String[] value = new String[tameItemSize];
            for (int i = 0; i < tameItemSize; i++) {
                int valueL = buf.readInt();
                value[i] = String.valueOf(buf.readCharSequence(valueL, StandardCharsets.UTF_8));
            }
            tames.put(key, value);
        }
        return new ClientConfigurationPacket(coyoteHostile, tames);
    }

    public static void handle(ClientConfigurationPacket msg) {
        EntityCoyote.client_hostile_override = msg.coyotesHostileDaytime;
        for (String key : msg.tameItems.keySet()) {
            String[] items = msg.tameItems.get(key);
            EntityTypeContainer<?> container = ModEntities.H.getEntityTypeContainer(key);
            if (container instanceof EntityTypeContainerBAPTameable) {
                EntityTypeContainerBAPTameable<?> cont2 = (EntityTypeContainerBAPTameable<?>) container;
                cont2.setTameItems(items);
            }
        }
    }

    @Override
    public CustomPacketPayload.Type<ClientConfigurationPacket> type() {
        return TYPE;
    }

}
