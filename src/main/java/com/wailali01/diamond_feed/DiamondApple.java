package com.wailali01.diamond_feed;

import com.wailali01.diamond_feed.Item.ModCreativeModeTabs;
import com.wailali01.diamond_feed.Item.ModItems;
import com.wailali01.diamond_feed.potion.ModPotions;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.resources.Identifier;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiamondApple implements ModInitializer {
	public static final String MOD_ID = "diamond_feed";


	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModPotions.registerPotions();

		FabricPotionBrewingBuilder.BUILD.register(builder -> {
			builder.addMix(Potions.AWKWARD, ModItems.DIAMOND_MELON_SLICE,ModPotions.MASTER_HEALING);
			builder.addMix(ModPotions.MASTER_HEALING, Items.GLOWSTONE_DUST, ModPotions.MASTER_HEALING_II);

			builder.addMix(Potions.AWKWARD, ModItems.DEBRIS_CARROT_COOKED, ModPotions.MASTER_MULTIPE_POWER);
			builder.addMix(ModPotions.MASTER_MULTIPE_POWER, Items.GLOWSTONE_DUST, ModPotions.MASTER_MULTIPE_POWER_II);
			builder.addMix(Potions.AWKWARD, ModItems.DEBRIS_MELON_SLICE, ModPotions.MASTER_HEALING_III);
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);


	}


}
