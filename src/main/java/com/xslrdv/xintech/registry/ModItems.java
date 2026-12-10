package com.xslrdv.xintech.registry;

import com.xslrdv.xintech.XInTech;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(XInTech.MODID);
    
    public static final DeferredItem<Item> XINTE_DUST = ITEMS.registerSimpleItem("xinte_dust");
    public static final DeferredItem<Item> XINTE_INGOT = ITEMS.registerSimpleItem("xinte_ingot");
    public static final DeferredItem<Item> XINTE_NUGGET = ITEMS.registerSimpleItem("xinte_nugget");
    public static final DeferredItem<BlockItem> XINTE_CASING = ITEMS.registerSimpleBlockItem(
        "xinte_casing",
        ModBlocks.XINTE_CASING
    );
    public static final DeferredItem<Item> MICROCHIP = ITEMS.registerSimpleItem("microchip");
    public static final DeferredItem<Item> ACCUMULATOR = ITEMS.registerSimpleItem("accumulator");
    public static final DeferredItem<Item> MODULE_BASE = ITEMS.registerSimpleItem("module_base");

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
