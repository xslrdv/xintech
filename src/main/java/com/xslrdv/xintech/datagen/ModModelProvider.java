package com.xslrdv.xintech.datagen;

import com.xslrdv.xintech.XInTech;
import com.xslrdv.xintech.registry.ModBlocks;
import com.xslrdv.xintech.registry.ModItems;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModModelProvider extends ModelProvider {

    public ModModelProvider(PackOutput output) {
        super(output, XInTech.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        // Generate simble cube_all for blockstate, block model, item model
        blockModels.createTrivialCube(ModBlocks.XINTE_CASING.get());

        for (DeferredHolder<Item, ? extends Item> entry : ModItems.ITEMS.getEntries()) {
            Item item = entry.get();

            if (item instanceof BlockItem) {
                continue;
            }

            itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }
    }
}
