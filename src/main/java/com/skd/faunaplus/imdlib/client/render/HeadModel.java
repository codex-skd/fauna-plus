/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.client.render;

public interface HeadModel {

    default float wallOffsetX() {
        return 0F;
    }

    default float wallOffsetY() {
        return 0F;
    }

    default float wallOffsetZ() {
        return wallOffsetX();
    }

    default float globalOffsetY() {
        return 0F;
    }
}
