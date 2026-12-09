package net.alternateearth.copperandtuffbackport.registry;

import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.EntityType;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.sound.BlockSoundGroup;
import net.alternateearth.copperandtuffbackport.block.*;
// Vanilla has (experimental) classes with these names from 1.20.3, so name ours explicitly
// rather than leave the two wildcard imports ambiguous.
/*? if <1.21 {*/
import net.alternateearth.copperandtuffbackport.block.BulbBlock;
import net.alternateearth.copperandtuffbackport.block.GrateBlock;
import net.alternateearth.copperandtuffbackport.block.OxidizableBulbBlock;
import net.alternateearth.copperandtuffbackport.block.OxidizableDoorBlock;
import net.alternateearth.copperandtuffbackport.block.OxidizableGrateBlock;
import net.alternateearth.copperandtuffbackport.block.OxidizableTrapdoorBlock;
/*?}*/

import java.util.function.ToIntFunction;

import static net.minecraft.block.Blocks.*;

public class ModCopperBlocks {

    private static final int COPPER_TORCH_LIGHT_LEVEL = 12;

    // Chiseled copper, doors, trapdoors, grates and bulbs are vanilla from 1.21 on.
    /*? if <1.21 {*/
    public static final Block CHISELED_COPPER = new OxidizableCopperBlock(Oxidizable.OxidationLevel.UNAFFECTED, AbstractBlock.Settings.copy(COPPER_BLOCK));
    public static final Block EXPOSED_CHISELED_COPPER = new OxidizableCopperBlock(Oxidizable.OxidationLevel.EXPOSED, AbstractBlock.Settings.copy(EXPOSED_COPPER));
    public static final Block OXIDIZED_CHISELED_COPPER = new OxidizableCopperBlock(Oxidizable.OxidationLevel.OXIDIZED, AbstractBlock.Settings.copy(OXIDIZED_COPPER));
    public static final Block WEATHERED_CHISELED_COPPER = new OxidizableCopperBlock(Oxidizable.OxidationLevel.WEATHERED, AbstractBlock.Settings.copy(WEATHERED_COPPER));
    public static final Block WAXED_CHISELED_COPPER = new Block(AbstractBlock.Settings.copy(CHISELED_COPPER));
    public static final Block WAXED_EXPOSED_CHISELED_COPPER = new Block(AbstractBlock.Settings.copy(EXPOSED_CHISELED_COPPER));
    public static final Block WAXED_OXIDIZED_CHISELED_COPPER = new Block(AbstractBlock.Settings.copy(OXIDIZED_CHISELED_COPPER));
    public static final Block WAXED_WEATHERED_CHISELED_COPPER = new Block(AbstractBlock.Settings.copy(WEATHERED_CHISELED_COPPER));

    public static final Block COPPER_DOOR = new OxidizableDoorBlock(ModBlockSetTypes.COPPER, Oxidizable.OxidationLevel.UNAFFECTED, AbstractBlock.Settings.create().mapColor(COPPER_BLOCK.getDefaultMapColor()).strength(3.0F, 6.0F).nonOpaque().requiresTool().pistonBehavior(PistonBehavior.DESTROY));
    public static final Block WAXED_COPPER_DOOR = new CopperDoorBlock(AbstractBlock.Settings.copy(COPPER_DOOR), ModBlockSetTypes.COPPER);
    public static final Block EXPOSED_COPPER_DOOR = new OxidizableDoorBlock(ModBlockSetTypes.COPPER, Oxidizable.OxidationLevel.EXPOSED, AbstractBlock.Settings.copy(COPPER_DOOR).mapColor(EXPOSED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_EXPOSED_COPPER_DOOR = new CopperDoorBlock(AbstractBlock.Settings.copy(EXPOSED_COPPER_DOOR), ModBlockSetTypes.COPPER);
    public static final Block OXIDIZED_COPPER_DOOR = new OxidizableDoorBlock(ModBlockSetTypes.COPPER, Oxidizable.OxidationLevel.OXIDIZED, AbstractBlock.Settings.copy(COPPER_DOOR).mapColor(OXIDIZED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_OXIDIZED_COPPER_DOOR = new CopperDoorBlock(AbstractBlock.Settings.copy(OXIDIZED_COPPER_DOOR), ModBlockSetTypes.COPPER);
    public static final Block WEATHERED_COPPER_DOOR = new OxidizableDoorBlock(ModBlockSetTypes.COPPER, Oxidizable.OxidationLevel.WEATHERED, AbstractBlock.Settings.copy(COPPER_DOOR).mapColor(WEATHERED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_WEATHERED_COPPER_DOOR = new CopperDoorBlock(AbstractBlock.Settings.copy(WEATHERED_COPPER_DOOR), ModBlockSetTypes.COPPER);

    public static final Block COPPER_TRAPDOOR = new OxidizableTrapdoorBlock(ModBlockSetTypes.COPPER, Oxidizable.OxidationLevel.UNAFFECTED, trapdoorSettings(COPPER_BLOCK.getDefaultMapColor()));
    public static final Block WAXED_COPPER_TRAPDOOR = waxedTrapdoor(COPPER_BLOCK.getDefaultMapColor());
    public static final Block EXPOSED_COPPER_TRAPDOOR = new OxidizableTrapdoorBlock(ModBlockSetTypes.COPPER, Oxidizable.OxidationLevel.EXPOSED, trapdoorSettings(EXPOSED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_EXPOSED_COPPER_TRAPDOOR = waxedTrapdoor(EXPOSED_COPPER.getDefaultMapColor());
    public static final Block OXIDIZED_COPPER_TRAPDOOR = new OxidizableTrapdoorBlock(ModBlockSetTypes.COPPER, Oxidizable.OxidationLevel.OXIDIZED, trapdoorSettings(OXIDIZED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_OXIDIZED_COPPER_TRAPDOOR = waxedTrapdoor(OXIDIZED_COPPER.getDefaultMapColor());
    public static final Block WEATHERED_COPPER_TRAPDOOR = new OxidizableTrapdoorBlock(ModBlockSetTypes.COPPER, Oxidizable.OxidationLevel.WEATHERED, trapdoorSettings(WEATHERED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_WEATHERED_COPPER_TRAPDOOR = waxedTrapdoor(WEATHERED_COPPER.getDefaultMapColor());

    public static final Block COPPER_GRATE = new OxidizableGrateBlock(Oxidizable.OxidationLevel.UNAFFECTED, grateSettings(MapColor.ORANGE));
    public static final Block WAXED_COPPER_GRATE = new GrateBlock(grateSettings(MapColor.ORANGE));
    public static final Block EXPOSED_COPPER_GRATE = new OxidizableGrateBlock(Oxidizable.OxidationLevel.EXPOSED, grateSettings(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Block WAXED_EXPOSED_COPPER_GRATE = new GrateBlock(grateSettings(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Block WEATHERED_COPPER_GRATE = new OxidizableGrateBlock(Oxidizable.OxidationLevel.WEATHERED, grateSettings(MapColor.DARK_AQUA));
    public static final Block WAXED_WEATHERED_COPPER_GRATE = new GrateBlock(grateSettings(MapColor.DARK_AQUA));
    public static final Block OXIDIZED_COPPER_GRATE = new OxidizableGrateBlock(Oxidizable.OxidationLevel.OXIDIZED, grateSettings(MapColor.TEAL));
    public static final Block WAXED_OXIDIZED_COPPER_GRATE = new GrateBlock(grateSettings(MapColor.TEAL));

    public static final Block COPPER_BULB = new OxidizableBulbBlock(Oxidizable.OxidationLevel.UNAFFECTED, bulbSettings(COPPER_BLOCK.getDefaultMapColor(), 15));
    public static final Block WAXED_COPPER_BULB = new BulbBlock(bulbSettings(COPPER_BLOCK.getDefaultMapColor(), 15));
    public static final Block EXPOSED_COPPER_BULB = new OxidizableBulbBlock(Oxidizable.OxidationLevel.EXPOSED, bulbSettings(MapColor.TERRACOTTA_LIGHT_GRAY, 12));
    public static final Block WAXED_EXPOSED_COPPER_BULB = new BulbBlock(bulbSettings(MapColor.TERRACOTTA_LIGHT_GRAY, 12));
    public static final Block WEATHERED_COPPER_BULB = new OxidizableBulbBlock(Oxidizable.OxidationLevel.WEATHERED, bulbSettings(MapColor.DARK_AQUA, 8));
    public static final Block WAXED_WEATHERED_COPPER_BULB = new BulbBlock(bulbSettings(MapColor.DARK_AQUA, 8));
    public static final Block OXIDIZED_COPPER_BULB = new OxidizableBulbBlock(Oxidizable.OxidationLevel.OXIDIZED, bulbSettings(MapColor.TEAL, 4));
    public static final Block WAXED_OXIDIZED_COPPER_BULB = new BulbBlock(bulbSettings(MapColor.TEAL, 4));
    /*?}*/

    public static final Block COPPER_LANTERN = new OxidizableLanternBlock(Oxidizable.OxidationLevel.UNAFFECTED, AbstractBlock.Settings.copy(LANTERN));
    public static final Block WAXED_COPPER_LANTERN = new LanternBlock(AbstractBlock.Settings.copy(COPPER_LANTERN));
    public static final Block EXPOSED_COPPER_LANTERN = new OxidizableLanternBlock(Oxidizable.OxidationLevel.EXPOSED, AbstractBlock.Settings.copy(COPPER_LANTERN));
    public static final Block WAXED_EXPOSED_COPPER_LANTERN = new LanternBlock(AbstractBlock.Settings.copy(EXPOSED_COPPER_LANTERN));
    public static final Block WEATHERED_COPPER_LANTERN = new OxidizableLanternBlock(Oxidizable.OxidationLevel.WEATHERED, AbstractBlock.Settings.copy(COPPER_LANTERN));
    public static final Block WAXED_WEATHERED_COPPER_LANTERN = new LanternBlock(AbstractBlock.Settings.copy(WEATHERED_COPPER_LANTERN));
    public static final Block OXIDIZED_COPPER_LANTERN = new OxidizableLanternBlock(Oxidizable.OxidationLevel.OXIDIZED, AbstractBlock.Settings.copy(COPPER_LANTERN));
    public static final Block WAXED_OXIDIZED_COPPER_LANTERN = new LanternBlock(AbstractBlock.Settings.copy(OXIDIZED_COPPER_LANTERN));

    public static final Block COPPER_CHAIN = new OxidizableChainBlock(Oxidizable.OxidationLevel.UNAFFECTED, AbstractBlock.Settings.copy(CHAIN));
    public static final Block WAXED_COPPER_CHAIN = new ChainBlock(AbstractBlock.Settings.copy(COPPER_CHAIN));
    public static final Block EXPOSED_COPPER_CHAIN = new OxidizableChainBlock(Oxidizable.OxidationLevel.EXPOSED, AbstractBlock.Settings.copy(COPPER_CHAIN).mapColor(EXPOSED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_EXPOSED_COPPER_CHAIN = new ChainBlock(AbstractBlock.Settings.copy(EXPOSED_COPPER_CHAIN));
    public static final Block WEATHERED_COPPER_CHAIN = new OxidizableChainBlock(Oxidizable.OxidationLevel.WEATHERED, AbstractBlock.Settings.copy(COPPER_CHAIN).mapColor(WEATHERED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_WEATHERED_COPPER_CHAIN = new ChainBlock(AbstractBlock.Settings.copy(WEATHERED_COPPER_CHAIN));
    public static final Block OXIDIZED_COPPER_CHAIN = new OxidizableChainBlock(Oxidizable.OxidationLevel.OXIDIZED, AbstractBlock.Settings.copy(COPPER_CHAIN).mapColor(OXIDIZED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_OXIDIZED_COPPER_CHAIN = new ChainBlock(AbstractBlock.Settings.copy(OXIDIZED_COPPER_CHAIN));

    public static final Block COPPER_BARS = new OxidizableBarBlock(Oxidizable.OxidationLevel.UNAFFECTED, AbstractBlock.Settings.copy(IRON_BARS).sounds(BlockSoundGroup.COPPER));
    public static final Block WAXED_COPPER_BARS = new PaneBlock(AbstractBlock.Settings.copy(COPPER_BARS));
    public static final Block EXPOSED_COPPER_BARS = new OxidizableBarBlock(Oxidizable.OxidationLevel.EXPOSED, AbstractBlock.Settings.copy(COPPER_BARS).mapColor(EXPOSED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_EXPOSED_COPPER_BARS = new PaneBlock(AbstractBlock.Settings.copy(EXPOSED_COPPER_BARS));
    public static final Block OXIDIZED_COPPER_BARS = new OxidizableBarBlock(Oxidizable.OxidationLevel.OXIDIZED, AbstractBlock.Settings.copy(COPPER_BARS).mapColor(OXIDIZED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_OXIDIZED_COPPER_BARS = new PaneBlock(AbstractBlock.Settings.copy(OXIDIZED_COPPER_BARS));
    public static final Block WEATHERED_COPPER_BARS = new OxidizableBarBlock(Oxidizable.OxidationLevel.WEATHERED, AbstractBlock.Settings.copy(COPPER_BARS).mapColor(WEATHERED_COPPER.getDefaultMapColor()));
    public static final Block WAXED_WEATHERED_COPPER_BARS = new PaneBlock(AbstractBlock.Settings.copy(WEATHERED_COPPER_BARS));

    // Torch constructors take the particle first from 1.20.3.
    /*? if <1.20.3 {*/
    public static final Block COPPER_TORCH = new TorchBlock(AbstractBlock.Settings.copy(Blocks.TORCH).luminance(state -> COPPER_TORCH_LIGHT_LEVEL), ModParticles.COPPER_FLAME);
    public static final Block COPPER_WALL_TORCH = new WallTorchBlock(AbstractBlock.Settings.copy(COPPER_TORCH), ModParticles.COPPER_FLAME);
    /*?} else {*/
    /*public static final Block COPPER_TORCH = new TorchBlock(ModParticles.COPPER_FLAME, AbstractBlock.Settings.copy(Blocks.TORCH).luminance(state -> COPPER_TORCH_LIGHT_LEVEL));
    public static final Block COPPER_WALL_TORCH = new WallTorchBlock(ModParticles.COPPER_FLAME, AbstractBlock.Settings.copy(COPPER_TORCH));*/
    /*?}*/

    public static void registerBlocks() {

    /*? if <1.21 {*/
        register("chiseled_copper", CHISELED_COPPER);
        register("exposed_chiseled_copper", EXPOSED_CHISELED_COPPER);
        register("oxidized_chiseled_copper", OXIDIZED_CHISELED_COPPER);
        register("weathered_chiseled_copper", WEATHERED_CHISELED_COPPER);
        register("waxed_chiseled_copper", WAXED_CHISELED_COPPER);
        register("waxed_exposed_chiseled_copper", WAXED_EXPOSED_CHISELED_COPPER);
        register("waxed_oxidized_chiseled_copper", WAXED_OXIDIZED_CHISELED_COPPER);
        register("waxed_weathered_chiseled_copper", WAXED_WEATHERED_CHISELED_COPPER);

        register("copper_door", COPPER_DOOR);
        register("exposed_copper_door", EXPOSED_COPPER_DOOR);
        register("oxidized_copper_door", OXIDIZED_COPPER_DOOR);
        register("weathered_copper_door", WEATHERED_COPPER_DOOR);
        register("waxed_copper_door", WAXED_COPPER_DOOR);
        register("waxed_exposed_copper_door", WAXED_EXPOSED_COPPER_DOOR);
        register("waxed_oxidized_copper_door", WAXED_OXIDIZED_COPPER_DOOR);
        register("waxed_weathered_copper_door", WAXED_WEATHERED_COPPER_DOOR);

        register("copper_trapdoor", COPPER_TRAPDOOR);
        register("exposed_copper_trapdoor", EXPOSED_COPPER_TRAPDOOR);
        register("oxidized_copper_trapdoor", OXIDIZED_COPPER_TRAPDOOR);
        register("weathered_copper_trapdoor", WEATHERED_COPPER_TRAPDOOR);
        register("waxed_copper_trapdoor", WAXED_COPPER_TRAPDOOR);
        register("waxed_exposed_copper_trapdoor", WAXED_EXPOSED_COPPER_TRAPDOOR);
        register("waxed_oxidized_copper_trapdoor", WAXED_OXIDIZED_COPPER_TRAPDOOR);
        register("waxed_weathered_copper_trapdoor", WAXED_WEATHERED_COPPER_TRAPDOOR);

        register("copper_grate", COPPER_GRATE);
        register("exposed_copper_grate", EXPOSED_COPPER_GRATE);
        register("oxidized_copper_grate", OXIDIZED_COPPER_GRATE);
        register("weathered_copper_grate", WEATHERED_COPPER_GRATE);
        register("waxed_copper_grate", WAXED_COPPER_GRATE);
        register("waxed_exposed_copper_grate", WAXED_EXPOSED_COPPER_GRATE);
        register("waxed_oxidized_copper_grate", WAXED_OXIDIZED_COPPER_GRATE);
        register("waxed_weathered_copper_grate", WAXED_WEATHERED_COPPER_GRATE);

        register("copper_bulb", COPPER_BULB);
        register("exposed_copper_bulb", EXPOSED_COPPER_BULB);
        register("oxidized_copper_bulb", OXIDIZED_COPPER_BULB);
        register("weathered_copper_bulb", WEATHERED_COPPER_BULB);
        register("waxed_copper_bulb", WAXED_COPPER_BULB);
        register("waxed_exposed_copper_bulb", WAXED_EXPOSED_COPPER_BULB);
        register("waxed_oxidized_copper_bulb", WAXED_OXIDIZED_COPPER_BULB);
        register("waxed_weathered_copper_bulb", WAXED_WEATHERED_COPPER_BULB);
    /*?}*/

        register("copper_lantern", COPPER_LANTERN);
        register("exposed_copper_lantern", EXPOSED_COPPER_LANTERN);
        register("oxidized_copper_lantern", OXIDIZED_COPPER_LANTERN);
        register("weathered_copper_lantern", WEATHERED_COPPER_LANTERN);
        register("waxed_copper_lantern", WAXED_COPPER_LANTERN);
        register("waxed_exposed_copper_lantern", WAXED_EXPOSED_COPPER_LANTERN);
        register("waxed_oxidized_copper_lantern", WAXED_OXIDIZED_COPPER_LANTERN);
        register("waxed_weathered_copper_lantern", WAXED_WEATHERED_COPPER_LANTERN);

        register("copper_chain", COPPER_CHAIN);
        register("exposed_copper_chain", EXPOSED_COPPER_CHAIN);
        register("oxidized_copper_chain", OXIDIZED_COPPER_CHAIN);
        register("weathered_copper_chain", WEATHERED_COPPER_CHAIN);
        register("waxed_copper_chain", WAXED_COPPER_CHAIN);
        register("waxed_exposed_copper_chain", WAXED_EXPOSED_COPPER_CHAIN);
        register("waxed_oxidized_copper_chain", WAXED_OXIDIZED_COPPER_CHAIN);
        register("waxed_weathered_copper_chain", WAXED_WEATHERED_COPPER_CHAIN);

        register("copper_bars", COPPER_BARS);
        register("exposed_copper_bars", EXPOSED_COPPER_BARS);
        register("oxidized_copper_bars", OXIDIZED_COPPER_BARS);
        register("weathered_copper_bars", WEATHERED_COPPER_BARS);
        register("waxed_copper_bars", WAXED_COPPER_BARS);
        register("waxed_exposed_copper_bars", WAXED_EXPOSED_COPPER_BARS);
        register("waxed_oxidized_copper_bars", WAXED_OXIDIZED_COPPER_BARS);
        register("waxed_weathered_copper_bars", WAXED_WEATHERED_COPPER_BARS);

        registerBlockOnly("copper_torch", COPPER_TORCH);
        registerBlockOnly("copper_wall_torch", COPPER_WALL_TORCH);
    }

    // Vanilla's AbstractBlock.Settings.copy() does not copy the spawning/solid/suffocation/vision
    // predicates (Fabric API's old FabricBlockSettings.copyOf() did). Each family that sets them
    // builds its settings here instead, so every oxidation stage and its waxed twin get them.
    /*? if <1.21 {*/
    private static AbstractBlock.Settings grateSettings(MapColor color) {
        return AbstractBlock.Settings.create().strength(3.0F, 6.0F).sounds(ModSounds.COPPER_GRATE).mapColor(color).nonOpaque().requiresTool()
                .allowsSpawning(ModCopperBlocks::never).solidBlock(ModCopperBlocks::never).suffocates(ModCopperBlocks::never).blockVision(ModCopperBlocks::never);
    }

    private static AbstractBlock.Settings trapdoorSettings(MapColor color) {
        return AbstractBlock.Settings.create().mapColor(color).strength(3.0F, 6.0F).requiresTool().nonOpaque().allowsSpawning(ModCopperBlocks::never);
    }

    private static Block waxedTrapdoor(MapColor color) {
/*?}*/
// 1.20.3 swapped the door/trapdoor constructor arguments.
/*? if <1.20.3 {*/
        return new TrapdoorBlock(trapdoorSettings(color), ModBlockSetTypes.COPPER);
/*?}*/
/*? if >=1.20.3 && <1.21 {*/
/*        return new TrapdoorBlock(ModBlockSetTypes.COPPER, trapdoorSettings(color));*/
/*?}*/
/*? if <1.21 {*/
    }

    private static AbstractBlock.Settings bulbSettings(MapColor color, int litLightLevel) {
        return AbstractBlock.Settings.create().mapColor(color).strength(3.0F, 6.0F).sounds(ModSounds.COPPER_BULB).requiresTool()
                .solidBlock(ModCopperBlocks::never).luminance(litLightLevel(litLightLevel));
    }

    // Local copies of Blocks.never / Blocks.createLightLevelFromLitBlockState, which are private in
    // vanilla (Fabric API makes them reachable on Fabric only).
    private static boolean never(BlockState state, BlockView world, BlockPos pos) {
        return false;
    }

    private static boolean never(BlockState state, BlockView world, BlockPos pos, EntityType<?> type) {
        return false;
    }

    private static ToIntFunction<BlockState> litLightLevel(int litLevel) {
        return state -> state.get(Properties.LIT) ? litLevel : 0;
    }
    /*?}*/

    private static void registerBlockOnly(String name, Block block) {
        ModRegistrar.register(Registries.BLOCK, name, block);
    }

    private static void register(String name, Block block) {
        ModRegistrar.register(Registries.BLOCK, name, block);
        ModRegistrar.register(Registries.ITEM, name, new BlockItem(block, new Item.Settings()));
    }
}