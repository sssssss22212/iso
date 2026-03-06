package com.decorativeblocks;

import com.decorativeblocks.init.ModBlocks;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = DecorativeBlocks.MOD_ID,
                        bus = Mod.EventBusSubscriber.Bus.MOD,
                        value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // Original glass blocks
            RenderTypeLookup.setRenderLayer(ModBlocks.BLUE_CRYSTAL_GLASS.get(),    RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.RED_CRYSTAL_GLASS.get(),     RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.PURPLE_CRYSTAL_GLASS.get(),  RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.GOLDEN_CRYSTAL_GLASS.get(),  RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.INDUSTRIAL_GRATE.get(),      RenderType.cutoutMipped());
            // New transparent blocks
            RenderTypeLookup.setRenderLayer(ModBlocks.REINFORCED_GLASS.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.FROSTED_GLASS.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.CRYSTAL_PILLAR.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.NEON_BLUE.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.NEON_RED.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.NEON_GREEN.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.NEON_YELLOW.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.MAGIC_LANTERN.get(), RenderType.translucent());
            // New cutout blocks
            RenderTypeLookup.setRenderLayer(ModBlocks.STEEL_BARS.get(), RenderType.cutoutMipped());
            RenderTypeLookup.setRenderLayer(ModBlocks.IRON_GATE.get(), RenderType.cutoutMipped());
        });
    }
}
