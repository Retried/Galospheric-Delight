package ru.nub5s.galosphericdelight.registry;

import net.minecraft.core.Registry;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import ru.nub5s.galosphericdelight.GalosphericDelight;

public class GDTags {
    public static final TagKey<EntityType<?>> SILVER_KNIFE_AFFECTED = entity("silver_knife_affected");
    public static final TagKey<EntityType<?>> ALLURITE_KNIFE_UNAFFECTED = entity("allurite_knife_unaffected");
    public static final TagKey<EntityType<?>> LUMIERE_KNIFE_UNAFFECTED = entity("lumiere_knife_unaffected");
    public static final TagKey<Item> ALLURITE_REPAIR = ItemTags.create(GalosphericDelight.id("allurite_repair_materials"));
    public static final TagKey<Item> LUMIERE_REPAIR = ItemTags.create(GalosphericDelight.id("lumiere_repair_materials"));
    public static final TagKey<Item> SILVER_REPAIR = ItemTags.create(GalosphericDelight.id("silver_repair_materials"));

    private static TagKey<EntityType<?>> entity(String name) {
        return TagKey.create(Registry.ENTITY_TYPE_REGISTRY, GalosphericDelight.id(name));
    }
}
