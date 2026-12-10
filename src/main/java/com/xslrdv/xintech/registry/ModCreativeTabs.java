package com.xslrdv.xintech.registry;

import com.xslrdv.xintech.XInTech;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, XInTech.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_TAB =
            CREATIVE_MODE_TABS.register("xintech_creative_tab", ModCreativeTabs::createMainTab);

    private static CreativeModeTab createMainTab() {
        return CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.xintech.main"))
                .icon(() -> new ItemStack(ModItems.XINTE_CASING.get()))
                .displayItems((parameters, output) -> {
                    output.accept(ModItems.XINTE_DUST.get());
                    output.accept(ModItems.XINTE_INGOT.get());
                    output.accept(ModItems.XINTE_NUGGET.get());
                    output.accept(ModItems.XINTE_CASING.get());
                    output.accept(ModItems.MICROCHIP.get());
                    output.accept(ModItems.ACCUMULATOR.get());
                    output.accept(ModItems.MODULE_BASE.get());
                })
                .build();
    }

    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}