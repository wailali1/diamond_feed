package com.wailali01.diamond_feed.food;


import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFood {
    public static final FoodProperties DIAMOND_APPLE = new FoodProperties.Builder().nutrition(8).saturationModifier(1.0625f).alwaysEdible().build();
    public static final FoodProperties DIAMOND_CARROT = new FoodProperties.Builder().nutrition(10).saturationModifier(1f).alwaysEdible().build();

    public static final FoodProperties NETHER_WART_SOUP = new FoodProperties.Builder().nutrition(6).saturationModifier(0.58333333333333333333333333333333f).build();
    public static final FoodProperties GOLDEN_COOKED_BEEF = new FoodProperties.Builder().nutrition(7).saturationModifier(1.1428571428571428571428571428571f).alwaysEdible().build();
    public static final FoodProperties GOLDEN_BEEF = new FoodProperties.Builder().nutrition(6).saturationModifier(1.0f).alwaysEdible().build();
    public static final FoodProperties DIAMOND_BEEF = new FoodProperties.Builder().nutrition(5).saturationModifier(1.1111111111111111111111111111111f).alwaysEdible().build();
    public static final FoodProperties DIAMOND_COOKED_BEEF = new FoodProperties.Builder().nutrition(6).saturationModifier(1.2307692307692307692307692307692f).alwaysEdible().build();

    public static final FoodProperties DEBRIS_APPLE = new FoodProperties.Builder().nutrition(8).saturationModifier(1.0625f).alwaysEdible().build();
    public static final FoodProperties DEBRIS_CARROT = new FoodProperties.Builder().nutrition(10).saturationModifier(1.0f).alwaysEdible().build();

    public static final FoodProperties NETHERITE_APPLE = new FoodProperties.Builder().nutrition(10).saturationModifier(1.0f).alwaysEdible().build();
    public static final FoodProperties NETHERITE_CARROT = new FoodProperties.Builder().nutrition(12).saturationModifier(0.83333333333333333333333333333333333333f).alwaysEdible().build();


    public static final Consumable DIAMOND_APPLE_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 4800, 3), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 2400, 1), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 1200, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 2, 2), 0.75F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 9600, 2), 0.25F))
            .build();
    public static final Consumable DIAMOND_CARROT_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 4800, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 2400, 0), 0.1F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 2, 1), 0.3F))
            .build();


    public static final Consumable DEBRIS_APPLE_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 14400, 0), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 4800, 2), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 7200, 4), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 1200, 2), 0.75f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 9600, 4), 0.2f))
            .build();
    public static final Consumable DEBRIS_CARROT_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 3600, 0), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 2400, 1), 0.25f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 3600, 0), 0.45f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 4800, 2), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1), 1.0f))
            .build();


    public static final Consumable NETHERITE_APPLE_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 21600, 0), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 8400, 3), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 8400, 6), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 2400, 4), 0.60f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 2400, 3), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 12000, 6), 0.35f))
            .build();

    public static final Consumable NETHERITE_CARROT_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE,7200 ,0 ),1.0f ))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE,3600 ,2 ),0.25f ))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION,6000 ,3 ),1.0f ))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE,4800 ,1 ),0.5f ))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION,1200 ,2 ),0.20f ))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION,1800 ,1 ),1.0f ))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST,7200 ,0 ),0.1f ))
            .build();

    public static final Consumable GOLDEN_COOKED_BEEF_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 400, 0), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0), 1.0f))
            .build();
    public static final Consumable DIAMOND_BEEF_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 3600, 1), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 2, 0), 0.25f))
            .build();
    public static final Consumable DIAMOND_COOKED_BEEF_COM = Consumables.defaultFood()
            .consumeSeconds(1.6f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 2), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 6000, 3), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE,4800 , 0), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HASTE,6000 , 1), 0.40f))
            .build();



}