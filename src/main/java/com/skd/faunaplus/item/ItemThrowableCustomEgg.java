/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.item;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class ItemThrowableCustomEgg<T extends ThrowableItemProjectile> extends Item implements ProjectileItem {

    private final Supplier<EntityType<? extends T>> typeSupplier;
    private final ThrownFactory<T> thrownFactory;
    private final PositionFactory<T> positionFactory;

    public ItemThrowableCustomEgg(Properties properties, Supplier<EntityType<? extends T>> typeSupplier, ThrownFactory<T> thrownFactory, PositionFactory<T> positionFactory) {
        super(properties.stacksTo(16));
        this.typeSupplier = typeSupplier;
        this.thrownFactory = thrownFactory;
        this.positionFactory = positionFactory;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if(!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.EGG_THROW, SoundSource.PLAYERS, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
        if(!level.isClientSide) {
            T projectile = this.thrownFactory.create(this.typeSupplier.get(), level, player);
            projectile.setItem(stack.copyWithCount(1));
            projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
            level.addFreshEntity(projectile);
        }
        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public Projectile asProjectile(Level level, Position position, ItemStack stack, Direction direction) {
        T projectile = this.positionFactory.create(this.typeSupplier.get(), level, position.x(), position.y(), position.z());
        projectile.setItem(stack.copyWithCount(1));
        return projectile;
    }

    public interface ThrownFactory<T extends ThrowableItemProjectile> {
        T create(EntityType<? extends T> type, Level level, LivingEntity thrower);
    }

    public interface PositionFactory<T extends ThrowableItemProjectile> {
        T create(EntityType<? extends T> type, Level level, double x, double y, double z);
    }

}
