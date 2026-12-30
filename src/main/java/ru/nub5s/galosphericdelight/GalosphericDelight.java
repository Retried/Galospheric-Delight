package ru.nub5s.galosphericdelight;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import ru.nub5s.galosphericdelight.registry.GDBlockRegistry;
import ru.nub5s.galosphericdelight.registry.GDItemRegistry;

@Mod(GalosphericDelight.MODID)
public class GalosphericDelight {
    public static final String MODID = "galospheric_delight";
    public static final CreativeModeTab TAB = new CreativeModeTab(MODID) {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(GDItemRegistry.LUMIERE_DUST.get());
        }
    };

    public GalosphericDelight() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        GDBlockRegistry.BLOCKS.register(bus);
        GDItemRegistry.ITEMS.register(bus);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }
}
