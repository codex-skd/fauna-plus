/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.util.variant;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

public class EntityVariant implements IVariant {

    protected final String name;
    protected final Identifier texture;
    protected final boolean hasHead;

    public EntityVariant(String modid, String nameTexture) {
        this.texture = Identifier.fromNamespaceAndPath(modid, "textures/entity/" + nameTexture + ".png");
        this.name = nameTexture;
        this.hasHead = true;
    }

    public EntityVariant(String modid, String nameTexture, boolean hasHead) {
        this.texture = Identifier.fromNamespaceAndPath(modid, "textures/entity/" + nameTexture + ".png");
        this.name = nameTexture;
        this.hasHead = hasHead;
    }

    public EntityVariant(String modid, String name, String texture) {
        this.texture = Identifier.fromNamespaceAndPath(modid, "textures/entity/" + texture + ".png");
        this.name = name;
        this.hasHead = true;
    }

    public EntityVariant(String modid, String name, String texture, boolean hasHead) {
        this.texture = Identifier.fromNamespaceAndPath(modid, "textures/entity/" + texture + ".png");
        this.name = name;
        this.hasHead = hasHead;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Identifier getTexture(Entity entity) {
        return texture;
    }

    @Override
    public boolean hasHead() {
        return hasHead;
    }
}
