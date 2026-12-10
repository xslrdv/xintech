package com.xslrdv.xintech.registry;

import com.xslrdv.xintech.XInTech;
import com.xslrdv.xintech.recipe.ToolCraftingRecipe;
import com.xslrdv.xintech.recipe.ToolShapedCraftingRecipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
        DeferredRegister.create(Registries.RECIPE_SERIALIZER, XInTech.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ToolCraftingRecipe>> TOOL_SHAPELESS =
        RECIPE_SERIALIZERS.register("tool_shapeless",
            () -> new RecipeSerializer<>(ToolCraftingRecipe.CODEC, ToolCraftingRecipe.STREAM_CODEC));

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ToolShapedCraftingRecipe>> TOOL_SHAPED =
        RECIPE_SERIALIZERS.register("tool_shaped",
            () -> new RecipeSerializer<>(ToolShapedCraftingRecipe.CODEC, ToolShapedCraftingRecipe.STREAM_CODEC));

    public static void register(IEventBus bus) {
        RECIPE_SERIALIZERS.register(bus);
    }
}
