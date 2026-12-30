package ru.nub5s.galosphericdelight;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.nub5s.galosphericdelight.registry.GDBlockRegistry;

@Mod.EventBusSubscriber(modid = GalosphericDelight.MODID)
public class CuttingAzalea {
    @SubscribeEvent
    public static void onBlockRightClick(PlayerInteractEvent.RightClickBlock e) {
        Level level = e.getLevel();
        BlockPos pos = e.getPos();
        BlockState state = level.getBlockState(pos);
        if (e.getHand() != InteractionHand.MAIN_HAND || !e.getItemStack().is(Tags.Items.SHEARS) || e.getEntity().isSpectator()) {
            return;
        }
        BlockState result;
        if (state.is(Blocks.FLOWERING_AZALEA)) {
            result = Blocks.AZALEA.defaultBlockState();
        } else if (state.is(Blocks.FLOWERING_AZALEA_LEAVES)) {
            // keeps the leaves from decaying when they were placed by a player
            result = Blocks.AZALEA_LEAVES.withPropertiesOf(state);
        } else {
            return;
        }
        if (!level.mayInteract(e.getEntity(), pos) || !e.getEntity().mayUseItemAt(pos, e.getFace() == null ? Direction.UP : e.getFace(), e.getItemStack())) {
            return;
        }
        if (!level.isClientSide) {
            level.setBlock(pos, result, Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, 1.0F);
            e.getItemStack().hurtAndBreak(1, e.getEntity(), p -> p.broadcastBreakEvent(e.getHand()));
            Direction face = e.getFace() == null ? Direction.UP : e.getFace();
            level.addFreshEntity(new ItemEntity(level,
                    pos.getX() + 0.5 + face.getStepX() * 0.6,
                    pos.getY() + 0.5 + face.getStepY() * 0.6,
                    pos.getZ() + 0.5 + face.getStepZ() * 0.6,
                    new ItemStack(GDBlockRegistry.AZALEA_PETALS.get(), 1 + level.random.nextInt(2))));
        }
        e.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
        e.setCanceled(true);
    }
}
