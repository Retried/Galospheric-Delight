package ru.nub5s.galosphericdelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.function.Supplier;

public class GDPizzaBlock extends PieBlock {
    private static final VoxelShape FLAT = Block.box(1.0, 0.0, 1.0, 15.0, 2.0, 15.0);

    public GDPizzaBlock(Properties properties, Supplier<Item> slice) {
        super(properties, slice);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return FLAT;
    }
}
