package com.spindle.workshop_overhaul.block;

import com.spindle.workshop_overhaul.WorkshopOverhaul;
import com.spindle.workshop_overhaul.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(WorkshopOverhaul.MOD_ID);

    public static final DeferredBlock<Block> MULTIBLOCK_PACKER = registerBlock("multiblock_packer",
            () -> new Block(BlockBehaviour.Properties.of()));

    public static final DeferredBlock<Block> LOGISTICS_CASING = registerBlock("logistics_casing",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.METAL)));



    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }


    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
