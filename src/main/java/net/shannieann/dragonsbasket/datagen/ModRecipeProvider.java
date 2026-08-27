package net.shannieann.dragonsbasket.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.shannieann.dragonsbasket.DragonsBasket;
import net.shannieann.dragonsbasket.block.ModBlocks;
import net.shannieann.dragonsbasket.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;


public class ModRecipeProvider extends RecipeProvider {

    protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "DragonsBasket Recipes";
        }
    }

    @Override
    protected void buildRecipes() {

        shaped(RecipeCategory.MISC, ModBlocks.AMETRINE_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.AMETRINE.get())
                .unlockedBy(getHasName(ModItems.AMETRINE.get()), has(ModItems.AMETRINE))
                .group("ametrine")
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.AMETRINE.get(), 9)
                .requires(ModBlocks.AMETRINE_BLOCK)
                .unlockedBy(getHasName(ModBlocks.AMETRINE_BLOCK.get()), has(ModBlocks.AMETRINE_BLOCK))
                .group("ametrine")
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.AMETRINE.get(), 18)
                .requires(ModBlocks.AMETRINE_BLOCK)
                .requires(Items.AMETHYST_SHARD)
                .unlockedBy(getHasName(ModBlocks.AMETRINE_BLOCK.get()), has(ModBlocks.AMETRINE_BLOCK))
                .group("ametrine")
                .save(output, "dragonsbasket:ametrine_from_amethyst");

        List<ItemLike> MAGPITE_SMELTABLES = List.of(ModItems.RAW_MAGPITE,
                ModBlocks.MAGPITE_ORE, ModBlocks.NETHER_MAGPITE_ORE, ModBlocks.DEEPSLATE_MAGPITE_ORE);

        oreSmelting(MAGPITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.MAGPITE_INGOT.get(), 0.25f, 200, "magpite");
        oreBlasting(MAGPITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.MAGPITE_INGOT.get(), 0.25f, 100, "magpite");

        stairBuilder(ModBlocks.MAGPITE_STAIRS.get(), Ingredient.of(ModBlocks.MAGPITE_BLOCK))
                .unlockedBy(getHasName(ModBlocks.MAGPITE_BLOCK.get()), has(ModBlocks.MAGPITE_BLOCK))
                .group("magpite")
                .save(output);

        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGPITE_SLAB.get(), ModBlocks.MAGPITE_BLOCK.get());
    }

    @Override
    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result,
                                                                float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike itemlike : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), craftingCategory, cookingCategory, result, experience, cookingTime, factory).group(group).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(output, DragonsBasket.MOD_ID + ":" + getItemName(result) + fromDesc + "_" + getItemName(itemlike));
        }
    }
}
