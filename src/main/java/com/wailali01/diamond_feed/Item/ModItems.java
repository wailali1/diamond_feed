package com.wailali01.diamond_feed.Item;

import com.wailali01.diamond_feed.DiamondApple;
import com.wailali01.diamond_feed.food.ModFood;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

import java.util.function.Function;


public class ModItems {
    public static final Item DIAMOND_NUGGET = registerItem("diamond_nugget", Item::new);
    public static final Item DIAMOND_APPLE = registerItem("diamond_apple", properties -> new Item(properties
            .food(ModFood.DIAMOND_APPLE, ModFood.DIAMOND_APPLE_COM).rarity(Rarity.UNCOMMON)));
    public static final Item DIAMOND_CARROT = registerItem("diamond_carrot", properties -> new Item(properties
            .food(ModFood.DIAMOND_CARROT, ModFood.DIAMOND_CARROT_COM)));
    public static final Item DIAMOND_MELON_SLICE = registerItem("diamond_melon_slice",Item::new);

    public static final Item NETHER_WART_SOUP = registerItem("nether_wart_soup", properties -> new Item(properties
            .food(ModFood.NETHER_WART_SOUP)));

    public static final Item GOLDEN_COOKED_BEEF = registerItem("golden_cooked_beef", properties -> new Item(properties
            .food(ModFood.GOLDEN_COOKED_BEEF, ModFood.GOLDEN_COOKED_BEEF_COM)));
    public static final Item GOLDEN_BEEF = registerItem("golden_beef", properties -> new Item(properties
            .food(ModFood.GOLDEN_BEEF)));
    public static final Item DIAMOND_BEEF = registerItem("diamond_beef", properties -> new Item(properties
            .food(ModFood.DIAMOND_BEEF, ModFood.DIAMOND_BEEF_COM)));
    public static final Item DIAMOND_COOKED_BEEF = registerItem("diamond_cooked_beef", properties -> new Item(properties
            .food(ModFood.DIAMOND_COOKED_BEEF, ModFood.DIAMOND_COOKED_BEEF_COM)));




    public static final Item DEBRIS_APPLE= registerItem("debris_apple", properties -> new Item(properties
            .food(ModFood.DEBRIS_APPLE, ModFood.DEBRIS_APPLE_COM)));
    public static final Item DEBRIS_CARROT = registerItem("debris_carrot", properties -> new Item(properties
            .food(ModFood.DEBRIS_CARROT, ModFood.DEBRIS_CARROT_COM)));
    public static final Item DEBRIS_NUGGET = registerItem("debris_nugget", Item::new);
    public static final Item DEBRIS_MELON_SLICE = registerItem("debris_melon_slice", Item::new);
    public static final Item DEBRIS_CARROT_COOKED = registerItem("debris_carrot_cooked", Item::new);

    public static final Item NETHERITE_APPLE = registerItem("netherite_apple", properties -> new Item(properties
            .food(ModFood.NETHERITE_APPLE, ModFood.NETHERITE_APPLE_COM)));
    public static final Item NETHERITE_CARROT = registerItem("netherite_carrot", properties -> new Item(properties
            .food(ModFood.NETHERITE_CARROT, ModFood.NETHERITE_CARROT_COM)));


    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(DiamondApple.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(DiamondApple.MOD_ID, name)))));
    }

    public static void registerModItems() {
        DiamondApple.LOGGER.info("Registering Item Groups for " + DiamondApple.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
            output.accept(DIAMOND_APPLE);
            output.accept(DIAMOND_CARROT);

            output.accept(NETHER_WART_SOUP);

            output.accept(DIAMOND_COOKED_BEEF);
            output.accept(DIAMOND_BEEF);

            output.accept(GOLDEN_COOKED_BEEF);
            output.accept(GOLDEN_BEEF);

            output.accept(DEBRIS_APPLE);
            output.accept(DEBRIS_CARROT);

            output.accept(NETHERITE_APPLE);
            output.accept(NETHERITE_CARROT);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(DIAMOND_NUGGET);
            output.accept(DIAMOND_MELON_SLICE);

            output.accept(DEBRIS_NUGGET);
            output.accept(DEBRIS_MELON_SLICE);
            output.accept(DEBRIS_CARROT_COOKED);
        });




    }

}



