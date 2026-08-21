package net.shannieann.dragonsbasket.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties GOLDEN_NUGGET = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(1.2f).build();

    public static final Consumable GOLDEN_NUGGET_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(2.2f).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 400), 0.25f)).build();
}
