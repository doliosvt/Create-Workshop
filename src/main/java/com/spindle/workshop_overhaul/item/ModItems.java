package com.spindle.workshop_overhaul.item;

import com.spindle.workshop_overhaul.WorkshopOverhaul;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WorkshopOverhaul.MOD_ID);

    public static final DeferredItem<Item> BLUE_ALLOY = ITEMS.register("blue_alloy",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RED_SCIENCE = ITEMS.register("red_science",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> GREEN_SCIENCE = ITEMS.register("green_science",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> OVERWORLD_SCIENCE = ITEMS.register("overworld_science",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> NETHER_SCIENCE = ITEMS.register("nether_science",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SAWBLADE = ITEMS.register("sawblade",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RESEARCHCLIPBOARD = ITEMS.register("research_clipboard",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
