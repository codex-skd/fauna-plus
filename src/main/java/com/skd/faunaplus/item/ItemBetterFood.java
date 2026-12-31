/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 1.20.1 in Fauna Plus. */
package com.skd.faunaplus.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ItemBetterFood extends Item {

    private final int eatTicks;

    public ItemBetterFood(int nutrition, float saturationModifier, int eatTicks, boolean isMeat) {
        super(new Properties().food(createFood(nutrition, saturationModifier, isMeat)));
        this.eatTicks = eatTicks;
    }

    private static FoodProperties createFood(int nutrition, float saturationModifier, boolean isMeat) {
        FoodProperties.Builder builder = new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturationModifier);
        return isMeat ? builder.meat().build() : builder.build();
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return this.eatTicks;
    }

}
