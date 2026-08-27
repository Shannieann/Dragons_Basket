package net.shannieann.dragonsbasket.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.shannieann.dragonsbasket.DragonsBasket;
import net.shannieann.dragonsbasket.food.ModFoods;
import net.shannieann.dragonsbasket.item.custom.DowserItem;

import java.util.function.Consumer;

public class ModItems {
    public static final DeferredRegister.Items Items = DeferredRegister.createItems(DragonsBasket.MOD_ID);

    public static final DeferredItem<Item> CHANCLA = Items.registerSimpleItem("chancla");
    public static final DeferredItem<Item> AMETRINE = Items.registerSimpleItem("ametrine");
    public static final DeferredItem<Item> RAW_MAGPITE = Items.registerSimpleItem("raw_magpite");
    public static final DeferredItem<Item> MAGPITE_INGOT = Items.registerSimpleItem("magpite_ingot");

    public static final DeferredItem<Item> DOWSER = Items.registerItem("dowser",
            properties -> new DowserItem(properties.durability(64)));

    public static final DeferredItem<Item> GOLDEN_NUGGET = Items.registerItem("golden_nugget",
            properties -> new Item(properties.food(ModFoods.GOLDEN_NUGGET, ModFoods.GOLDEN_NUGGET_CONSUMABLE)));

    public static final DeferredItem<Item> DRACONIC_PEARL = Items.registerItem("draconic_pearl",
            properties -> new Item(properties.stacksTo(32)) {
                @Override
                public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                    builder.accept(Component.translatable("tooltip.dragonsbasket.draconic_pearl.tooltip"));
                    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                }
            });

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void register(IEventBus eventBus) {
        Items.register(eventBus);
    }
}
