package ru.nub5s.galosphericdelight.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.KnifeItem;

import java.util.List;

/** A knife that sometimes gives the target an effect. */
public class EffectKnifeItem extends KnifeItem {
    private static final float CHANCE = 0.25F;
    private final MobEffect effect;
    private final int duration;
    private final TagKey<EntityType<?>> immune;

    public EffectKnifeItem(Tier tier, MobEffect effect, int duration, TagKey<EntityType<?>> immune, Properties properties) {
        super(tier, 0.5F, -2.0F, properties);
        this.effect = effect;
        this.duration = duration;
        this.immune = immune;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!target.level.isClientSide && !target.getType().is(immune) && target.getRandom().nextFloat() < CHANCE) {
            target.addEffect(new MobEffectInstance(effect, duration), attacker);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(getDescriptionId() + ".desc").withStyle(ChatFormatting.GRAY));
    }
}
