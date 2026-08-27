package net.shannieann.dragonsbasket.block;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.shannieann.dragonsbasket.DragonsBasket;
import net.shannieann.dragonsbasket.block.custom.MagicBlock;
import net.shannieann.dragonsbasket.item.ModItems;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(DragonsBasket.MOD_ID);

        public static ResourceKey<Block> getRK(Block block) {
            return BuiltInRegistries.BLOCK.getResourceKey(block).get();
        }

        //Registering Ametrine block with Amethyst sound and requires tool to drop property.
    public static final DeferredBlock<Block> AMETRINE_BLOCK = registerBlock("ametrine_block",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));        //Registering Ametrine block with Amethyst sound and requires tool to drop property.

    public static final DeferredBlock<Block> MAGPITE_BLOCK = registerBlock("magpite_block",
            properties -> new Block(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.IRON)));

    public static final DeferredBlock<Block> MAGPITE_ORE = registerBlock("magpite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 4), properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER)));

    public static final DeferredBlock<Block> NETHER_MAGPITE_ORE = registerBlock("nether_magpite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 4), properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> DEEPSLATE_MAGPITE_ORE = registerBlock("deepslate_magpite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(4, 8), properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> MAGIC_BLOCK = registerBlock("magic_block",
            properties -> new MagicBlock(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.DECORATED_POT)), Component.translatable("tooltip.dragonsbasket.magic_block.tooltip"));

    public static final DeferredBlock<Block> MAGPITE_STAIRS = registerBlock("magpite_stairs",
            properties -> new StairBlock(ModBlocks.MAGPITE_BLOCK.get().defaultBlockState(),
                    properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER)));

        public static final DeferredBlock<Block> MAGPITE_SLAB = registerBlock("magpite_slab",
            properties -> new SlabBlock(properties.strength(3f)
                            .requiresCorrectToolForDrops().sound(SoundType.COPPER)));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
            //Lines below is registering the block and then the block item and then returning it.
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    //Helper method to register block items.
    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        //Pass in the block item and registers it with the block prefix
        ModItems.Items.registerItem(name,properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function, Component... components) {
            //Lines below is registering the block and then the block item and then returning it.
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn, components);
        return toReturn;
    }

    //Helper method to register block items.
    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, Component... components) {
        //Pass in the block item and registers it with the block prefix
        ModItems.Items.registerItem(name,properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()) {
            @Override
            public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                for (var component : components) {
                    builder.accept(component);
                }

                super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
            }
        });
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
