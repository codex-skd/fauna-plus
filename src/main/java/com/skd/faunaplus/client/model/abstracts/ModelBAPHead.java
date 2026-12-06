/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client.model.abstracts;

import com.skd.faunaplus.imdlib.client.render.HeadModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

public abstract class ModelBAPHead<T extends Entity> extends ModelBAP<T> implements HeadModel {

    private final boolean doXRot;
    private boolean init = false;

    public ModelBAPHead(ModelPart root, boolean doXRot) {
        super(root);
        this.doXRot = doXRot;
    }

    public abstract ModelPart basePart();

    @Override
    public void setupAnim(T entity, float f, float f1, float f2, float f3, float f4) {
        if(!init) {
            basePart().setPos(0F, 0F, 0F);
            init = true;
        }
        basePart().yRot = rad(f);
        if (doXRot) basePart().xRot = rad(f1);
    }
}
