package ru.nub5s.galosphericdelight.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Cordyceps foods give some breath back under water, like the lichen cordyceps of Galosphere. */
public class AirRestoringItem extends TooltipItemEat {
    private final int air;

    public AirRestoringItem(Properties properties, int air) {
        super(properties);
        this.air = air;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity.getAirSupply() < entity.getMaxAirSupply()) {
            entity.setAirSupply(Math.min(entity.getAirSupply() + air, entity.getMaxAirSupply()));
        }
        return super.finishUsingItem(stack, level, entity);
    }
}
