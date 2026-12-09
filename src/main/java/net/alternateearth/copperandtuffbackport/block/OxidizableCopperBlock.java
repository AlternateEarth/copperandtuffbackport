package net.alternateearth.copperandtuffbackport.block;

import net.alternateearth.copperandtuffbackport.util.ModOxidation;
import net.minecraft.block.BlockState;
import net.minecraft.block.OxidizableBlock;

/** Vanilla's {@link OxidizableBlock} (used for chiseled copper), switched to this mod's oxidation table. */
public class OxidizableCopperBlock extends OxidizableBlock implements ModOxidizable {

    public OxidizableCopperBlock(OxidationLevel oxidationLevel, Settings settings) {
        super(oxidationLevel, settings);
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return ModOxidation.getIncreasedOxidationBlock(state.getBlock()).isPresent();
    }
}
