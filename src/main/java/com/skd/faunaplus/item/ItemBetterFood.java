/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.food.FoodProperties;

public class ItemBetterFood extends Item {

    public ItemBetterFood(Item.Properties properties, int nutrition, float saturationModifier, int eatTicks, boolean isMeat) {
        // isMeat has no equivalent in FoodProperties, kept for API parity but unused.
        // Eat duration is carried by the consumable data component instead of a getUseDuration override.
        super(properties.food(
                new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturationModifier).build(),
                defaultFood(eatTicks)
        ));
    }

    private static Consumable defaultFood(int eatTicks) {
        return eatTicks == 32 ? Consumables.DEFAULT_FOOD : Consumables.defaultFood().consumeSeconds(eatTicks / 20.0F).build();
    }

}
