package net.shannieann.dragonsbasket.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.shannieann.dragonsbasket.DragonsBasket;
import net.shannieann.dragonsbasket.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

        //Generates the Jsons for the tags.
public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, DragonsBasket.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.MAGPITE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.MAGPITE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.NETHER_MAGPITE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_MAGPITE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.AMETRINE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.MAGIC_BLOCK.get()));


        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRK(ModBlocks.AMETRINE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.NETHER_MAGPITE_ORE.get()));

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_MAGPITE_ORE.get()));

    }
}
