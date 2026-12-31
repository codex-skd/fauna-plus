package com.skd.faunaplus.event;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.EntityBear;
import com.skd.faunaplus.entity.EntityBearNeutral;
import com.skd.faunaplus.entity.EntityCrab;
import com.skd.faunaplus.entity.EntityOctopus;
import com.skd.faunaplus.entity.EntitySquirrel;
import com.skd.faunaplus.init.ModAttachments;
import com.skd.faunaplus.init.ModTriggers;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.util.List;

/** Fires the advancement triggers that the original mod raised from its common event handler. */
@EventBusSubscriber(modid = FaunaPlus.MODID)
public class AdvancementEvents {

    private static final Identifier SQUIRREL_ADVANCEMENT = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "squirrel_kill_100");

    private static boolean isBear(LivingEntity entity) {
        return entity instanceof EntityBear || entity instanceof EntityBearNeutral || entity instanceof PolarBear;
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (event.getSource().getEntity() instanceof ServerPlayer player && isBear(event.getEntity()) && player.getMainHandItem().isEmpty()) {
            ModTriggers.fire(player, "punch_bear");
        }
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        DamageSource source = event.getSource();
        if (source.getDirectEntity() instanceof ServerPlayer player) {
            if (isBear(entity)) {
                if (player.getMainHandItem().isEmpty()) {
                    ModTriggers.fire(player, "punch_bear_death");
                }
            } else if (entity instanceof EntitySquirrel) {
                countSquirrelKill(player);
            }
        } else if (source.getEntity() instanceof EntityOctopus octopus && octopus.friend != null) {
            Player friend = octopus.level().getPlayerByUUID(octopus.friend);
            if (friend instanceof ServerPlayer serverPlayer && friend.getKillCredit() == entity) {
                ModTriggers.fire(serverPlayer, "octopus_save_player");
            }
        }
    }

    private static void countSquirrelKill(ServerPlayer player) {
        AdvancementHolder holder = player.level().getServer().getAdvancements().get(SQUIRREL_ADVANCEMENT);
        if (holder != null && player.getAdvancements().getOrStartProgress(holder).isDone()) {
            return;
        }
        int kills = player.getData(ModAttachments.SQUIRREL_KILLS) + 1;
        if (kills > 100) {
            kills = 1;
        }
        player.setData(ModAttachments.SQUIRREL_KILLS, kills);
        if (kills == 100) {
            ModTriggers.fire(player, "squirrel_kill_100");
        }
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || !player.level().getBlockState(event.getPos()).is(Blocks.JUKEBOX)) {
            return;
        }
        BlockEntity be = player.level().getBlockEntity(event.getPos());
        if (!(be instanceof JukeboxBlockEntity jukebox)) {
            return;
        }
        boolean added = jukebox.getTheItem().isEmpty();
        ItemStack disc = added ? event.getItemStack() : jukebox.getTheItem();
        if (disc.has(DataComponents.JUKEBOX_PLAYABLE)) {
            onDiscUse(added, player);
        }
    }

    private static void onDiscUse(boolean added, ServerPlayer player) {
        if (added) {
            List<EntityCrab> crabs = player.level().getEntitiesOfClass(EntityCrab.class, player.getBoundingBox().inflate(50));
            if (!crabs.isEmpty()) {
                ModTriggers.fire(player, "crab_dance");
            }
            crabs.forEach(EntityCrab::crabRave);
        } else {
            player.level().getEntitiesOfClass(EntityCrab.class, player.getBoundingBox().inflate(100)).forEach(EntityCrab::unCrabRave);
        }
    }
}
