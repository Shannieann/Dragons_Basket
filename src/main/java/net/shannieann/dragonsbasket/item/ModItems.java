package net.shannieann.dragonsbasket.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.shannieann.dragonsbasket.DragonsBasket;

public class ModItems {
    public static final DeferredRegister.Items Items = DeferredRegister.createItems(DragonsBasket.MOD_ID);

    public static final DeferredItem<Item> CHANCLA = Items.registerSimpleItem("chancla");
    public static final DeferredItem<Item> AMETRINE = Items.registerSimpleItem("ametrine");


    public static void register(IEventBus eventBus) {
        Items.register(eventBus);
    }
}
