package net.alternateearth.copperandtuffbackport;

import net.fabricmc.api.ModInitializer;
import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModTuffBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.alternateearth.copperandtuffbackport.registry.ModTrimItems;
import net.alternateearth.copperandtuffbackport.registry.ModItemGroup;
import net.alternateearth.copperandtuffbackport.util.ModLootSpawn;
import net.alternateearth.copperandtuffbackport.util.ModOxidation;
import net.alternateearth.copperandtuffbackport.registry.ModSounds;

public class CopperAndTuffBackport implements ModInitializer {

    public static final String MOD_ID = "copperandtuffbackport";

    @Override
    public void onInitialize() {

        ModCopperBlocks.registerBlocks();
        ModCopperItems.registerItems();
        ModTrimItems.registerItems();
        ModTuffBlocks.registerBlocks();

        ModItemGroup.addToMod();
        ModItemGroup.addToCombat();
        ModItemGroup.addToTools();
        ModItemGroup.addToIngredients();
        ModItemGroup.addToBuildingBlocks();
        ModItemGroup.addToRedstoneBlocks();
        ModItemGroup.addToFunctionalBlocks();
        ModLootSpawn.registerLootSpawns();
        ModSounds.registerSounds();
        ModOxidation.registerOxidizableBlocks();

    }
}
