/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.entity.projectile;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public abstract class EntityModEgg extends ThrowableItemProjectile {

    public EntityModEgg(EntityType<? extends EntityModEgg> entityType, Level level) {
        super(entityType, level);
    }

    public EntityModEgg(EntityType<? extends EntityModEgg> entityType, Level level, LivingEntity thrower) {
        super(entityType, level);
        this.setPos(thrower.getX(), thrower.getEyeY() - 0.1F, thrower.getZ());
        this.setOwner(thrower);
    }

    public EntityModEgg(EntityType<? extends EntityModEgg> entityType, Level level, double x, double y, double z) {
        super(entityType, level);
        this.setPos(x, y, z);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if(id == 3) {
            ItemStack stack = this.getItem();
            if (stack.isEmpty()) {
                stack = new ItemStack(this.getDefaultItem());
            }
            for(int i = 0; i < 8; ++i) {
                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromNonEmptyStack(stack)), this.getX(), this.getY(), this.getZ(), ((double) this.random.nextFloat() - 0.5D) * 0.08D, ((double) this.random.nextFloat() - 0.5D) * 0.08D, ((double) this.random.nextFloat() - 0.5D) * 0.08D);
            }
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    protected void onHit(HitResult result) {
        if(result instanceof EntityHitResult) {
            ((EntityHitResult) result).getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 0.0F);
        }

        if(!this.level().isClientSide()) {
            if(this.random.nextInt(8) == 0) {
                int i = 1;
                if(this.random.nextInt(32) == 0) {
                    i = 4;
                }
                for(int j = 0; j < i; ++j) {
                    this.level().addFreshEntity(this.createEntity());
                }
            }
            this.level().broadcastEntityEvent(this, (byte) 3);
            this.discard();
        }
    }

    protected abstract Entity createEntity();

}
