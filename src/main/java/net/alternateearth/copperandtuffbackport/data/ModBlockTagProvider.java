package net.alternateearth.copperandtuffbackport.data;

// One full copy per Minecraft version range (the datagen API and output format change between them).
// From 1.21 on only the Copper Age content is generated; vanilla has the rest.
/*? if fabric && <1.21 {*/
import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModTuffBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

// Block tags: this mod's content added to vanilla/convention tags, plus its own.
public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        generateTrickyTrialsBackports();
        generateCopperAgeBackports();
    }

    private static TagKey<Block> tagBlock(String namespace, String path) {
        return TagKey.of(RegistryKeys.BLOCK, new Identifier(namespace, path));
    }

    // Content vanilla added in 1.21.
    private void generateTrickyTrialsBackports() {
        getOrCreateTagBuilder(tagBlock("minecraft", "doors"))
                .add(ModCopperBlocks.COPPER_DOOR)
                .add(ModCopperBlocks.EXPOSED_COPPER_DOOR)
                .add(ModCopperBlocks.WEATHERED_COPPER_DOOR)
                .add(ModCopperBlocks.OXIDIZED_COPPER_DOOR)
                .add(ModCopperBlocks.WAXED_COPPER_DOOR)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR);
        getOrCreateTagBuilder(tagBlock("minecraft", "mineable/pickaxe"))
                .add(ModTuffBlocks.TUFF_SLAB)
                .add(ModTuffBlocks.TUFF_STAIRS)
                .add(ModTuffBlocks.TUFF_WALL)
                .add(ModTuffBlocks.CHISELED_TUFF)
                .add(ModTuffBlocks.POLISHED_TUFF)
                .add(ModTuffBlocks.POLISHED_TUFF_SLAB)
                .add(ModTuffBlocks.POLISHED_TUFF_STAIRS)
                .add(ModTuffBlocks.POLISHED_TUFF_WALL)
                .add(ModTuffBlocks.TUFF_BRICKS)
                .add(ModTuffBlocks.TUFF_BRICK_SLAB)
                .add(ModTuffBlocks.TUFF_BRICK_STAIRS)
                .add(ModTuffBlocks.TUFF_BRICK_WALL)
                .add(ModTuffBlocks.CHISELED_TUFF_BRICKS)
                .add(ModCopperBlocks.CHISELED_COPPER)
                .add(ModCopperBlocks.EXPOSED_CHISELED_COPPER)
                .add(ModCopperBlocks.WEATHERED_CHISELED_COPPER)
                .add(ModCopperBlocks.OXIDIZED_CHISELED_COPPER)
                .add(ModCopperBlocks.WAXED_CHISELED_COPPER)
                .add(ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER)
                .add(ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER)
                .add(ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER)
                .add(ModCopperBlocks.COPPER_GRATE)
                .add(ModCopperBlocks.EXPOSED_COPPER_GRATE)
                .add(ModCopperBlocks.WEATHERED_COPPER_GRATE)
                .add(ModCopperBlocks.OXIDIZED_COPPER_GRATE)
                .add(ModCopperBlocks.WAXED_COPPER_GRATE)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE)
                .add(ModCopperBlocks.COPPER_BULB)
                .add(ModCopperBlocks.EXPOSED_COPPER_BULB)
                .add(ModCopperBlocks.WEATHERED_COPPER_BULB)
                .add(ModCopperBlocks.OXIDIZED_COPPER_BULB)
                .add(ModCopperBlocks.WAXED_COPPER_BULB)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB)
                .add(ModCopperBlocks.COPPER_DOOR)
                .add(ModCopperBlocks.EXPOSED_COPPER_DOOR)
                .add(ModCopperBlocks.WEATHERED_COPPER_DOOR)
                .add(ModCopperBlocks.OXIDIZED_COPPER_DOOR)
                .add(ModCopperBlocks.WAXED_COPPER_DOOR)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR)
                .add(ModCopperBlocks.COPPER_TRAPDOOR)
                .add(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR);
        getOrCreateTagBuilder(tagBlock("minecraft", "needs_stone_tool"))
                .add(ModCopperBlocks.CHISELED_COPPER)
                .add(ModCopperBlocks.EXPOSED_CHISELED_COPPER)
                .add(ModCopperBlocks.WEATHERED_CHISELED_COPPER)
                .add(ModCopperBlocks.OXIDIZED_CHISELED_COPPER)
                .add(ModCopperBlocks.WAXED_CHISELED_COPPER)
                .add(ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER)
                .add(ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER)
                .add(ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER)
                .add(ModCopperBlocks.COPPER_GRATE)
                .add(ModCopperBlocks.EXPOSED_COPPER_GRATE)
                .add(ModCopperBlocks.WEATHERED_COPPER_GRATE)
                .add(ModCopperBlocks.OXIDIZED_COPPER_GRATE)
                .add(ModCopperBlocks.WAXED_COPPER_GRATE)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE)
                .add(ModCopperBlocks.COPPER_BULB)
                .add(ModCopperBlocks.EXPOSED_COPPER_BULB)
                .add(ModCopperBlocks.WEATHERED_COPPER_BULB)
                .add(ModCopperBlocks.OXIDIZED_COPPER_BULB)
                .add(ModCopperBlocks.WAXED_COPPER_BULB)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB)
                .add(ModCopperBlocks.COPPER_TRAPDOOR)
                .add(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR);
        getOrCreateTagBuilder(tagBlock("minecraft", "slabs"))
                .add(ModTuffBlocks.TUFF_SLAB)
                .add(ModTuffBlocks.POLISHED_TUFF_SLAB)
                .add(ModTuffBlocks.TUFF_BRICK_SLAB);
        getOrCreateTagBuilder(tagBlock("minecraft", "stairs"))
                .add(ModTuffBlocks.TUFF_STAIRS)
                .add(ModTuffBlocks.POLISHED_TUFF_STAIRS)
                .add(ModTuffBlocks.TUFF_BRICK_STAIRS);
        getOrCreateTagBuilder(tagBlock("minecraft", "trapdoors"))
                .add(ModCopperBlocks.COPPER_TRAPDOOR)
                .add(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR);
        getOrCreateTagBuilder(tagBlock("minecraft", "walls"))
                .add(ModTuffBlocks.TUFF_WALL)
                .add(ModTuffBlocks.POLISHED_TUFF_WALL)
                .add(ModTuffBlocks.TUFF_BRICK_WALL);
    }

    // Content vanilla added in 1.21.9 (Copper Age), plus tags that apply on every version.
    private void generateCopperAgeBackports() {
        getOrCreateTagBuilder(tagBlock("minecraft", "bars"))
                .add(ModCopperBlocks.COPPER_BARS)
                .add(ModCopperBlocks.EXPOSED_COPPER_BARS)
                .add(ModCopperBlocks.WEATHERED_COPPER_BARS)
                .add(ModCopperBlocks.OXIDIZED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS);
        getOrCreateTagBuilder(tagBlock("minecraft", "beacon_base_blocks"))
                .add(Blocks.COPPER_BLOCK)
                .add(Blocks.EXPOSED_COPPER)
                .add(Blocks.WEATHERED_COPPER)
                .add(Blocks.OXIDIZED_COPPER)
                .add(Blocks.WAXED_COPPER_BLOCK)
                .add(Blocks.WAXED_EXPOSED_COPPER)
                .add(Blocks.WAXED_WEATHERED_COPPER)
                .add(Blocks.WAXED_OXIDIZED_COPPER);
        getOrCreateTagBuilder(tagBlock("minecraft", "chains"))
                .add(ModCopperBlocks.COPPER_CHAIN)
                .add(ModCopperBlocks.EXPOSED_COPPER_CHAIN)
                .add(ModCopperBlocks.WEATHERED_COPPER_CHAIN)
                .add(ModCopperBlocks.OXIDIZED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN);
        getOrCreateTagBuilder(tagBlock("minecraft", "lanterns"))
                .add(ModCopperBlocks.COPPER_LANTERN)
                .add(ModCopperBlocks.EXPOSED_COPPER_LANTERN)
                .add(ModCopperBlocks.WEATHERED_COPPER_LANTERN)
                .add(ModCopperBlocks.OXIDIZED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN);
        getOrCreateTagBuilder(tagBlock("minecraft", "mineable/pickaxe"))
                .add(ModCopperBlocks.COPPER_LANTERN)
                .add(ModCopperBlocks.EXPOSED_COPPER_LANTERN)
                .add(ModCopperBlocks.WEATHERED_COPPER_LANTERN)
                .add(ModCopperBlocks.OXIDIZED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN)
                .add(ModCopperBlocks.COPPER_CHAIN)
                .add(ModCopperBlocks.EXPOSED_COPPER_CHAIN)
                .add(ModCopperBlocks.WEATHERED_COPPER_CHAIN)
                .add(ModCopperBlocks.OXIDIZED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN)
                .add(ModCopperBlocks.COPPER_BARS)
                .add(ModCopperBlocks.EXPOSED_COPPER_BARS)
                .add(ModCopperBlocks.WEATHERED_COPPER_BARS)
                .add(ModCopperBlocks.OXIDIZED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS);
        getOrCreateTagBuilder(tagBlock("minecraft", "wall_post_override"))
                .add(ModCopperBlocks.COPPER_TORCH);
    }
}
/*?}*/
/*? if fabric && >=1.21 {*/
/*import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

// Block tags: this mod's content added to vanilla/convention tags, plus its own.
public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        generateCopperAgeBackports();
    }

    private static TagKey<Block> tagBlock(String namespace, String path) {
        return TagKey.of(RegistryKeys.BLOCK, Identifier.of(namespace, path));
    }

    // Content vanilla added in 1.21.9 (Copper Age), plus tags that apply on every version.
    private void generateCopperAgeBackports() {
        getOrCreateTagBuilder(tagBlock("minecraft", "bars"))
                .add(ModCopperBlocks.COPPER_BARS)
                .add(ModCopperBlocks.EXPOSED_COPPER_BARS)
                .add(ModCopperBlocks.WEATHERED_COPPER_BARS)
                .add(ModCopperBlocks.OXIDIZED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS);
        getOrCreateTagBuilder(tagBlock("minecraft", "beacon_base_blocks"))
                .add(Blocks.COPPER_BLOCK)
                .add(Blocks.EXPOSED_COPPER)
                .add(Blocks.WEATHERED_COPPER)
                .add(Blocks.OXIDIZED_COPPER)
                .add(Blocks.WAXED_COPPER_BLOCK)
                .add(Blocks.WAXED_EXPOSED_COPPER)
                .add(Blocks.WAXED_WEATHERED_COPPER)
                .add(Blocks.WAXED_OXIDIZED_COPPER);
        getOrCreateTagBuilder(tagBlock("minecraft", "chains"))
                .add(ModCopperBlocks.COPPER_CHAIN)
                .add(ModCopperBlocks.EXPOSED_COPPER_CHAIN)
                .add(ModCopperBlocks.WEATHERED_COPPER_CHAIN)
                .add(ModCopperBlocks.OXIDIZED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN);
        getOrCreateTagBuilder(tagBlock("minecraft", "lanterns"))
                .add(ModCopperBlocks.COPPER_LANTERN)
                .add(ModCopperBlocks.EXPOSED_COPPER_LANTERN)
                .add(ModCopperBlocks.WEATHERED_COPPER_LANTERN)
                .add(ModCopperBlocks.OXIDIZED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN);
        getOrCreateTagBuilder(tagBlock("minecraft", "mineable/pickaxe"))
                .add(ModCopperBlocks.COPPER_LANTERN)
                .add(ModCopperBlocks.EXPOSED_COPPER_LANTERN)
                .add(ModCopperBlocks.WEATHERED_COPPER_LANTERN)
                .add(ModCopperBlocks.OXIDIZED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN)
                .add(ModCopperBlocks.COPPER_CHAIN)
                .add(ModCopperBlocks.EXPOSED_COPPER_CHAIN)
                .add(ModCopperBlocks.WEATHERED_COPPER_CHAIN)
                .add(ModCopperBlocks.OXIDIZED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN)
                .add(ModCopperBlocks.COPPER_BARS)
                .add(ModCopperBlocks.EXPOSED_COPPER_BARS)
                .add(ModCopperBlocks.WEATHERED_COPPER_BARS)
                .add(ModCopperBlocks.OXIDIZED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS)
                .add(ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS);
        getOrCreateTagBuilder(tagBlock("minecraft", "wall_post_override"))
                .add(ModCopperBlocks.COPPER_TORCH);
    }
}*/
/*?}*/
