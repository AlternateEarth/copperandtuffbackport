package net.alternateearth.copperandtuffbackport.block;

// Vanilla has this content from 1.21 on, so this file only builds for older versions.
/*? if <1.21 {*/
import net.alternateearth.copperandtuffbackport.util.ModOxidation;
import net.minecraft.block.BlockSetType;
import net.minecraft.block.BlockState;
import net.minecraft.block.Oxidizable;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class OxidizableTrapdoorBlock extends TrapdoorBlock implements ModOxidizable {

    private final OxidationLevel oxidationLevel;


    public OxidizableTrapdoorBlock(BlockSetType type, OxidationLevel oxidationLevel, Settings settings) {
/*?}*/
// 1.20.3 swapped the door/trapdoor constructor arguments.
/*? if <1.20.3 {*/
        super(settings, type);
/*?}*/
/*? if >=1.20.3 && <1.21 {*/
/*        super(type, settings);*/
/*?}*/
/*? if <1.21 {*/
        this.oxidationLevel = oxidationLevel;
    }

    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        this.tickDegradation(state, world, pos, random);
    }

    public boolean hasRandomTicks(BlockState state) {
        return ModOxidation.getIncreasedOxidationBlock(state.getBlock()).isPresent();
    }

    public OxidationLevel getDegradationLevel() {
        return this.oxidationLevel;
    }
}
/*?}*/
