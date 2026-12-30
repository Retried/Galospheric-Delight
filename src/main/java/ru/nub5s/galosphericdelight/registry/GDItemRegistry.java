package ru.nub5s.galosphericdelight.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.nub5s.galosphericdelight.GalosphericDelight;
import ru.nub5s.galosphericdelight.item.AirRestoringItem;
import ru.nub5s.galosphericdelight.item.EffectKnifeItem;
import ru.nub5s.galosphericdelight.item.GDCocktail;
import ru.nub5s.galosphericdelight.item.SilverKnifeItem;
import ru.nub5s.galosphericdelight.item.TooltipItemEat;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.registry.ModItems;

public class GDItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, GalosphericDelight.MODID);

    public static final RegistryObject<Item> SILVER_HAMMER = ITEMS.register("silver_hammer",
            () -> new PickaxeItem(Tiers.STONE, 1, -2.8F, properties()));
    public static final RegistryObject<Item> SILVER_KNIFE = ITEMS.register("silver_knife",
            () -> new SilverKnifeItem(tier(2, 250, 6.0F, 2.0F, 18, GDTags.SILVER_REPAIR), properties()));
    public static final RegistryObject<Item> ALLURITE_KNIFE = ITEMS.register("allurite_knife",
            () -> new EffectKnifeItem(tier(1, 200, 5.0F, 1.5F, 14, GDTags.ALLURITE_REPAIR), MobEffects.WEAKNESS, 100, GDTags.ALLURITE_KNIFE_UNAFFECTED, properties()));
    public static final RegistryObject<Item> LUMIERE_KNIFE = ITEMS.register("lumiere_knife",
            () -> new EffectKnifeItem(tier(1, 200, 5.0F, 1.5F, 14, GDTags.LUMIERE_REPAIR), MobEffects.GLOWING, 200, GDTags.LUMIERE_KNIFE_UNAFFECTED, properties()));
    public static final RegistryObject<Item> ALLURITE_DUST = basic("allurite_dust");
    public static final RegistryObject<Item> LUMIERE_DUST = basic("lumiere_dust");
    public static final RegistryObject<Item> AMETHYST_DUST = basic("amethyst_dust");
    public static final RegistryObject<Item> PINK_SALT_DUST = basic("pink_salt_dust");
    public static final RegistryObject<Item> ALLURITE_CUPCAKE = airFood("allurite_cupcake", GDFoodValue.ALLURITE_CUPCAKE, 90);
    public static final RegistryObject<Item> LUMIERE_CUPCAKE = airFood("lumiere_cupcake", GDFoodValue.LUMIERE_CUPCAKE, 90);
    public static final RegistryObject<Item> AMETHYST_CUPCAKE = airFood("amethyst_cupcake", GDFoodValue.AMETHYST_CUPCAKE, 90);
    public static final RegistryObject<Item> MEMBRANBURGER = food("membranburger", GDFoodValue.MEMBRANBURGER);
    public static final RegistryObject<Item> LUSH_SANDWICH = food("lush_sandwich", FoodValues.EGG_SANDWICH);
    public static final RegistryObject<Item> FRUITS_IN_AMETHYST_DUST = bowl("fruits_in_amethyst_dust", GDFoodValue.FRUITS_IN_AMETHYST_DUST);
    public static final RegistryObject<Item> CHICKEN_CUTS_WITH_SPARKLING_RICE = bowl("chicken_cuts_with_sparkling_rice", GDFoodValue.CHICKEN_CUTS_WITH_SPARKLING_RICE);
    public static final RegistryObject<Item> SPECTERPILLAR = food("specterpillar", FoodValues.COOKIES);
    public static final RegistryObject<Item> SPECTERPILLAR_SAUCE = bowl("specterpillar_sauce", FoodValues.TOMATO_SAUCE);
    public static final RegistryObject<Item> LICHEN_CORDYCEPS_ROLL = airFood("lichen_cordyceps_roll", GDFoodValue.LICHEN_CORDYCEPS_ROLL, 120);
    public static final RegistryObject<Item> CAVE_BARBECUE_STICK = food("cave_barbecue_stick", FoodValues.BARBECUE_STICK);
    public static final RegistryObject<Item> CAVE_PIZZA_SLICE = food("cave_pizza_slice", GDFoodValue.CAVE_PIZZA_SLICE);
    public static final RegistryObject<Item> SALTED_FISH = food("salted_fish", GDFoodValue.SALTED_FISH);
    public static final RegistryObject<Item> SALTED_CARAMEL = food("salted_caramel", GDFoodValue.SALTED_CARAMEL);
    public static final RegistryObject<Item> APPLE_IN_SALTED_CARAMEL = food("apple_in_salted_caramel", GDFoodValue.APPLE_IN_SALTED_CARAMEL);
    public static final RegistryObject<Item> APPLES_IN_CHICKEN_BROTH = bowl("apples_in_chicken_broth", GDFoodValue.APPLES_IN_CHICKEN_BROTH);
    public static final RegistryObject<Item> SALTED_CARAMEL_CAKE_SLICE = food("salted_caramel_cake_slice", GDFoodValue.SALTED_CARAMEL_CAKE_SLICE);
    public static final RegistryObject<Item> ALLURITE_PIE_SLICE = food("allurite_pie_slice", GDFoodValue.ALLURITE_PIE_SLICE);
    public static final RegistryObject<Item> LUMIERE_PIE_SLICE = food("lumiere_pie_slice", GDFoodValue.LUMIERE_PIE_SLICE);
    public static final RegistryObject<Item> AMETHYST_PIE_SLICE = food("amethyst_pie_slice", GDFoodValue.AMETHYST_PIE_SLICE);
    public static final RegistryObject<Item> ALLURITE_COCKTAIL = cocktail("allurite_cocktail", MobEffects.NIGHT_VISION);
    public static final RegistryObject<Item> LUMIERE_COCKTAIL = cocktail("lumiere_cocktail", MobEffects.GLOWING);
    public static final RegistryObject<Item> AMETHYST_COCKTAIL = cocktail("amethyst_cocktail", MobEffects.DIG_SPEED);

    // level 1 mines like stone, level 2 like iron
    private static Tier tier(int level, int uses, float speed, float damage, int enchantability, TagKey<Item> repair) {
        return new ForgeTier(level, uses, speed, damage, enchantability,
                level == 1 ? BlockTags.NEEDS_STONE_TOOL : BlockTags.NEEDS_IRON_TOOL, () -> Ingredient.of(repair));
    }

    static Item.Properties properties() {
        return new Item.Properties().tab(GalosphericDelight.TAB);
    }

    private static RegistryObject<Item> basic(String name) {
        return ITEMS.register(name, () -> new Item(properties()));
    }

    private static RegistryObject<Item> food(String name, FoodProperties food) {
        return ITEMS.register(name, () -> new TooltipItemEat(properties().food(food)));
    }

    private static RegistryObject<Item> airFood(String name, FoodProperties food, int air) {
        return ITEMS.register(name, () -> new AirRestoringItem(properties().food(food), air));
    }

    private static RegistryObject<Item> bowl(String name, FoodProperties food) {
        return ITEMS.register(name, () -> new ConsumableItem(ModItems.bowlFoodItem(food).tab(GalosphericDelight.TAB), true));
    }

    private static RegistryObject<Item> cocktail(String name, MobEffect effect) {
        return ITEMS.register(name, () -> new GDCocktail(ModItems.drinkItem().tab(GalosphericDelight.TAB), effect, GDFoodValue.MINUTE));
    }
}
