package ru.nub5s.galosphericdelight.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import java.util.ArrayList;
import java.util.List;

/** Gives its effect and removes one random harmful effect. */
public class GDCocktail extends DrinkableItem {
    private final MobEffect effect;
    private final int duration;

    public GDCocktail(Properties properties, MobEffect effect, int duration) {
        super(properties, false, true);
        this.effect = effect;
        this.duration = duration;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        // a new instance each time, because the game changes the one it is given
        consumer.addEffect(new MobEffectInstance(effect, duration));
        List<MobEffect> harmful = new ArrayList<>();
        for (MobEffectInstance active : consumer.getActiveEffects()) {
            if (active.getEffect().getCategory() == MobEffectCategory.HARMFUL && active.isCurativeItem(new ItemStack(Items.MILK_BUCKET))) {
                harmful.add(active.getEffect());
            }
        }
        if (!harmful.isEmpty()) {
            consumer.removeEffect(harmful.get(level.random.nextInt(harmful.size())));
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        if (Configuration.FOOD_EFFECT_TOOLTIP.get()) {
            tooltip.add(Component.translatable("potion.withDuration", effect.getDisplayName(),
                    MobEffectUtil.formatDuration(new MobEffectInstance(effect, duration), 1.0F)).withStyle(ChatFormatting.BLUE));
        }
    }
}
