package net.alternateearth.copperandtuffbackport.data;

// One full copy per Minecraft version range (the datagen API and output format change between them).
// From 1.21 on only the Copper Age content is generated; vanilla has the rest.
/*? if fabric && <1.21 {*/
import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.alternateearth.copperandtuffbackport.registry.ModTrimItems;
import net.alternateearth.copperandtuffbackport.registry.ModTuffBlocks;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

// Item tags: this mod's content added to vanilla/convention tags, plus its own.
public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        generateTrickyTrialsBackports();
        generateCopperAgeBackports();
    }

    private static TagKey<Item> tagItem(String namespace, String path) {
        return TagKey.of(RegistryKeys.ITEM, new Identifier(namespace, path));
    }

    // Content vanilla added in 1.21.
    private void generateTrickyTrialsBackports() {
        getOrCreateTagBuilder(tagItem("minecraft", "doors"))
                .add(ModCopperBlocks.COPPER_DOOR.asItem())
                .add(ModCopperBlocks.EXPOSED_COPPER_DOOR.asItem())
                .add(ModCopperBlocks.WEATHERED_COPPER_DOOR.asItem())
                .add(ModCopperBlocks.OXIDIZED_COPPER_DOOR.asItem())
                .add(ModCopperBlocks.WAXED_COPPER_DOOR.asItem())
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR.asItem())
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR.asItem())
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "slabs"))
                .add(ModTuffBlocks.TUFF_SLAB.asItem())
                .add(ModTuffBlocks.POLISHED_TUFF_SLAB.asItem())
                .add(ModTuffBlocks.TUFF_BRICK_SLAB.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "stairs"))
                .add(ModTuffBlocks.TUFF_STAIRS.asItem())
                .add(ModTuffBlocks.POLISHED_TUFF_STAIRS.asItem())
                .add(ModTuffBlocks.TUFF_BRICK_STAIRS.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "trapdoors"))
                .add(ModCopperBlocks.COPPER_TRAPDOOR.asItem())
                .add(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR.asItem())
                .add(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR.asItem())
                .add(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR.asItem())
                .add(ModCopperBlocks.WAXED_COPPER_TRAPDOOR.asItem())
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.asItem())
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.asItem())
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "trim_templates"))
                .add(ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE);
        getOrCreateTagBuilder(tagItem("minecraft", "walls"))
                .add(ModTuffBlocks.TUFF_WALL.asItem())
                .add(ModTuffBlocks.POLISHED_TUFF_WALL.asItem())
                .add(ModTuffBlocks.TUFF_BRICK_WALL.asItem());
    }

    // Content vanilla added in 1.21.9 (Copper Age), plus tags that apply on every version.
    private void generateCopperAgeBackports() {
        getOrCreateTagBuilder(tagItem("c", "copper_nuggets"))
                .add(ModCopperItems.COPPER_NUGGET);
        getOrCreateTagBuilder(tagItem("copperandtuffbackport", "armor"))
                .add(ModCopperItems.COPPER_CHESTPLATE)
                .add(ModCopperItems.COPPER_HELMET)
                .add(ModCopperItems.COPPER_LEGGINGS)
                .add(ModCopperItems.COPPER_BOOTS);
        getOrCreateTagBuilder(tagItem("minecraft", "axes"))
                .add(ModCopperItems.COPPER_AXE);
        getOrCreateTagBuilder(tagItem("minecraft", "bars"))
                .add(ModCopperBlocks.COPPER_BARS.asItem())
                .add(ModCopperBlocks.EXPOSED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WEATHERED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.OXIDIZED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WAXED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "beacon_payment_items"))
                .add(Items.COPPER_INGOT);
        getOrCreateTagBuilder(tagItem("minecraft", "chains"))
                .add(ModCopperBlocks.COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.EXPOSED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WEATHERED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.OXIDIZED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WAXED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "chest_armor"))
                .add(ModCopperItems.COPPER_CHESTPLATE);
        getOrCreateTagBuilder(tagItem("minecraft", "foot_armor"))
                .add(ModCopperItems.COPPER_BOOTS);
        getOrCreateTagBuilder(tagItem("minecraft", "head_armor"))
                .add(ModCopperItems.COPPER_HELMET);
        getOrCreateTagBuilder(tagItem("minecraft", "hoes"))
                .add(ModCopperItems.COPPER_HOE);
        getOrCreateTagBuilder(tagItem("minecraft", "lanterns"))
                .add(ModCopperBlocks.COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.EXPOSED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WEATHERED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.OXIDIZED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WAXED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "leg_armor"))
                .add(ModCopperItems.COPPER_LEGGINGS);
        getOrCreateTagBuilder(tagItem("minecraft", "pickaxes"))
                .add(ModCopperItems.COPPER_PICKAXE);
        getOrCreateTagBuilder(tagItem("minecraft", "repairs_copper_armor"))
                .add(Items.COPPER_INGOT);
        getOrCreateTagBuilder(tagItem("minecraft", "shovels"))
                .add(ModCopperItems.COPPER_SHOVEL);
        getOrCreateTagBuilder(tagItem("minecraft", "swords"))
                .add(ModCopperItems.COPPER_SWORD);
        getOrCreateTagBuilder(tagItem("minecraft", "trimmable_armor"))
                .addTag(tagItem("copperandtuffbackport", "armor"));
    }
}
/*?}*/
/*? if fabric && >=1.21 {*/
/*import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

// Item tags: this mod's content added to vanilla/convention tags, plus its own.
public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        generateCopperAgeBackports();
    }

    private static TagKey<Item> tagItem(String namespace, String path) {
        return TagKey.of(RegistryKeys.ITEM, Identifier.of(namespace, path));
    }

    // Content vanilla added in 1.21.9 (Copper Age), plus tags that apply on every version.
    private void generateCopperAgeBackports() {
        getOrCreateTagBuilder(tagItem("c", "nuggets/copper"))
                .add(ModCopperItems.COPPER_NUGGET);
        getOrCreateTagBuilder(tagItem("copperandtuffbackport", "armor"))
                .add(ModCopperItems.COPPER_CHESTPLATE)
                .add(ModCopperItems.COPPER_HELMET)
                .add(ModCopperItems.COPPER_LEGGINGS)
                .add(ModCopperItems.COPPER_BOOTS);
        getOrCreateTagBuilder(tagItem("minecraft", "axes"))
                .add(ModCopperItems.COPPER_AXE);
        getOrCreateTagBuilder(tagItem("minecraft", "bars"))
                .add(ModCopperBlocks.COPPER_BARS.asItem())
                .add(ModCopperBlocks.EXPOSED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WEATHERED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.OXIDIZED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WAXED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS.asItem())
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "beacon_payment_items"))
                .add(Items.COPPER_INGOT);
        getOrCreateTagBuilder(tagItem("minecraft", "chains"))
                .add(ModCopperBlocks.COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.EXPOSED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WEATHERED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.OXIDIZED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WAXED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN.asItem())
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "chest_armor"))
                .add(ModCopperItems.COPPER_CHESTPLATE);
        getOrCreateTagBuilder(tagItem("minecraft", "foot_armor"))
                .add(ModCopperItems.COPPER_BOOTS);
        getOrCreateTagBuilder(tagItem("minecraft", "head_armor"))
                .add(ModCopperItems.COPPER_HELMET);
        getOrCreateTagBuilder(tagItem("minecraft", "hoes"))
                .add(ModCopperItems.COPPER_HOE);
        getOrCreateTagBuilder(tagItem("minecraft", "lanterns"))
                .add(ModCopperBlocks.COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.EXPOSED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WEATHERED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.OXIDIZED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WAXED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN.asItem())
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN.asItem());
        getOrCreateTagBuilder(tagItem("minecraft", "leg_armor"))
                .add(ModCopperItems.COPPER_LEGGINGS);
        getOrCreateTagBuilder(tagItem("minecraft", "pickaxes"))
                .add(ModCopperItems.COPPER_PICKAXE);
        getOrCreateTagBuilder(tagItem("minecraft", "repairs_copper_armor"))
                .add(Items.COPPER_INGOT);
        getOrCreateTagBuilder(tagItem("minecraft", "shovels"))
                .add(ModCopperItems.COPPER_SHOVEL);
        getOrCreateTagBuilder(tagItem("minecraft", "swords"))
                .add(ModCopperItems.COPPER_SWORD);
        getOrCreateTagBuilder(tagItem("minecraft", "trimmable_armor"))
                .addTag(tagItem("copperandtuffbackport", "armor"));
    }
}*/
/*?}*/
