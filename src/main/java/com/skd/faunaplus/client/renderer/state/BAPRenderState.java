package com.skd.faunaplus.client.renderer.state;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class BAPRenderState extends LivingEntityRenderState {

    public Entity entity;
    public ItemStack mainHandItem = ItemStack.EMPTY;
    public final ItemStackRenderState mainHandItemState = new ItemStackRenderState();
    // 26.1.2 render states no longer carry the partial tick; captured at extract time like NeoForge's state field.
    public float partialTick;

    public float limbSwing() {
        return this.walkAnimationPos;
    }

    public float limbSwingAmount() {
        return this.walkAnimationSpeed;
    }

    public float ageInTicks() {
        return this.ageInTicks;
    }

    public float netHeadYaw() {
        return this.yRot;
    }

    public float headPitch() {
        return this.xRot;
    }

    public void extractFrom(LivingEntity entity, ItemModelResolver itemModelResolver) {
        this.entity = entity;
        this.mainHandItem = entity.getMainHandItem();
        itemModelResolver.updateForLiving(this.mainHandItemState, this.mainHandItem, ItemDisplayContext.GROUND, entity);
    }
}
