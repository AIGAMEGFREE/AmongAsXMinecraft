package com.minecraftamongus.registry;

import com.minecraftamongus.MinecraftAmongUs;
import com.minecraftamongus.block.TaskTerminalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MinecraftAmongUs.MOD_ID);

    public static final RegistryObject<Block> TASK_TERMINAL = BLOCKS.register(
            "task_terminal",
            () -> new TaskTerminalBlock(Block.Properties.of()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .noOcclusion())
    );

    private ModBlocks() {}
}
