package net.alternateearth.copperandtuffbackport.registry;

import net.alternateearth.copperandtuffbackport.CopperAndTuffBackport;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
/*? if fabric {*/
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
/*?}*/
/*? if forge {*/
/*import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
*/
/*?}*/
/*? if neoforge {*/
/*import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
*/
/*?}*/

/**
 * This mod's own creative tab, plus where its items slot into the vanilla tabs.
 * <p>
 * The entry lists are written once against {@link TabEntries}; each loader adapts its own
 * creative-tab API to it (Fabric's ItemGroupEvents, Forge's and NeoForge's
 * BuildCreativeModeTabContentsEvent).
 */
public class ModItemGroup {
    public static final RegistryKey<ItemGroup> BACKPORT_MOD_ITEM_GROUP_KEY = RegistryKey.of(RegistryKeys.ITEM_GROUP,
            ModRegistrar.id("copper_and_tuff_backport"));

    /*? if fabric {*/
    private static final ItemGroup.Builder BUILDER = FabricItemGroup.builder();
    /*?} else {*/
    /*private static final ItemGroup.Builder BUILDER = ItemGroup.builder();*/
    /*?}*/

    public static final ItemGroup BACKPORT_MOD_ITEM_GROUP = BUILDER
            /*? if <1.21 {*/
            .icon(() -> new ItemStack(ModCopperBlocks.CHISELED_COPPER))
            /*?} else {*/
            /*.icon(() -> new ItemStack(ModCopperBlocks.COPPER_LANTERN))*/
            /*?}*/
            .displayName(Text.translatable("copperandtuffbackport.identifier"))
            .entries((context, entries) -> addToMod(new TabEntries() {
                @Override
                public void add(ItemConvertible item) {
                    entries.add(item);
                }

                @Override
                public void addAfter(ItemConvertible after, ItemConvertible item) {
                    entries.add(item);
                }

                @Override
                public void addBefore(ItemConvertible before, ItemConvertible item) {
                    entries.add(item);
                }
            }))
            .build();

    /** The subset of each loader's creative-tab API that the entry lists below use. */
    public interface TabEntries {
        void add(ItemConvertible item);

        void addAfter(ItemConvertible after, ItemConvertible item);

        void addBefore(ItemConvertible before, ItemConvertible item);
    }

    public static void registerItemGroup() {
        ModRegistrar.register(Registries.ITEM_GROUP, BACKPORT_MOD_ITEM_GROUP_KEY.getValue().getPath(), BACKPORT_MOD_ITEM_GROUP);
    }

    /** Adds this mod's items to the vanilla tab with the given key, if it is one this mod adds to. */
    private static void addToVanillaTab(RegistryKey<ItemGroup> tab, TabEntries content) {
        if (tab.equals(ItemGroups.COMBAT)) {
            addToCombat(content);
        } else if (tab.equals(ItemGroups.TOOLS)) {
            addToTools(content);
        } else if (tab.equals(ItemGroups.INGREDIENTS)) {
            addToIngredients(content);
        } else if (tab.equals(ItemGroups.BUILDING_BLOCKS)) {
            addToBuildingBlocks(content);
        } else if (tab.equals(ItemGroups.REDSTONE)) {
            addToRedstoneBlocks(content);
        } else if (tab.equals(ItemGroups.FUNCTIONAL)) {
            addToFunctionalBlocks(content);
        }
    }

    /*? if fabric {*/
    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> addToVanillaTab(ItemGroups.COMBAT, fabricEntries(entries)));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> addToVanillaTab(ItemGroups.TOOLS, fabricEntries(entries)));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> addToVanillaTab(ItemGroups.INGREDIENTS, fabricEntries(entries)));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> addToVanillaTab(ItemGroups.BUILDING_BLOCKS, fabricEntries(entries)));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(entries -> addToVanillaTab(ItemGroups.REDSTONE, fabricEntries(entries)));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> addToVanillaTab(ItemGroups.FUNCTIONAL, fabricEntries(entries)));
    }

    private static TabEntries fabricEntries(FabricItemGroupEntries entries) {
        return new TabEntries() {
            @Override
            public void add(ItemConvertible item) {
                entries.add(item);
            }

            @Override
            public void addAfter(ItemConvertible after, ItemConvertible item) {
                entries.addAfter(after, item);
            }

            @Override
            public void addBefore(ItemConvertible before, ItemConvertible item) {
                entries.addBefore(before, item);
            }
        };
    }
    /*?}*/

    /*? if forge {*/
    /*public static void onBuildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        addToVanillaTab(event.getTabKey(), new TabEntries() {
            @Override
            public void add(ItemConvertible item) {
                event.add(item);
            }

            @Override
            public void addAfter(ItemConvertible after, ItemConvertible item) {
                event.getEntries().putAfter(new ItemStack(after), new ItemStack(item), ItemGroup.StackVisibility.PARENT_AND_SEARCH_TABS);
            }

            @Override
            public void addBefore(ItemConvertible before, ItemConvertible item) {
                event.getEntries().putBefore(new ItemStack(before), new ItemStack(item), ItemGroup.StackVisibility.PARENT_AND_SEARCH_TABS);
            }
        });
    }*/
    /*?}*/

    /*? if neoforge {*/
    /*public static void onBuildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        addToVanillaTab(event.getTabKey(), new TabEntries() {
            @Override
            public void add(ItemConvertible item) {
                event.add(item);
            }

            @Override
            public void addAfter(ItemConvertible after, ItemConvertible item) {
                insert(event, after, item, true);
            }

            @Override
            public void addBefore(ItemConvertible before, ItemConvertible item) {
                insert(event, before, item, false);
            }
        });
    }

    // NeoForge throws if the anchor isn't in the tab (Forge and Fabric append instead), so check
    // each of the tab's two lists and fall back to appending, the same as the other loaders.
    private static void insert(BuildCreativeModeTabContentsEvent event, ItemConvertible anchor, ItemConvertible item, boolean after) {
        ItemStack anchorStack = new ItemStack(anchor);
        ItemStack stack = new ItemStack(item);
        insert(event, event.getParentEntries().contains(anchorStack), anchorStack, stack, after, ItemGroup.StackVisibility.PARENT_TAB_ONLY);
        insert(event, event.getSearchEntries().contains(anchorStack), anchorStack, stack, after, ItemGroup.StackVisibility.SEARCH_TAB_ONLY);
    }

    private static void insert(BuildCreativeModeTabContentsEvent event, boolean anchorPresent, ItemStack anchor, ItemStack stack,
                               boolean after, ItemGroup.StackVisibility visibility) {
        if (!anchorPresent) {
            event.add(stack, visibility);
        } else if (after) {
            event.insertAfter(anchor, stack, visibility);
        } else {
            event.insertBefore(anchor, stack, visibility);
        }
    }*/
    /*?}*/

    private static void addToMod(TabEntries content) {
            // Tools and Weapons
            content.add(ModCopperItems.COPPER_SWORD);
            content.add(ModCopperItems.COPPER_AXE);
            content.add(ModCopperItems.COPPER_HOE);
            content.add(ModCopperItems.COPPER_SHOVEL);
            content.add(ModCopperItems.COPPER_PICKAXE);

            // Armor
            content.add(ModCopperItems.COPPER_HELMET);
            content.add(ModCopperItems.COPPER_CHESTPLATE);
            content.add(ModCopperItems.COPPER_LEGGINGS);
            content.add(ModCopperItems.COPPER_BOOTS);
            content.add(ModCopperItems.COPPER_HORSE_ARMOR);

            // Miscellaneous
            content.add(ModCopperItems.COPPER_NUGGET);
            content.add(ModCopperItems.COPPER_TORCH);
            content.add(ModCopperBlocks.COPPER_LANTERN);
            content.add(ModCopperBlocks.EXPOSED_COPPER_LANTERN);
            content.add(ModCopperBlocks.WEATHERED_COPPER_LANTERN);
            content.add(ModCopperBlocks.OXIDIZED_COPPER_LANTERN);
            content.add(ModCopperBlocks.WAXED_COPPER_LANTERN);
            content.add(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN);
            content.add(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN);
            content.add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN);

            // Blocks
            /*? if <1.21 {*/
            content.add(ModCopperBlocks.CHISELED_COPPER);
            content.add(ModCopperBlocks.EXPOSED_CHISELED_COPPER);
            content.add(ModCopperBlocks.WEATHERED_CHISELED_COPPER);
            content.add(ModCopperBlocks.OXIDIZED_CHISELED_COPPER);
            content.add(ModCopperBlocks.WAXED_CHISELED_COPPER);
            content.add(ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER);
            content.add(ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER);
            content.add(ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER);

            content.add(ModCopperBlocks.COPPER_DOOR);
            content.add(ModCopperBlocks.EXPOSED_COPPER_DOOR);
            content.add(ModCopperBlocks.WEATHERED_COPPER_DOOR);
            content.add(ModCopperBlocks.OXIDIZED_COPPER_DOOR);
            content.add(ModCopperBlocks.WAXED_COPPER_DOOR);
            content.add(ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR);
            content.add(ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR);
            content.add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR);

            content.add(ModCopperBlocks.COPPER_TRAPDOOR);
            content.add(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR);
            content.add(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR);
            content.add(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR);
            content.add(ModCopperBlocks.WAXED_COPPER_TRAPDOOR);
            content.add(ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR);
            content.add(ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR);
            content.add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR);

            content.add(ModCopperBlocks.COPPER_GRATE);
            content.add(ModCopperBlocks.EXPOSED_COPPER_GRATE);
            content.add(ModCopperBlocks.WEATHERED_COPPER_GRATE);
            content.add(ModCopperBlocks.OXIDIZED_COPPER_GRATE);
            content.add(ModCopperBlocks.WAXED_COPPER_GRATE);
            content.add(ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE);
            content.add(ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE);
            content.add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE);

            content.add(ModCopperBlocks.COPPER_BULB);
            content.add(ModCopperBlocks.EXPOSED_COPPER_BULB);
            content.add(ModCopperBlocks.WEATHERED_COPPER_BULB);
            content.add(ModCopperBlocks.OXIDIZED_COPPER_BULB);
            content.add(ModCopperBlocks.WAXED_COPPER_BULB);
            content.add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB);
            content.add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB);
            content.add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB);
            /*?}*/

            content.add(ModCopperBlocks.COPPER_CHAIN);
            content.add(ModCopperBlocks.EXPOSED_COPPER_CHAIN);
            content.add(ModCopperBlocks.WEATHERED_COPPER_CHAIN);
            content.add(ModCopperBlocks.OXIDIZED_COPPER_CHAIN);
            content.add(ModCopperBlocks.WAXED_COPPER_CHAIN);
            content.add(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN);
            content.add(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN);
            content.add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN);

            content.add(ModCopperBlocks.COPPER_BARS);
            content.add(ModCopperBlocks.EXPOSED_COPPER_BARS);
            content.add(ModCopperBlocks.WEATHERED_COPPER_BARS);
            content.add(ModCopperBlocks.OXIDIZED_COPPER_BARS);
            content.add(ModCopperBlocks.WAXED_COPPER_BARS);
            content.add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS);
            content.add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS);
            content.add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS);

            /*? if <1.21 {*/
            content.add(ModTuffBlocks.TUFF_STAIRS);
            content.add(ModTuffBlocks.TUFF_SLAB);
            content.add(ModTuffBlocks.TUFF_WALL);
            content.add(ModTuffBlocks.CHISELED_TUFF);
            content.add(ModTuffBlocks.POLISHED_TUFF);
            content.add(ModTuffBlocks.POLISHED_TUFF_STAIRS);
            content.add(ModTuffBlocks.POLISHED_TUFF_SLAB);
            content.add(ModTuffBlocks.POLISHED_TUFF_WALL);
            content.add(ModTuffBlocks.TUFF_BRICKS);
            content.add(ModTuffBlocks.TUFF_BRICK_STAIRS);
            content.add(ModTuffBlocks.TUFF_BRICK_SLAB);
            content.add(ModTuffBlocks.TUFF_BRICK_WALL);
            content.add(ModTuffBlocks.CHISELED_TUFF_BRICKS);
            /*?}*/

            // Trims
            /*? if <1.21 {*/
            content.add(ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE);
            /*?}*/
    }

    private static void addToCombat(TabEntries content) {
            content.addAfter(Items.LEATHER_BOOTS, ModCopperItems.COPPER_HELMET);
            content.addAfter(ModCopperItems.COPPER_HELMET, ModCopperItems.COPPER_CHESTPLATE);
            content.addAfter(ModCopperItems.COPPER_CHESTPLATE, ModCopperItems.COPPER_LEGGINGS);
            content.addAfter(ModCopperItems.COPPER_LEGGINGS, ModCopperItems.COPPER_BOOTS);

            content.addAfter(Items.LEATHER_HORSE_ARMOR, ModCopperItems.COPPER_HORSE_ARMOR);

            content.addAfter(Items.STONE_SWORD, ModCopperItems.COPPER_SWORD);
            content.addAfter(Items.STONE_AXE, ModCopperItems.COPPER_AXE);
    }

    private static void addToTools(TabEntries content) {
            content.addAfter(Items.STONE_HOE, ModCopperItems.COPPER_SHOVEL);
            content.addAfter(ModCopperItems.COPPER_SHOVEL, ModCopperItems.COPPER_PICKAXE);
            content.addAfter(ModCopperItems.COPPER_PICKAXE, ModCopperItems.COPPER_AXE);
            content.addAfter(ModCopperItems.COPPER_AXE, ModCopperItems.COPPER_HOE);
    }

    private static void addToIngredients(TabEntries content) {
            content.addAfter(Items.IRON_NUGGET, ModCopperItems.COPPER_NUGGET);
            /*? if <1.21 {*/
            content.addAfter(Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE, ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE);
            /*?}*/
    }

    private static void addToBuildingBlocks(TabEntries content) {
            // Each oxidation stage: bars after the cut copper slab, the chain just before the next stage.
            // Before 1.21 this mod also adds that stage's chiseled copper, grate, door, trapdoor and bulb,
            // which vanilla has in the same places from 1.21 on.

            content.addAfter(Blocks.CUT_COPPER_SLAB, ModCopperBlocks.COPPER_BARS);
            content.addBefore(Blocks.EXPOSED_COPPER, ModCopperBlocks.COPPER_CHAIN);
            /*? if <1.21 {*/
            content.addAfter(Blocks.COPPER_BLOCK, ModCopperBlocks.CHISELED_COPPER);
            content.addBefore(Blocks.CUT_COPPER, ModCopperBlocks.COPPER_GRATE);
            content.addAfter(ModCopperBlocks.COPPER_BARS, ModCopperBlocks.COPPER_DOOR);
            content.addAfter(ModCopperBlocks.COPPER_DOOR, ModCopperBlocks.COPPER_TRAPDOOR);
            content.addAfter(ModCopperBlocks.COPPER_TRAPDOOR, ModCopperBlocks.COPPER_BULB);
            /*?}*/

            content.addAfter(Blocks.EXPOSED_CUT_COPPER_SLAB, ModCopperBlocks.EXPOSED_COPPER_BARS);
            content.addBefore(Blocks.WEATHERED_COPPER, ModCopperBlocks.EXPOSED_COPPER_CHAIN);
            /*? if <1.21 {*/
            content.addAfter(Blocks.EXPOSED_COPPER, ModCopperBlocks.EXPOSED_CHISELED_COPPER);
            content.addBefore(Blocks.EXPOSED_CUT_COPPER, ModCopperBlocks.EXPOSED_COPPER_GRATE);
            content.addAfter(ModCopperBlocks.EXPOSED_COPPER_BARS, ModCopperBlocks.EXPOSED_COPPER_DOOR);
            content.addAfter(ModCopperBlocks.EXPOSED_COPPER_DOOR, ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR);
            content.addAfter(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR, ModCopperBlocks.EXPOSED_COPPER_BULB);
            /*?}*/

            content.addAfter(Blocks.WEATHERED_CUT_COPPER_SLAB, ModCopperBlocks.WEATHERED_COPPER_BARS);
            content.addBefore(Blocks.OXIDIZED_COPPER, ModCopperBlocks.WEATHERED_COPPER_CHAIN);
            /*? if <1.21 {*/
            content.addAfter(Blocks.WEATHERED_COPPER, ModCopperBlocks.WEATHERED_CHISELED_COPPER);
            content.addBefore(Blocks.WEATHERED_CUT_COPPER, ModCopperBlocks.WEATHERED_COPPER_GRATE);
            content.addAfter(ModCopperBlocks.WEATHERED_COPPER_BARS, ModCopperBlocks.WEATHERED_COPPER_DOOR);
            content.addAfter(ModCopperBlocks.WEATHERED_COPPER_DOOR, ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR);
            content.addAfter(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR, ModCopperBlocks.WEATHERED_COPPER_BULB);
            /*?}*/

            content.addAfter(Blocks.OXIDIZED_CUT_COPPER_SLAB, ModCopperBlocks.OXIDIZED_COPPER_BARS);
            content.addBefore(Blocks.WAXED_COPPER_BLOCK, ModCopperBlocks.OXIDIZED_COPPER_CHAIN);
            /*? if <1.21 {*/
            content.addAfter(Blocks.OXIDIZED_COPPER, ModCopperBlocks.OXIDIZED_CHISELED_COPPER);
            content.addBefore(Blocks.OXIDIZED_CUT_COPPER, ModCopperBlocks.OXIDIZED_COPPER_GRATE);
            content.addAfter(ModCopperBlocks.OXIDIZED_COPPER_BARS, ModCopperBlocks.OXIDIZED_COPPER_DOOR);
            content.addAfter(ModCopperBlocks.OXIDIZED_COPPER_DOOR, ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR);
            content.addAfter(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR, ModCopperBlocks.OXIDIZED_COPPER_BULB);
            /*?}*/

            content.addAfter(Blocks.WAXED_CUT_COPPER_SLAB, ModCopperBlocks.WAXED_COPPER_BARS);
            content.addBefore(Blocks.WAXED_EXPOSED_COPPER, ModCopperBlocks.WAXED_COPPER_CHAIN);
            /*? if <1.21 {*/
            content.addAfter(Blocks.WAXED_COPPER_BLOCK, ModCopperBlocks.WAXED_CHISELED_COPPER);
            content.addBefore(Blocks.WAXED_CUT_COPPER, ModCopperBlocks.WAXED_COPPER_GRATE);
            content.addAfter(ModCopperBlocks.WAXED_COPPER_BARS, ModCopperBlocks.WAXED_COPPER_DOOR);
            content.addAfter(ModCopperBlocks.WAXED_COPPER_DOOR, ModCopperBlocks.WAXED_COPPER_TRAPDOOR);
            content.addAfter(ModCopperBlocks.WAXED_COPPER_TRAPDOOR, ModCopperBlocks.WAXED_COPPER_BULB);
            /*?}*/

            content.addAfter(Blocks.WAXED_EXPOSED_CUT_COPPER_SLAB, ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS);
            content.addBefore(Blocks.WAXED_WEATHERED_COPPER, ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN);
            /*? if <1.21 {*/
            content.addAfter(Blocks.WAXED_EXPOSED_COPPER, ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER);
            content.addBefore(Blocks.WAXED_EXPOSED_CUT_COPPER, ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE);
            content.addAfter(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS, ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR);
            content.addAfter(ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR, ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR);
            content.addAfter(ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR, ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB);
            /*?}*/

            content.addAfter(Blocks.WAXED_WEATHERED_CUT_COPPER_SLAB, ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS);
            content.addBefore(Blocks.WAXED_OXIDIZED_COPPER, ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN);
            /*? if <1.21 {*/
            content.addAfter(Blocks.WAXED_WEATHERED_COPPER, ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER);
            content.addBefore(Blocks.WAXED_WEATHERED_CUT_COPPER, ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE);
            content.addAfter(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS, ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR);
            content.addAfter(ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR, ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR);
            content.addAfter(ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR, ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB);
            /*?}*/

            content.addAfter(Blocks.WAXED_OXIDIZED_CUT_COPPER_SLAB, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS);
            /*? if <1.21 {*/
            content.addAfter(Blocks.WAXED_OXIDIZED_COPPER, ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER);
            content.addBefore(Blocks.WAXED_OXIDIZED_CUT_COPPER, ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE);
            content.addAfter(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR);
            content.addAfter(ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR, ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR);
            content.addAfter(ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB, ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN);
            /*?} else {*/
            /*content.addAfter(Blocks.WAXED_OXIDIZED_COPPER_BULB, ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN);*/
            /*?}*/

            // Tuff variants are vanilla from 1.21 on.
            /*? if <1.21 {*/
            content.addAfter(Blocks.REINFORCED_DEEPSLATE, Blocks.TUFF);
            content.addAfter(Blocks.TUFF, ModTuffBlocks.TUFF_STAIRS);
            content.addAfter(ModTuffBlocks.TUFF_STAIRS, ModTuffBlocks.TUFF_SLAB);
            content.addAfter(ModTuffBlocks.TUFF_SLAB, ModTuffBlocks.TUFF_WALL);
            content.addAfter(ModTuffBlocks.TUFF_WALL, ModTuffBlocks.CHISELED_TUFF);
            content.addAfter(ModTuffBlocks.CHISELED_TUFF, ModTuffBlocks.POLISHED_TUFF);
            content.addAfter(ModTuffBlocks.POLISHED_TUFF, ModTuffBlocks.POLISHED_TUFF_STAIRS);
            content.addAfter(ModTuffBlocks.POLISHED_TUFF_STAIRS, ModTuffBlocks.POLISHED_TUFF_SLAB);
            content.addAfter(ModTuffBlocks.POLISHED_TUFF_SLAB, ModTuffBlocks.POLISHED_TUFF_WALL);
            content.addAfter(ModTuffBlocks.POLISHED_TUFF_WALL, ModTuffBlocks.TUFF_BRICKS);
            content.addAfter(ModTuffBlocks.TUFF_BRICKS, ModTuffBlocks.TUFF_BRICK_STAIRS);
            content.addAfter(ModTuffBlocks.TUFF_BRICK_STAIRS, ModTuffBlocks.TUFF_BRICK_SLAB);
            content.addAfter(ModTuffBlocks.TUFF_BRICK_SLAB, ModTuffBlocks.TUFF_BRICK_WALL);
            content.addAfter(ModTuffBlocks.TUFF_BRICK_WALL, ModTuffBlocks.CHISELED_TUFF_BRICKS);
            /*?}*/
    }

    private static void addToRedstoneBlocks(TabEntries content) {
            /*? if <1.21 {*/
            content.addAfter(Blocks.TARGET, ModCopperBlocks.WAXED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.WAXED_COPPER_BULB, ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB, ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB);
            /*?}*/
    }

    private static void addToFunctionalBlocks(TabEntries content) {
            content.addAfter(Blocks.SOUL_TORCH, ModCopperItems.COPPER_TORCH);

            content.addAfter(Blocks.SOUL_LANTERN, ModCopperBlocks.COPPER_LANTERN);
            content.addAfter(ModCopperBlocks.COPPER_LANTERN, ModCopperBlocks.EXPOSED_COPPER_LANTERN);
            content.addAfter(ModCopperBlocks.EXPOSED_COPPER_LANTERN, ModCopperBlocks.WEATHERED_COPPER_LANTERN);
            content.addAfter(ModCopperBlocks.WEATHERED_COPPER_LANTERN, ModCopperBlocks.OXIDIZED_COPPER_LANTERN);
            content.addAfter(ModCopperBlocks.OXIDIZED_COPPER_LANTERN, ModCopperBlocks.WAXED_COPPER_LANTERN);
            content.addAfter(ModCopperBlocks.WAXED_COPPER_LANTERN, ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN);
            content.addAfter(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN, ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN);
            content.addAfter(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN, ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN);

            content.addAfter(Blocks.CHAIN, ModCopperBlocks.COPPER_CHAIN);
            content.addAfter(ModCopperBlocks.COPPER_CHAIN, ModCopperBlocks.EXPOSED_COPPER_CHAIN);
            content.addAfter(ModCopperBlocks.EXPOSED_COPPER_CHAIN, ModCopperBlocks.WEATHERED_COPPER_CHAIN);
            content.addAfter(ModCopperBlocks.WEATHERED_COPPER_CHAIN, ModCopperBlocks.OXIDIZED_COPPER_CHAIN);
            content.addAfter(ModCopperBlocks.OXIDIZED_COPPER_CHAIN, ModCopperBlocks.WAXED_COPPER_CHAIN);
            content.addAfter(ModCopperBlocks.WAXED_COPPER_CHAIN, ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN);
            content.addAfter(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN, ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN);
            content.addAfter(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN, ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN);

            /*? if <1.21 {*/
            content.addAfter(Blocks.REDSTONE_LAMP, ModCopperBlocks.COPPER_BULB);
            content.addAfter(ModCopperBlocks.COPPER_BULB, ModCopperBlocks.EXPOSED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.EXPOSED_COPPER_BULB, ModCopperBlocks.WEATHERED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.WEATHERED_COPPER_BULB, ModCopperBlocks.OXIDIZED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.OXIDIZED_COPPER_BULB, ModCopperBlocks.WAXED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.WAXED_COPPER_BULB, ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB, ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB);
            content.addAfter(ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB);
            /*?}*/
    }
}
