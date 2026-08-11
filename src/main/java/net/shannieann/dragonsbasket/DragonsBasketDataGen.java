package net.shannieann.dragonsbasket;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.shannieann.dragonsbasket.datagen.ModBlockLootTableProvider;
import net.shannieann.dragonsbasket.datagen.ModBlockTagsProvider;
import net.shannieann.dragonsbasket.datagen.ModModelProvider;
import net.shannieann.dragonsbasket.datagen.ModRecipeProvider;

import java.util.Collections;
import java.util.List;

@EventBusSubscriber(modid = DragonsBasket.MOD_ID)
public class DragonsBasketDataGen {
    @SubscribeEvent
    public static void gatherClient(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        var lookupProvider = event.getLookupProvider();

        generator.addProvider(true, new ModModelProvider(packOutput));
        generator.addProvider(true, new ModBlockTagsProvider(packOutput, lookupProvider));
        generator.addProvider(true, new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));

        generator.addProvider(true, new ModRecipeProvider.Runner(packOutput, lookupProvider));

    }
}
