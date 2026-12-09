package net.alternateearth.copperandtuffbackport.block;

import net.alternateearth.copperandtuffbackport.util.ModOxidation;
import net.minecraft.block.BlockState;
import net.minecraft.block.Oxidizable;

import java.util.Optional;

/**
 * {@link Oxidizable}, but reading this mod's own oxidation table ({@link ModOxidation}) instead of
 * vanilla's. Vanilla's table only lists this mod's blocks on Fabric (via Fabric API); on Forge it
 * never does, so the blocks look themselves up here on every loader.
 * <p>
 * Implementing blocks should also override {@code hasRandomTicks} with
 * {@code ModOxidation.getIncreasedOxidationBlock(state.getBlock()).isPresent()}.
 */
public interface ModOxidizable extends Oxidizable {
    @Override
    default Optional<BlockState> getDegradationResult(BlockState state) {
        return ModOxidation.getIncreasedOxidationBlock(state.getBlock()).map(block -> block.getStateWithProperties(state));
    }
}
