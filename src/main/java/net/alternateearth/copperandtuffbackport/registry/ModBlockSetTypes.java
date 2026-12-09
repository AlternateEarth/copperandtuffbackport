package net.alternateearth.copperandtuffbackport.registry;

import net.alternateearth.copperandtuffbackport.CopperAndTuffBackport;
import net.minecraft.block.BlockSetType;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
/*? if fabric && <1.21 {*/
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
/*?}*/

public final class ModBlockSetTypes {

    // Copper doors and trapdoors are vanilla from 1.21 on; this class is empty there.
    /*? if fabric && <1.21 {*/
    public static final BlockSetType COPPER = new BlockSetTypeBuilder()
            .openableByHand(true)
            .soundGroup(BlockSoundGroup.COPPER)
            .doorCloseSound(ModSounds.BLOCK_COPPER_DOOR_CLOSE)
            .trapdoorCloseSound(ModSounds.BLOCK_COPPER_TRAPDOOR_CLOSE)
            .doorOpenSound(ModSounds.BLOCK_COPPER_DOOR_OPEN)
            .trapdoorOpenSound(ModSounds.BLOCK_COPPER_TRAPDOOR_OPEN)
            .pressurePlateClickOffSound(SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF)
            .pressurePlateClickOnSound(SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_ON)
            .buttonClickOffSound(SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF)
            .buttonClickOnSound(SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON)
            .register(new Identifier(CopperAndTuffBackport.MOD_ID, "copper"));
    /*?}*/
    /*? if forge {*/
    /*// Same values as the Fabric builder above; BlockSetType.register is public on Forge.
    public static final BlockSetType COPPER = BlockSetType.register(new BlockSetType(
            new Identifier(CopperAndTuffBackport.MOD_ID, "copper").toString(),
            true,
            BlockSoundGroup.COPPER,
            ModSounds.BLOCK_COPPER_DOOR_CLOSE,
            ModSounds.BLOCK_COPPER_DOOR_OPEN,
            ModSounds.BLOCK_COPPER_TRAPDOOR_CLOSE,
            ModSounds.BLOCK_COPPER_TRAPDOOR_OPEN,
            SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF,
            SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF,
            SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON));*/
    /*?}*/

    private ModBlockSetTypes() {
    }
}
