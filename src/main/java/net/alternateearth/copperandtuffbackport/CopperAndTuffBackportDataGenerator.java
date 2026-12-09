package net.alternateearth.copperandtuffbackport;

/*? if fabric {*/
import net.alternateearth.copperandtuffbackport.data.ModBlockLootTableProvider;
import net.alternateearth.copperandtuffbackport.data.ModBlockTagProvider;
import net.alternateearth.copperandtuffbackport.data.ModItemTagProvider;
import net.alternateearth.copperandtuffbackport.data.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

/**
 * Fabric-only datagen entrypoint ("fabric-datagen" in fabric.mod.json). Its output (recipes,
 * recipe advancements, block loot tables, tags) is checked in under
 * versions/data/<minecraft version>/src/main/generated and shared as plain resources with every
 * loader for that Minecraft version, so only Fabric needs to be able to regenerate it.
 * Run with ./gradlew :<mc>-fabric:runDatagen (see docs/CONTRIBUTING.md).
 */
public class CopperAndTuffBackportDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModBlockLootTableProvider::new);
        pack.addProvider(ModBlockTagProvider::new);
        pack.addProvider(ModItemTagProvider::new);
    }
}
/*?}*/
