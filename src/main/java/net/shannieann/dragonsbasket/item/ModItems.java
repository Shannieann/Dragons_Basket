package net.shannieann.dragonsbasket.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.shannieann.dragonsbasket.DragonsBasket;
import net.shannieann.dragonsbasket.item.custom.DowserItem;

public class ModItems {
    public static final DeferredRegister.Items Items = DeferredRegister.createItems(DragonsBasket.MOD_ID);

    public static final DeferredItem<Item> CHANCLA = Items.registerSimpleItem("chancla");
    public static final DeferredItem<Item> AMETRINE = Items.registerSimpleItem("ametrine");
    public static final DeferredItem<Item> RAW_MAGPITE = Items.registerSimpleItem("raw_magpite");
    public static final DeferredItem<Item> MAGPITE_INGOT = Items.registerSimpleItem("magpite_ingot");

    public static final DeferredItem<Item> DOWSER = Items.registerItem("dowser",
            properties -> new DowserItem(properties.durability(64)));


    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void register(IEventBus eventBus) {
        Items.register(eventBus);
    }
}
