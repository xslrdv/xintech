package com.xslrdv.xintech.registry;

import com.xslrdv.xintech.XInTech;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(XInTech.MODID);

    public static final DeferredBlock<Block> XINTE_CASING = BLOCKS.registerSimpleBlock(
        "xinte_casing",
        () -> BlockBehaviour.Properties.of()
            .strength(3.5F, 6.0F)
            .sound(SoundType.IRON)
    );

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
