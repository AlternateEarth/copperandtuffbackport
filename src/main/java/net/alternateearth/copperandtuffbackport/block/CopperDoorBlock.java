package net.alternateearth.copperandtuffbackport.block;

// Vanilla has this content from 1.21 on, so this file only builds for older versions.
/*? if <1.21 {*/
import net.minecraft.block.*;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldAccess;

public class CopperDoorBlock extends DoorBlock {

    public CopperDoorBlock(AbstractBlock.Settings settings, BlockSetType type) {
/*?}*/
// 1.20.3 swapped the door/trapdoor constructor arguments.
/*? if <1.20.3 {*/
        super(settings, type);
/*?}*/
/*? if >=1.20.3 && <1.21 {*/
/*        super(type, settings);*/
/*?}*/
/*? if <1.21 {*/
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        DoubleBlockHalf doubleBlockHalf = state.get(HALF);
        if (direction.getAxis() == Direction.Axis.Y && doubleBlockHalf == DoubleBlockHalf.LOWER == (direction == Direction.UP)) {
            return neighborState.getBlock() instanceof DoorBlock && neighborState.get(HALF) != doubleBlockHalf ? neighborState.with(HALF, doubleBlockHalf) : Blocks.AIR.getDefaultState();
        } else {
            return doubleBlockHalf == DoubleBlockHalf.LOWER && direction == Direction.DOWN && !state.canPlaceAt(world, pos) ? Blocks.AIR.getDefaultState() : super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
        }
    }

}
/*?}*/
