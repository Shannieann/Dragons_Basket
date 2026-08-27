package net.shannieann.dragonsbasket.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.shannieann.dragonsbasket.DragonsBasket;
import net.shannieann.dragonsbasket.block.ModBlocks;
import net.shannieann.dragonsbasket.item.ModItems;

public class ModModelProvider extends ModelProvider {

    public ModModelProvider(PackOutput output) {
        super(output, DragonsBasket.MOD_ID);
    }
    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.CHANCLA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AMETRINE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_MAGPITE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MAGPITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DOWSER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GOLDEN_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DRACONIC_PEARL.get(), ModelTemplates.FLAT_ITEM);

            /* Blocks */
        blockModels.createTrivialCube(ModBlocks.AMETRINE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.MAGPITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.NETHER_MAGPITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_MAGPITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.MAGIC_BLOCK.get());

        blockModels.family(ModBlocks.MAGPITE_BLOCK.get())
                .stairs(ModBlocks.MAGPITE_STAIRS.get())
                .slab(ModBlocks.MAGPITE_SLAB.get());
    }
}
