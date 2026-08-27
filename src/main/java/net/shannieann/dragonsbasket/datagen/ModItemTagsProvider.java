package net.shannieann.dragonsbasket.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.references.ItemIds;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.shannieann.dragonsbasket.DragonsBasket;
import net.shannieann.dragonsbasket.datagen.tags.ModTags;
import net.shannieann.dragonsbasket.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, DragonsBasket.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.TRANSFORMABLE_ITEMS)
                .add(ItemIds.IRON_INGOT)
                .add(ItemIds.COPPER_INGOT)
                .add(ModItems.getRK(ModItems.AMETRINE.get()));
}
}
