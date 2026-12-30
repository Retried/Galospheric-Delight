package ru.nub5s.galosphericdelight.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.nub5s.galosphericdelight.GalosphericDelight;
import ru.nub5s.galosphericdelight.registry.GDTags;
import vectorwing.farmersdelight.common.item.KnifeItem;

import java.util.List;

/** Hits creepers harder. */
@Mod.EventBusSubscriber(modid = GalosphericDelight.MODID)
public class SilverKnifeItem extends KnifeItem {
    private static final float BONUS = 4.0F;

    public SilverKnifeItem(Tier tier, Properties properties) {
        super(tier, 0.5F, -2.0F, properties);
    }

    @SubscribeEvent
    public static void onHurt(LivingHurtEvent e) {
        LivingEntity target = e.getEntity();
        // the direct entity is the attacker only for melee hits, not for arrows
        if (e.getSource().getDirectEntity() instanceof LivingEntity attacker
                && attacker == e.getSource().getEntity()
                && attacker.getMainHandItem().getItem() instanceof SilverKnifeItem
                && !e.getSource().isExplosion() && !e.getSource().isMagic()
                && (target instanceof Creeper || target.getType().is(GDTags.SILVER_KNIFE_AFFECTED))) {
            e.setAmount(e.getAmount() + BONUS);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(getDescriptionId() + ".desc").withStyle(ChatFormatting.GRAY));
    }
}
