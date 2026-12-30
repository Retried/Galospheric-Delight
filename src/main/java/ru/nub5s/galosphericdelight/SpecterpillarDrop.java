package ru.nub5s.galosphericdelight;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.orcinus.galosphere.init.GEntityTypes;
import ru.nub5s.galosphericdelight.registry.GDItemRegistry;

@Mod.EventBusSubscriber(modid = GalosphericDelight.MODID)
public class SpecterpillarDrop {
    @SubscribeEvent
    public static void onDrops(LivingDropsEvent e) {
        LivingEntity entity = e.getEntity();
        if (entity.getType() == GEntityTypes.SPECTERPILLAR.get()) {
            e.getDrops().add(new ItemEntity(entity.level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(GDItemRegistry.SPECTERPILLAR.get())));
        }
    }
}
