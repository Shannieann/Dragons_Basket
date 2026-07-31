package net.shannieann.dragonsbasket;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.shannieann.dragonsbasket.datagen.ModModelProvider;

@EventBusSubscriber(modid = DragonsBasket.MOD_ID)
public class DragonsBasketDataGen {
    @SubscribeEvent
    public static void gatherClient(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        generator.addProvider(true, new ModModelProvider(packOutput));
    }
}
