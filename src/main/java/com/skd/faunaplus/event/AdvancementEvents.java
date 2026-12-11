package com.skd.faunaplus.event;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.EntityBear;
import com.skd.faunaplus.entity.EntityBearNeutral;
import com.skd.faunaplus.entity.EntityCrab;
import com.skd.faunaplus.entity.EntityOctopus;
import com.skd.faunaplus.entity.EntitySquirrel;
import com.skd.faunaplus.init.ModAttachments;
import com.skd.faunaplus.init.ModTriggers;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

/** Fires the advancement triggers that the original mod raised from its common event handler.
 *  Ported to Fabric callbacks: {@code LivingIncomingDamageEvent} -> {@code ALLOW_DAMAGE},
 *  {@code LivingDeathEvent} -> {@code AFTER_DEATH}, {@code RightClickBlock} -> {@code UseBlockCallback}. */
public class AdvancementEvents {

    private static final Identifier SQUIRREL_ADVANCEMENT = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "squirrel_kill_100");

    private static boolean isBear(LivingEntity entity) {
        return entity instanceof EntityBear || entity instanceof EntityBearNeutral || entity instanceof PolarBear;
    }

    public static void register() {
        ServerLivingEntityEvents.ALLOW_DAMAGE.register(AdvancementEvents::onIncomingDamage);
        ServerLivingEntityEvents.AFTER_DEATH.register(AdvancementEvents::onDeath);
        UseBlockCallback.EVENT.register(AdvancementEvents::onRightClickBlock);
    }

    private static boolean onIncomingDamage(LivingEntity entity, DamageSource source, float amount) {
        if (source.getEntity() instanceof ServerPlayer player && isBear(entity) && player.getMainHandItem().isEmpty()) {
            ModTriggers.fire(player, "punch_bear");
        }
        return true;
    }

    private static void onDeath(LivingEntity entity, DamageSource source) {
        if (!(source.getDirectEntity() instanceof ServerPlayer player)) {
            if (source.getEntity() instanceof EntityOctopus octopus && octopus.friend != null) {
                Player friend = octopus.level().getPlayerByUUID(octopus.friend);
                if (friend instanceof ServerPlayer serverPlayer && friend.getKillCredit() == entity) {
                    ModTriggers.fire(serverPlayer, "octopus_save_player");
                }
            }
            return;
        }
        if (isBear(entity)) {
            if (player.getMainHandItem().isEmpty()) {
                ModTriggers.fire(player, "punch_bear_death");
            }
        } else if (entity instanceof EntitySquirrel) {
            countSquirrelKill(player);
        }
    }

    private static void countSquirrelKill(ServerPlayer player) {
        AdvancementHolder holder = player.level().getServer().getAdvancements().get(SQUIRREL_ADVANCEMENT);
        if (holder != null && player.getAdvancements().getOrStartProgress(holder).isDone()) {
            return;
        }
        int kills = player.getAttachedOrCreate(ModAttachments.SQUIRREL_KILLS, () -> 0) + 1;
        if (kills > 100) {
            kills = 1;
        }
        player.setAttached(ModAttachments.SQUIRREL_KILLS, kills);
        if (kills == 100) {
            ModTriggers.fire(player, "squirrel_kill_100");
        }
    }

    private static InteractionResult onRightClickBlock(Player player, Level world, InteractionHand hand, BlockHitResult hitResult) {
        if (!(player instanceof ServerPlayer serverPlayer) || !world.getBlockState(hitResult.getBlockPos()).is(Blocks.JUKEBOX)) {
            return InteractionResult.PASS;
        }
        BlockEntity be = world.getBlockEntity(hitResult.getBlockPos());
        if (!(be instanceof JukeboxBlockEntity jukebox)) {
            return InteractionResult.PASS;
        }
        boolean added = jukebox.getTheItem().isEmpty();
        ItemStack disc = added ? serverPlayer.getItemInHand(hand) : jukebox.getTheItem();
        if (disc.has(DataComponents.JUKEBOX_PLAYABLE)) {
            onDiscUse(added, serverPlayer);
        }
        return InteractionResult.PASS;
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
