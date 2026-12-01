/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.util;

public class ModMathHelper {

    /**
     * @param a1 - The first angle.
     * @param a2 - The second angle.
     * @param p  - A float between 0.0 and 1.0 that determines the progress between
     *           the two angles.
     * @return a rotation angle that is between two other rotation angles. 'a1' and
     * 'a2' are the angles between which to interpolate.
     * <p>
     * Example: angle1 = 30, angle2 = 50, progress = 0.5, return = 40
     */
    public static float interpolateRotation(float a1, float a2, float p) {
        float angle = a2 - a1;
        angle = angle < -180F ? angle += 360F : angle;
        return a1 + p * (angle = angle >= 180F ? angle -= 360F : angle);
    }
}
