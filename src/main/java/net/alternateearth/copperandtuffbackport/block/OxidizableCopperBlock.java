package net.alternateearth.copperandtuffbackport.block;

// Vanilla has this content from 1.21 on, so this file only builds for older versions.
/*? if <1.21 {*/
import net.alternateearth.copperandtuffbackport.util.ModOxidation;
import net.minecraft.block.BlockState;
import net.minecraft.block.OxidizableBlock;

// Vanilla's OxidizableBlock (used for chiseled copper), switched to this mod's oxidation table.
public class OxidizableCopperBlock extends OxidizableBlock implements ModOxidizable {

    public OxidizableCopperBlock(OxidationLevel oxidationLevel, Settings settings) {
        super(oxidationLevel, settings);
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return ModOxidation.getIncreasedOxidationBlock(state.getBlock()).isPresent();
    }
}
/*?}*/
