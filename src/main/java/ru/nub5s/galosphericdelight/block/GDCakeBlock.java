package ru.nub5s.galosphericdelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import ru.nub5s.galosphericdelight.registry.GDFoodValue;
import ru.nub5s.galosphericdelight.registry.GDItemRegistry;
import vectorwing.farmersdelight.common.registry.ModEffects;
import vectorwing.farmersdelight.common.tag.ModTags;
import vectorwing.farmersdelight.common.utility.ItemUtils;

public class GDCakeBlock extends CakeBlock {
    public GDCakeBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(ItemTags.CANDLES)) {
            // a candle would turn it into the vanilla cake
            return InteractionResult.FAIL;
        }
        if (stack.is(ModTags.KNIVES)) {
            if (!level.isClientSide) {
                int bites = state.getValue(BITES);
                if (bites < MAX_BITES) {
                    level.setBlock(pos, state.setValue(BITES, bites + 1), Block.UPDATE_ALL);
                } else {
                    level.removeBlock(pos, false);
                }
                ItemUtils.spawnItemEntity(level, new ItemStack(GDItemRegistry.SALTED_CARAMEL_CAKE_SLICE.get()),
                        pos.getX() + 0.5, pos.getY() + 0.3, pos.getZ() + 0.5, -0.05, 0.0, 0.0);
                level.playSound(null, pos, SoundEvents.WOOL_BREAK, SoundSource.PLAYERS, 0.8F, 0.8F);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        InteractionResult result = super.use(state, level, pos, player, hand, hit);
        if (!level.isClientSide && result.consumesAction()) {
            player.addEffect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), GDFoodValue.MINUTE));
        }
        return result;
    }
}
