package net.alternateearth.copperandtuffbackport.data;

// One full copy per Minecraft version range (the datagen API and output format change between them).
// From 1.21 on only the Copper Age content is generated; vanilla has the rest.
/*? if fabric && <1.21 {*/
import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.alternateearth.copperandtuffbackport.registry.ModTuffBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;

// Block drop loot tables.
public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
    public ModBlockLootTableProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate() {
        generateTrickyTrialsBackports();
        generateCopperAgeBackports();
    }

    // Content vanilla added in 1.21.
    private void generateTrickyTrialsBackports() {
        addDrop(ModCopperBlocks.CHISELED_COPPER);
        addDrop(ModTuffBlocks.CHISELED_TUFF);
        addDrop(ModTuffBlocks.CHISELED_TUFF_BRICKS);
        addDrop(ModCopperBlocks.COPPER_BULB);
        addDrop(ModCopperBlocks.COPPER_DOOR, doorDrops(ModCopperBlocks.COPPER_DOOR));
        addDrop(ModCopperBlocks.COPPER_GRATE);
        addDrop(ModCopperBlocks.COPPER_TRAPDOOR);
        addDrop(ModCopperBlocks.EXPOSED_CHISELED_COPPER);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_BULB);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_DOOR, doorDrops(ModCopperBlocks.EXPOSED_COPPER_DOOR));
        addDrop(ModCopperBlocks.EXPOSED_COPPER_GRATE);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR);
        addDrop(ModCopperBlocks.OXIDIZED_CHISELED_COPPER);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_BULB);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_DOOR, doorDrops(ModCopperBlocks.OXIDIZED_COPPER_DOOR));
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_GRATE);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR);
        addDrop(ModTuffBlocks.POLISHED_TUFF);
        addDrop(ModTuffBlocks.POLISHED_TUFF_SLAB, slabDrops(ModTuffBlocks.POLISHED_TUFF_SLAB));
        addDrop(ModTuffBlocks.POLISHED_TUFF_STAIRS);
        addDrop(ModTuffBlocks.POLISHED_TUFF_WALL);
        addDrop(ModTuffBlocks.TUFF_BRICK_SLAB, slabDrops(ModTuffBlocks.TUFF_BRICK_SLAB));
        addDrop(ModTuffBlocks.TUFF_BRICK_STAIRS);
        addDrop(ModTuffBlocks.TUFF_BRICK_WALL);
        addDrop(ModTuffBlocks.TUFF_BRICKS);
        addDrop(ModTuffBlocks.TUFF_SLAB, slabDrops(ModTuffBlocks.TUFF_SLAB));
        addDrop(ModTuffBlocks.TUFF_STAIRS);
        addDrop(ModTuffBlocks.TUFF_WALL);
        addDrop(ModCopperBlocks.WAXED_CHISELED_COPPER);
        addDrop(ModCopperBlocks.WAXED_COPPER_BULB);
        addDrop(ModCopperBlocks.WAXED_COPPER_DOOR, doorDrops(ModCopperBlocks.WAXED_COPPER_DOOR));
        addDrop(ModCopperBlocks.WAXED_COPPER_GRATE);
        addDrop(ModCopperBlocks.WAXED_COPPER_TRAPDOOR);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR, doorDrops(ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR));
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR, doorDrops(ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR));
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR, doorDrops(ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR));
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR);
        addDrop(ModCopperBlocks.WEATHERED_CHISELED_COPPER);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_BULB);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_DOOR, doorDrops(ModCopperBlocks.WEATHERED_COPPER_DOOR));
        addDrop(ModCopperBlocks.WEATHERED_COPPER_GRATE);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR);
    }

    // Content vanilla added in 1.21.9 (Copper Age).
    private void generateCopperAgeBackports() {
        addDrop(ModCopperBlocks.COPPER_BARS);
        addDrop(ModCopperBlocks.COPPER_CHAIN);
        addDrop(ModCopperBlocks.COPPER_LANTERN);
        addDrop(ModCopperBlocks.COPPER_TORCH);
        addDrop(ModCopperBlocks.COPPER_WALL_TORCH, ModCopperItems.COPPER_TORCH);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_BARS);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_BARS);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WAXED_COPPER_BARS);
        addDrop(ModCopperBlocks.WAXED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WAXED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_BARS);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_LANTERN);
    }
}
/*?}*/
/*? if fabric && >=1.21 {*/
/*import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

// Block drop loot tables.
public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
    public ModBlockLootTableProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generate() {
        generateCopperAgeBackports();
    }

    // Content vanilla added in 1.21.9 (Copper Age).
    private void generateCopperAgeBackports() {
        addDrop(ModCopperBlocks.COPPER_BARS);
        addDrop(ModCopperBlocks.COPPER_CHAIN);
        addDrop(ModCopperBlocks.COPPER_LANTERN);
        addDrop(ModCopperBlocks.COPPER_TORCH);
        addDrop(ModCopperBlocks.COPPER_WALL_TORCH, ModCopperItems.COPPER_TORCH);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_BARS);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.EXPOSED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_BARS);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.OXIDIZED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WAXED_COPPER_BARS);
        addDrop(ModCopperBlocks.WAXED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WAXED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_BARS);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_CHAIN);
        addDrop(ModCopperBlocks.WEATHERED_COPPER_LANTERN);
    }
}*/
/*?}*/
