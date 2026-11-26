package com.minecraftamongus;

import com.minecraftamongus.registry.ModBlocks;
import com.minecraftamongus.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MinecraftAmongUs.MOD_ID)
public class MinecraftAmongUs {
    public static final String MOD_ID = "minecraftamongus";

    public MinecraftAmongUs() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
    }
}
