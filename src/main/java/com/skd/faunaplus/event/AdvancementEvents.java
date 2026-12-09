/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 26.1.2 in Fauna Plus. */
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
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

import java.util.List;

/** Fires the advancement triggers that the original mod raised from its common event handler. */
public class AdvancementEvents {

    private static final Identifier SQUIRREL_ADVANCEMENT = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "squirrel_kill_100");

    public static void init() {
        LivingHurtEvent.BUS.addListener(AdvancementEvents::onIncomingDamage);
        LivingDeathEvent.BUS.addListener(AdvancementEvents::onDeath);
        PlayerInteractEvent.RightClickBlock.BUS.addListener(AdvancementEvents::onRightClickBlock);
    }

    private static boolean isBear(LivingEntity entity) {
        return entity instanceof EntityBear || entity instanceof EntityBearNeutral || entity instanceof PolarBear;
    }

    public static void onIncomingDamage(LivingHurtEvent event) {
        if (event.getSource().getEntity() instanceof ServerPlayer player && isBear(event.getEntity()) && player.getMainHandItem().isEmpty()) {
            ModTriggers.fire(player, "punch_bear");
        }
    }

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
        int kills = ModAttachments.SQUIRREL_KILLS.get(player) + 1;
        if (kills > 100) {
            kills = 1;
        }
        ModAttachments.SQUIRREL_KILLS.set(player, kills);
        if (kills == 100) {
            ModTriggers.fire(player, "squirrel_kill_100");
        }
    }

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
