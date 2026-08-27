package net.shannieann.dragonsbasket.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;

import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.shannieann.dragonsbasket.block.ModBlocks;
import net.shannieann.dragonsbasket.item.ModItems;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        //for a block to drop itself
        dropSelf(ModBlocks.MAGPITE_BLOCK.get());

        //for a block to drop an item
        add(ModBlocks.MAGPITE_ORE.get(),
                createOreDrop(ModBlocks.MAGPITE_ORE.get(), ModItems.RAW_MAGPITE.get()));

        add(ModBlocks.NETHER_MAGPITE_ORE.get(),
                createOreDrop(ModBlocks.NETHER_MAGPITE_ORE.get(), ModItems.RAW_MAGPITE.get()));

        add(ModBlocks.DEEPSLATE_MAGPITE_ORE.get(),
                createOreDrop(ModBlocks.DEEPSLATE_MAGPITE_ORE.get(), ModItems.RAW_MAGPITE.get()));

        add(ModBlocks.AMETRINE_BLOCK.get(),
                createMultipleOreDrops(ModBlocks.AMETRINE_BLOCK.get(), ModItems.AMETRINE.get(), 4, 7));

        dropSelf(ModBlocks.MAGIC_BLOCK.get());
        dropSelf(ModBlocks.MAGPITE_STAIRS.get());

        add(ModBlocks.MAGPITE_SLAB.get(), this::createSlabItemTable);
          }

    //When I want drops to work like copper or other similar blocks
    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(
                        block, LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                                .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

        @Override
        protected Iterable<Block> getKnownBlocks () {
            return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
        }

    }
