package net.regions_unexplored.block.type.aquatic;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SeagrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.regions_unexplored.block.properties.type.TallHyacinthStockShape;
import net.regions_unexplored.registry.RUBlocks;

public class HyacinthBloomBlock extends SeagrassBlock {
    public HyacinthBloomBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        BlockPos abovePos = pos.above();
        FluidState aboveFluid = level.getFluidState(abovePos);
        return level.getBlockState(abovePos).is(Blocks.WATER)
            && aboveFluid.is(FluidTags.WATER)
            && aboveFluid.getAmount() == 8;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos abovePos = pos.above();
        FluidState aboveFluid = level.getFluidState(abovePos);
        if (level.getBlockState(abovePos).is(Blocks.WATER) && aboveFluid.is(FluidTags.WATER) && aboveFluid.getAmount() == 8) {
            BlockState baseState = RUBlocks.TALL_HYACINTH_STOCK.get().defaultBlockState()
                .setValue(TallHyacinthStockBlock.TALL_HYACINTH_STOCK_SHAPE, TallHyacinthStockShape.BASE_FRUSTUM);
            BlockState tipState = RUBlocks.TALL_HYACINTH_STOCK.get().defaultBlockState()
                .setValue(TallHyacinthStockBlock.TALL_HYACINTH_STOCK_SHAPE, TallHyacinthStockShape.TIP);
            level.setBlock(pos, baseState, 2);
            level.setBlock(abovePos, tipState, 2);
        }
    }
}
