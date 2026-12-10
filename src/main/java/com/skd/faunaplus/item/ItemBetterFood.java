/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.20.1 in Fauna Plus. */
package com.skd.faunaplus.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ItemBetterFood extends Item {

    private final int eatTicks;

    public ItemBetterFood(int nutrition, float saturationModifier, int eatTicks, boolean isMeat) {
        // isMeat has no equivalent in 1.20.1 FoodProperties, kept for API parity but unused
        super(new Properties().food(new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturationModifier).build()));
        this.eatTicks = eatTicks;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return this.eatTicks;
    }

}
