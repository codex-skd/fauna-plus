/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.interfaces;

import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.util.HeadType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;

public interface IContainerEntity<T extends Mob> {

    static <T extends Mob, C extends EntityTypeContainer<T>> boolean despawn(C container, T impl, double range) {
        return container.despawns() && !impl.hasCustomName();
    }

    T getImplementation();

    EntityTypeContainer<? extends T> getContainer();

    default boolean despawn(double range) {
        return getContainer().despawns() && !this.getImplementation().hasCustomName();
    }

    default HeadType getHeadType() {
        return getContainer().getHeadType();
    }

    default void doHeadDrop() {
        getHeadType().drop(getImplementation(), 12);
    }

    @SuppressWarnings("unchecked")
    default EntityType<? extends T> type() {
        return getContainer().getEntityType();
    }

    default T createType() {
        // NOTE(port): EntityType#create now requires an EntitySpawnReason.
        return type().create(getImplementation().level(), EntitySpawnReason.EVENT);
    }
}
