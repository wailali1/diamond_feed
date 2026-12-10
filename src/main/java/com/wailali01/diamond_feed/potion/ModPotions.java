package com.wailali01.diamond_feed.potion;

import com.wailali01.diamond_feed.DiamondApple;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;

public class ModPotions {
        public static final Holder<Potion> MASTER_HEALING = registerPotion("master_healing",
                new Potion("master_healing",
                        new MobEffectInstance(MobEffects.REGENERATION, 600, 2),
                        new MobEffectInstance(MobEffects.RESISTANCE,2400,0)));
        public static final Holder<Potion> MASTER_HEALING_II = registerPotion("master_healing_ii",
                new Potion("master_healing_ii",
                    new MobEffectInstance(MobEffects.REGENERATION,300,3),
                    new MobEffectInstance(MobEffects.RESISTANCE,2400,0)));
        public static final Holder<Potion> MASTER_HEALING_III = registerPotion("master_healing_iii",
                new Potion("master_healing_iii",
                    new MobEffectInstance(MobEffects.REGENERATION,300,4),
                    new MobEffectInstance(MobEffects.RESISTANCE,1200,2)));

        public static final Holder<Potion> MASTER_MULTIPE_POWER = registerPotion("master_multipe_power",
               new Potion("master_multipe_power",
                    new MobEffectInstance(MobEffects.STRENGTH,3600,1),
                    new MobEffectInstance(MobEffects.SPEED,3600,2),
                    new MobEffectInstance(MobEffects.HASTE,6000,1)
            ));
        public static final Holder<Potion> MASTER_MULTIPE_POWER_II = registerPotion("master_multipe_power_ii",
               new Potion("master_multipe_power_ii",
                    new MobEffectInstance(MobEffects.STRENGTH,1800,2),
                    new MobEffectInstance(MobEffects.HASTE,3600,2),
                    new MobEffectInstance(MobEffects.SPEED,1800,3)
            ));

        private static Holder<Potion> registerPotion(String name, Potion potion) {
            return Registry.registerForHolder(BuiltInRegistries.POTION, Identifier.fromNamespaceAndPath(DiamondApple.MOD_ID, name), potion);
        }

        public static void registerPotions() {
            DiamondApple.LOGGER.info("Registering potions for " + DiamondApple.MOD_ID);
        }
}
