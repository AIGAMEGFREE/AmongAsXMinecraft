package com.minecraftamongus.registry;

import com.minecraftamongus.MinecraftAmongUs;
import com.minecraftamongus.item.EmergencyButtonItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MinecraftAmongUs.MOD_ID);

    public static final RegistryObject<Item> TASK_TERMINAL_ITEM = ITEMS.register(
            "task_terminal",
            () -> new BlockItem(ModBlocks.TASK_TERMINAL.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> EMERGENCY_BUTTON = ITEMS.register(
            "emergency_button",
            () -> new EmergencyButtonItem(new Item.Properties().stacksTo(1))
    );

    private ModItems() {}
}
