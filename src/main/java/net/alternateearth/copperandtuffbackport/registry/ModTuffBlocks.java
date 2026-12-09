package net.alternateearth.copperandtuffbackport.registry;

// Vanilla has this content from 1.21 on, so this file only builds for older versions.
/*? if <1.21 {*/
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.WallBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;

import static net.minecraft.block.Blocks.TUFF;

public class ModTuffBlocks {

    public static final Block TUFF_SLAB = new SlabBlock(AbstractBlock.Settings.copy(TUFF));
    public static final Block TUFF_STAIRS = new StairsBlock(TUFF.getDefaultState(), AbstractBlock.Settings.copy(TUFF));
    public static final Block TUFF_WALL = new WallBlock(AbstractBlock.Settings.copy(TUFF).solid());
    public static final Block POLISHED_TUFF = new Block(AbstractBlock.Settings.copy(TUFF).sounds(ModSounds.POLISHED_TUFF));
    public static final Block POLISHED_TUFF_SLAB = new SlabBlock(AbstractBlock.Settings.copy(POLISHED_TUFF));
    public static final Block POLISHED_TUFF_STAIRS = new StairsBlock(POLISHED_TUFF.getDefaultState(), AbstractBlock.Settings.copy(POLISHED_TUFF));
    public static final Block POLISHED_TUFF_WALL = new WallBlock(AbstractBlock.Settings.copy(POLISHED_TUFF).solid());
    public static final Block CHISELED_TUFF = new Block(AbstractBlock.Settings.copy(TUFF));
    public static final Block TUFF_BRICKS = new Block(AbstractBlock.Settings.copy(TUFF).sounds(ModSounds.TUFF_BRICKS));
    public static final Block TUFF_BRICK_SLAB = new SlabBlock(AbstractBlock.Settings.copy(TUFF_BRICKS));
    public static final Block TUFF_BRICK_STAIRS = new StairsBlock(TUFF_BRICKS.getDefaultState(), AbstractBlock.Settings.copy(TUFF_BRICKS));
    public static final Block TUFF_BRICK_WALL = new WallBlock(AbstractBlock.Settings.copy(TUFF_BRICKS).solid());
    public static final Block CHISELED_TUFF_BRICKS = new Block(AbstractBlock.Settings.copy(TUFF_BRICKS));

    public static void registerBlocks() {
        register("tuff_slab", TUFF_SLAB);
        register("tuff_stairs", TUFF_STAIRS);
        register("tuff_wall", TUFF_WALL);
        register("polished_tuff", POLISHED_TUFF);
        register("polished_tuff_slab", POLISHED_TUFF_SLAB);
        register("polished_tuff_stairs", POLISHED_TUFF_STAIRS);
        register("polished_tuff_wall", POLISHED_TUFF_WALL);
        register("chiseled_tuff", CHISELED_TUFF);
        register("tuff_bricks", TUFF_BRICKS);
        register("tuff_brick_slab", TUFF_BRICK_SLAB);
        register("tuff_brick_stairs", TUFF_BRICK_STAIRS);
        register("tuff_brick_wall", TUFF_BRICK_WALL);
        register("chiseled_tuff_bricks", CHISELED_TUFF_BRICKS);
    }

    private static void register(String name, Block block) {
        ModRegistrar.register(Registries.BLOCK, name, block);
        ModRegistrar.register(Registries.ITEM, name, new BlockItem(block, new Item.Settings()));
    }
}
/*?}*/
