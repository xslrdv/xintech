package com.xslrdv.xintech.recipe;

import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;

public final class ToolRecipeHelper {

    private ToolRecipeHelper() {
    }

    public static NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);

            if (stack.is(ItemTags.PICKAXES)) {
                ItemStack toolCopy = stack.copy();

                if (!toolCopy.has(DataComponents.UNBREAKABLE)) {
                    int newDamage = toolCopy.getDamageValue() + 1;

                    if (newDamage < toolCopy.getMaxDamage()) {
                        toolCopy.setDamageValue(newDamage);
                        remaining.set(i, toolCopy);
                    }
                } else {
                    remaining.set(i, toolCopy);
                }
            }
        }

        return remaining;
    }
}
