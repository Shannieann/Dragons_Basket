package net.shannieann.dragonsbasket.creativemodetab;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.shannieann.dragonsbasket.DragonsBasket;
import net.shannieann.dragonsbasket.block.ModBlocks;
import net.shannieann.dragonsbasket.item.ModItems;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DragonsBasket.MOD_ID);

        //Items creative tab
    public static final Supplier<CreativeModeTab> DRAGON_CARE_ITEMS_TAB = CREATIVE_MODE_TABS.register("dragon_care_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.AMETRINE.get()))
                    .title(Component.translatable("Dragon care items"))
                    //This line makes it so that the block tab will always appear after the item tab.
                    .withTabsAfter(Identifier.fromNamespaceAndPath(DragonsBasket.MOD_ID, "dragon_care_blocks_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.AMETRINE);
                        output.accept(ModItems.CHANCLA);
                        output.accept(ModItems.RAW_MAGPITE);
                        output.accept(ModItems.MAGPITE_INGOT);
                        output.accept(ModItems.DOWSER);
                        output.accept(ModItems.GOLDEN_NUGGET);
                        output.accept(ModItems.DRACONIC_PEARL);


                    }).build());

        //Blocks creative tab
    public static final Supplier<CreativeModeTab> DRAGON_CARE_BLOCKS_TAB = CREATIVE_MODE_TABS.register("dragon_care_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.AMETRINE_BLOCK.get()))
                    .title(Component.translatable("Dragon care blocks"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModBlocks.AMETRINE_BLOCK);

                        output.accept(ModBlocks.MAGPITE_BLOCK);
                        output.accept(ModBlocks.MAGPITE_ORE);
                        output.accept(ModBlocks.NETHER_MAGPITE_ORE);
                        output.accept(ModBlocks.DEEPSLATE_MAGPITE_ORE);

                        output.accept(ModBlocks.MAGPITE_STAIRS);
                        output.accept(ModBlocks.MAGPITE_SLAB);

                        output.accept(ModBlocks.MAGIC_BLOCK);

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
