package ru.nub5s.galosphericdelight;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.MissingMappingsEvent;

import java.util.Map;

/** Worlds made with the older add-on "Galosphere Delight" keep their items and blocks as the closest counterpart. Only its registry names are used. */
@Mod.EventBusSubscriber(modid = GalosphericDelight.MODID)
public class OldModRemap {
    private static final String OLD = "galosphere_delight";
    private static final Map<String, String> NAMES = Map.ofEntries(
            Map.entry("allurite_shiny_powder", "galospheric_delight:allurite_dust"),
            Map.entry("lumiere_shiny_powder", "galospheric_delight:lumiere_dust"),
            Map.entry("silver_kitchen_hammer", "galospheric_delight:silver_hammer"),
            Map.entry("allurite_shimmer_cake", "galospheric_delight:allurite_pie"),
            Map.entry("lumiere_shimmer_cake", "galospheric_delight:lumiere_pie"),
            Map.entry("allurite_shimmer_cake_slice", "galospheric_delight:allurite_pie_slice"),
            Map.entry("lumiere_shimmer_cake_slice", "galospheric_delight:lumiere_pie_slice"),
            Map.entry("allurite_shimmer_drink", "galospheric_delight:allurite_cocktail"),
            Map.entry("lumiere_shimmer_drink", "galospheric_delight:lumiere_cocktail"),
            Map.entry("spectral_soda", "galospheric_delight:amethyst_cocktail"),
            Map.entry("lichen_crate", "galospheric_delight:lichen_cordyceps_crate"),
            Map.entry("golden_lichen_crate", "galospheric_delight:golden_lichen_cordyceps_crate"),
            Map.entry("cave_sandwich", "galospheric_delight:lush_sandwich"),
            Map.entry("cave_salad", "galospheric_delight:fruits_in_amethyst_dust"),
            Map.entry("glow_ink_pasta", "galospheric_delight:chicken_cuts_with_sparkling_rice"),
            Map.entry("shroom_platter", "galospheric_delight:apples_in_chicken_broth"),
            Map.entry("allurite_knife", "galospheric_delight:allurite_knife"),
            Map.entry("lumiere_knife", "galospheric_delight:lumiere_knife"),
            Map.entry("silver_knife", "galospheric_delight:silver_knife"));

    @SubscribeEvent
    public static void onMissing(MissingMappingsEvent event) {
        if (!ModList.get().isLoaded(OLD)) {
            remap(event, ForgeRegistries.BLOCKS);
            remap(event, ForgeRegistries.ITEMS);
        }
    }

    private static <T> void remap(MissingMappingsEvent event, IForgeRegistry<T> registry) {
        for (MissingMappingsEvent.Mapping<T> mapping : event.getMappings(registry.getRegistryKey(), OLD)) {
            String name = NAMES.get(mapping.getKey().getPath());
            if (name != null) {
                ResourceLocation target = new ResourceLocation(name);
                if (registry.containsKey(target)) {
                    mapping.remap(registry.getValue(target));
                }
            }
        }
    }
}
