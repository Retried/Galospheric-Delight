package ru.nub5s.galosphericdelight.registry;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

import java.util.function.Supplier;

public class GDFoodValue {
    private static final int HALF_MINUTE = 600;
    public static final int MINUTE = 1200;
    private static final int THREE_MINUTES = 3600;
    private static final int FIVE_MINUTES = 6000;

    // 1.20.1 uses Galosphere's Astral effect, which its 1.19.2 version does not have
    public static final FoodProperties MEMBRANBURGER = food(11, 0.8F, () -> MobEffects.SLOW_FALLING, 2 * MINUTE).build();
    public static final FoodProperties ALLURITE_CUPCAKE = food(7, 0.6F, () -> MobEffects.NIGHT_VISION, MINUTE).alwaysEat().build();
    public static final FoodProperties AMETHYST_CUPCAKE = food(7, 0.6F, () -> MobEffects.DIG_SPEED, MINUTE).alwaysEat().build();
    public static final FoodProperties LUMIERE_CUPCAKE = food(7, 0.6F, () -> MobEffects.GLOWING, MINUTE).alwaysEat().build();
    public static final FoodProperties LUMIERE_PIE_SLICE = food(3, 0.3F, () -> MobEffects.GLOWING, THREE_MINUTES).fast().build();
    public static final FoodProperties AMETHYST_PIE_SLICE = food(3, 0.3F, () -> MobEffects.DIG_SPEED, THREE_MINUTES).fast().build();
    public static final FoodProperties ALLURITE_PIE_SLICE = food(3, 0.3F, () -> MobEffects.NIGHT_VISION, THREE_MINUTES).fast().build();
    public static final FoodProperties LICHEN_CORDYCEPS_ROLL = new FoodProperties.Builder().nutrition(6).saturationMod(0.5F).alwaysEat().build();
    public static final FoodProperties SALTED_FISH = new FoodProperties.Builder().nutrition(9).saturationMod(0.8F).build();
    public static final FoodProperties APPLE_IN_SALTED_CARAMEL = food(8, 0.7F, ModEffects.NOURISHMENT, MINUTE).build();
    public static final FoodProperties SALTED_CARAMEL_CAKE_SLICE = food(2, 0.1F, ModEffects.NOURISHMENT, MINUTE).build();
    public static final FoodProperties SALTED_CARAMEL = food(4, 0.4F, ModEffects.NOURISHMENT, HALF_MINUTE).build();
    public static final FoodProperties APPLES_IN_CHICKEN_BROTH = food(14, 0.75F, ModEffects.NOURISHMENT, MINUTE)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT.get(), FIVE_MINUTES), 1.0F).build();
    public static final FoodProperties CAVE_PIZZA_SLICE = food(7, 0.5F, ModEffects.NOURISHMENT, HALF_MINUTE).build();
    public static final FoodProperties FRUITS_IN_AMETHYST_DUST = food(14, 0.75F, () -> MobEffects.DIG_SPEED, THREE_MINUTES)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT.get(), FIVE_MINUTES), 1.0F).build();
    public static final FoodProperties CHICKEN_CUTS_WITH_SPARKLING_RICE = food(14, 0.75F, () -> MobEffects.GLOWING, THREE_MINUTES)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, THREE_MINUTES), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT.get(), FIVE_MINUTES), 1.0F).build();

    private static FoodProperties.Builder food(int nutrition, float saturation, Supplier<MobEffect> effect, int duration) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation)
                .effect(() -> new MobEffectInstance(effect.get(), duration), 1.0F);
    }
}
