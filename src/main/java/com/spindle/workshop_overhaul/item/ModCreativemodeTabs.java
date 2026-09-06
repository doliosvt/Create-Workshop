package com.spindle.workshop_overhaul.item;

import com.spindle.workshop_overhaul.WorkshopOverhaul;
import com.spindle.workshop_overhaul.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativemodeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, WorkshopOverhaul.MOD_ID);

    public static final Supplier<CreativeModeTab> WORKSHOP_TAB_SCIENCE = CREATIVE_MODE_TAB.register("workshop_science_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.RESEARCHCLIPBOARD.get()))
                    .title(Component.translatable("creativetab.workshop.science"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.RESEARCHCLIPBOARD);
                        output.accept(ModItems.RED_SCIENCE);
                        output.accept(ModItems.GREEN_SCIENCE);
                        output.accept(ModItems.OVERWORLD_SCIENCE);
                        output.accept(ModItems.NETHER_SCIENCE);
                    }) .build());

    public static final Supplier<CreativeModeTab> WORKSHOP_TAB = CREATIVE_MODE_TAB.register("workshop_creative_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BLUE_ALLOY.get()))
                    .title(Component.translatable("creativetab.workshop"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.BLUE_ALLOY);
                        output.accept(ModItems.SAWBLADE);
                        output.accept(ModBlocks.MULTIBLOCK_PACKER);
                        output.accept(ModBlocks.LOGISTICS_CASING);
                    }) .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }

}
