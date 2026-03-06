package com.decorativeblocks;

import com.decorativeblocks.init.ModBlocks;
import com.decorativeblocks.init.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(DecorativeBlocks.MOD_ID)
public class DecorativeBlocks {
    public static final String MOD_ID = "decorativeblocks";

    public DecorativeBlocks() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
    }
}
