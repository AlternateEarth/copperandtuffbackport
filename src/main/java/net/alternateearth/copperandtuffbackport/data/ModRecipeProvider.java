package net.alternateearth.copperandtuffbackport.data;

// One full copy per Minecraft version range (the datagen API and output format change between them).
// From 1.21 on only the Copper Age content is generated; vanilla has the rest.
/*? if fabric && <1.21 {*/
import net.alternateearth.copperandtuffbackport.CopperAndTuffBackport;
import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.alternateearth.copperandtuffbackport.registry.ModTrimItems;
import net.alternateearth.copperandtuffbackport.registry.ModTuffBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
/*?}*/
/*? if fabric && <1.20.2 {*/
import net.minecraft.data.server.recipe.RecipeJsonProvider;
/*?}*/
/*? if fabric && >=1.20.2 && <1.21 {*/
/*import net.minecraft.data.server.recipe.RecipeExporter;*/
/*?}*/
/*? if fabric && <1.21 {*/
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.data.server.recipe.SingleItemRecipeJsonBuilder;
import net.minecraft.data.server.recipe.SmithingTrimRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;

/*?}*/
/*? if fabric && <1.20.2 {*/
import java.util.function.Consumer;
/*?}*/
/*? if fabric && <1.21 {*/

// Every recipe, plus the recipe-book unlock advancement datagen writes alongside each one.
// Output is checked in under versions/data/<minecraft version>/src/main/generated.
public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
/*?}*/
/*? if fabric && <1.20.2 {*/
    public void generate(Consumer<RecipeJsonProvider> exporter) {
/*?}*/
/*? if fabric && >=1.20.2 && <1.21 {*/
/*    public void generate(RecipeExporter exporter) {*/
/*?}*/
/*? if fabric && <1.21 {*/
        generateTrickyTrialsBackports(exporter);
        generateCopperAgeBackports(exporter);
    }

    private static Identifier id(String path) {
        return new Identifier(CopperAndTuffBackport.MOD_ID, path);
    }

    // Content vanilla added in 1.21: chiseled copper, grates, bulbs, doors, trapdoors, tuff, bolt trim.
/*?}*/
/*? if fabric && <1.20.2 {*/
    private static void generateTrickyTrialsBackports(Consumer<RecipeJsonProvider> exporter) {
/*?}*/
/*? if fabric && >=1.20.2 && <1.21 {*/
/*    private static void generateTrickyTrialsBackports(RecipeExporter exporter) {*/
/*?}*/
/*? if fabric && <1.21 {*/
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE, 2)
                .pattern("#S#")
                .pattern("#C#")
                .pattern("###")
                .input('#', Items.DIAMOND)
                .input('S', ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE)
                .input('C', Ingredient.ofItems(Items.COPPER_BLOCK, Items.WAXED_COPPER_BLOCK))
                .criterion("has_bolt_armor_trim_smithing_template", conditionsFromItem(ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE))
                .offerTo(exporter, id("bolt_armor_trim_smithing_template"));
        SmithingTrimRecipeJsonBuilder.create(Ingredient.ofItems(ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE), Ingredient.fromTag(ItemTags.TRIMMABLE_ARMOR), Ingredient.fromTag(ItemTags.TRIM_MATERIALS), RecipeCategory.MISC)
                .criterion("has_smithing_trim_template", conditionsFromItem(ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE))
                .offerTo(exporter, id("bolt_armor_trim_smithing_template_smithing_trim"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.CHISELED_COPPER, 1)
                .pattern("#")
                .pattern("#")
                .input('#', Items.CUT_COPPER_SLAB)
                .criterion("has_cut_copper_slab", conditionsFromItem(Items.CUT_COPPER_SLAB))
                .offerTo(exporter, id("chiseled_copper"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.CHISELED_COPPER, 4)
                .criterion("has_copper_block", conditionsFromItem(Items.COPPER_BLOCK))
                .offerTo(exporter, id("chiseled_copper_from_copper_block_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CUT_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.CHISELED_COPPER, 1)
                .criterion("has_cut_copper", conditionsFromItem(Items.CUT_COPPER))
                .offerTo(exporter, id("chiseled_copper_from_cut_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.CHISELED_TUFF, 1)
                .pattern("#")
                .pattern("#")
                .input('#', ModTuffBlocks.TUFF_SLAB)
                .criterion("has_tuff_slab", conditionsFromItem(ModTuffBlocks.TUFF_SLAB))
                .offerTo(exporter, id("chiseled_tuff"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.CHISELED_TUFF_BRICKS, 1)
                .pattern("#")
                .pattern("#")
                .input('#', ModTuffBlocks.TUFF_BRICK_SLAB)
                .criterion("has_tuff_brick_slab", conditionsFromItem(ModTuffBlocks.TUFF_BRICK_SLAB))
                .offerTo(exporter, id("chiseled_tuff_bricks"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.POLISHED_TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.CHISELED_TUFF_BRICKS, 1)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("chiseled_tuff_bricks_from_polished_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.TUFF_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.CHISELED_TUFF_BRICKS, 1)
                .criterion("has_tuff_bricks", conditionsFromItem(ModTuffBlocks.TUFF_BRICKS))
                .offerTo(exporter, id("chiseled_tuff_bricks_from_tuff_bricks_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.CHISELED_TUFF_BRICKS, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("chiseled_tuff_bricks_from_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.CHISELED_TUFF, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("chiseled_tuff_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.COPPER_BULB, 4)
                .pattern(" C ")
                .pattern("CBC")
                .pattern(" R ")
                .input('B', Items.BLAZE_ROD)
                .input('C', Items.COPPER_BLOCK)
                .input('R', Items.REDSTONE)
                .criterion("has_copper_block", conditionsFromItem(Items.COPPER_BLOCK))
                .offerTo(exporter, id("copper_bulb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.COPPER_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', Items.COPPER_BLOCK)
                .criterion("has_copper_block", conditionsFromItem(Items.COPPER_BLOCK))
                .offerTo(exporter, id("copper_door"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.COPPER_GRATE, 4)
                .pattern(" M ")
                .pattern("M M")
                .pattern(" M ")
                .input('M', Items.COPPER_BLOCK)
                .criterion("has_copper_block", conditionsFromItem(Items.COPPER_BLOCK))
                .offerTo(exporter, id("copper_grate"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.COPPER_GRATE, 4)
                .criterion("has_copper_block", conditionsFromItem(Items.COPPER_BLOCK))
                .offerTo(exporter, id("copper_grate_from_copper_block_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.COPPER_TRAPDOOR, 2)
                .pattern("##")
                .pattern("##")
                .input('#', Items.COPPER_INGOT)
                .criterion("has_copper_block", conditionsFromItem(Items.COPPER_BLOCK))
                .offerTo(exporter, id("copper_trapdoor"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.EXPOSED_CHISELED_COPPER, 1)
                .pattern("#")
                .pattern("#")
                .input('#', Items.EXPOSED_CUT_COPPER_SLAB)
                .criterion("has_exposed_cut_copper_slab", conditionsFromItem(Items.EXPOSED_CUT_COPPER_SLAB))
                .offerTo(exporter, id("exposed_chiseled_copper"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.EXPOSED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.EXPOSED_CHISELED_COPPER, 4)
                .criterion("has_exposed_copper", conditionsFromItem(Items.EXPOSED_COPPER))
                .offerTo(exporter, id("exposed_chiseled_copper_from_exposed_copper_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.EXPOSED_CUT_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.EXPOSED_CHISELED_COPPER, 1)
                .criterion("has_exposed_cut_copper", conditionsFromItem(Items.EXPOSED_CUT_COPPER))
                .offerTo(exporter, id("exposed_chiseled_copper_from_exposed_cut_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.EXPOSED_COPPER_BULB, 4)
                .pattern(" C ")
                .pattern("CBC")
                .pattern(" R ")
                .input('B', Items.BLAZE_ROD)
                .input('C', Items.EXPOSED_COPPER)
                .input('R', Items.REDSTONE)
                .criterion("has_exposed_copper", conditionsFromItem(Items.EXPOSED_COPPER))
                .offerTo(exporter, id("exposed_copper_bulb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.EXPOSED_COPPER_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', Items.EXPOSED_COPPER)
                .criterion("has_exposed_copper", conditionsFromItem(Items.EXPOSED_COPPER))
                .offerTo(exporter, id("exposed_copper_door"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.EXPOSED_COPPER_GRATE, 4)
                .pattern(" M ")
                .pattern("M M")
                .pattern(" M ")
                .input('M', Items.EXPOSED_COPPER)
                .criterion("has_exposed_copper", conditionsFromItem(Items.EXPOSED_COPPER))
                .offerTo(exporter, id("exposed_copper_grate"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.EXPOSED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.EXPOSED_COPPER_GRATE, 4)
                .criterion("has_exposed_copper", conditionsFromItem(Items.EXPOSED_COPPER))
                .offerTo(exporter, id("exposed_copper_grate_from_exposed_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR, 2)
                .pattern("###")
                .pattern("###")
                .input('#', Items.EXPOSED_COPPER)
                .criterion("has_exposed_copper", conditionsFromItem(Items.EXPOSED_COPPER))
                .offerTo(exporter, id("exposed_copper_trapdoor"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.OXIDIZED_CHISELED_COPPER, 1)
                .pattern("#")
                .pattern("#")
                .input('#', Items.OXIDIZED_CUT_COPPER_SLAB)
                .criterion("has_oxidized_cut_copper_slab", conditionsFromItem(Items.OXIDIZED_CUT_COPPER_SLAB))
                .offerTo(exporter, id("oxidized_chiseled_copper"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.OXIDIZED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.OXIDIZED_CHISELED_COPPER, 4)
                .criterion("has_oxidized_copper", conditionsFromItem(Items.OXIDIZED_COPPER))
                .offerTo(exporter, id("oxidized_chiseled_copper_from_oxidized_copper_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.OXIDIZED_CUT_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.OXIDIZED_CHISELED_COPPER, 1)
                .criterion("has_oxidized_cut_copper", conditionsFromItem(Items.OXIDIZED_CUT_COPPER))
                .offerTo(exporter, id("oxidized_chiseled_copper_from_oxidized_cut_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.OXIDIZED_COPPER_BULB, 4)
                .pattern(" C ")
                .pattern("CBC")
                .pattern(" R ")
                .input('B', Items.BLAZE_ROD)
                .input('C', Items.OXIDIZED_COPPER)
                .input('R', Items.REDSTONE)
                .criterion("has_oxidized_copper", conditionsFromItem(Items.OXIDIZED_COPPER))
                .offerTo(exporter, id("oxidized_copper_bulb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.OXIDIZED_COPPER_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', Items.OXIDIZED_COPPER)
                .criterion("has_oxidized_copper", conditionsFromItem(Items.OXIDIZED_COPPER))
                .offerTo(exporter, id("oxidized_copper_door"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.OXIDIZED_COPPER_GRATE, 4)
                .pattern(" M ")
                .pattern("M M")
                .pattern(" M ")
                .input('M', Items.OXIDIZED_COPPER)
                .criterion("has_oxidized_copper", conditionsFromItem(Items.OXIDIZED_COPPER))
                .offerTo(exporter, id("oxidized_copper_grate"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.OXIDIZED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.OXIDIZED_COPPER_GRATE, 4)
                .criterion("has_oxidized_copper", conditionsFromItem(Items.OXIDIZED_COPPER))
                .offerTo(exporter, id("oxidized_copper_grate_from_oxidized_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR, 2)
                .pattern("###")
                .pattern("###")
                .input('#', Items.OXIDIZED_COPPER)
                .criterion("has_oxidized_copper", conditionsFromItem(Items.OXIDIZED_COPPER))
                .offerTo(exporter, id("oxidized_copper_trapdoor"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.POLISHED_TUFF, 4)
                .pattern("SS")
                .pattern("SS")
                .input('S', Items.TUFF)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("polished_tuff"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.POLISHED_TUFF, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("polished_tuff_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.POLISHED_TUFF_SLAB, 6)
                .pattern("###")
                .input('#', ModTuffBlocks.POLISHED_TUFF)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("polished_tuff_slab"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.POLISHED_TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.POLISHED_TUFF_SLAB, 2)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("polished_tuff_slab_from_polished_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.POLISHED_TUFF_SLAB, 2)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("polished_tuff_slab_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.POLISHED_TUFF_STAIRS, 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .input('#', ModTuffBlocks.POLISHED_TUFF)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("polished_tuff_stairs"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.POLISHED_TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.POLISHED_TUFF_STAIRS, 1)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("polished_tuff_stairs_from_polished_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.POLISHED_TUFF_STAIRS, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("polished_tuff_stairs_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModTuffBlocks.POLISHED_TUFF_WALL, 6)
                .pattern("###")
                .pattern("###")
                .input('#', ModTuffBlocks.POLISHED_TUFF)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("polished_tuff_wall"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.POLISHED_TUFF), RecipeCategory.DECORATIONS, ModTuffBlocks.POLISHED_TUFF_WALL, 1)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("polished_tuff_wall_from_polished_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.DECORATIONS, ModTuffBlocks.POLISHED_TUFF_WALL, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("polished_tuff_wall_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICK_SLAB, 6)
                .pattern("###")
                .input('#', ModTuffBlocks.TUFF_BRICKS)
                .criterion("has_tuff_bricks", conditionsFromItem(ModTuffBlocks.TUFF_BRICKS))
                .offerTo(exporter, id("tuff_brick_slab"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.POLISHED_TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICK_SLAB, 2)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("tuff_brick_slab_from_polished_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.TUFF_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICK_SLAB, 2)
                .criterion("has_tuff_bricks", conditionsFromItem(ModTuffBlocks.TUFF_BRICKS))
                .offerTo(exporter, id("tuff_brick_slab_from_tuff_bricks_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICK_SLAB, 2)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_brick_slab_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICK_STAIRS, 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .input('#', ModTuffBlocks.TUFF_BRICKS)
                .criterion("has_tuff_bricks", conditionsFromItem(ModTuffBlocks.TUFF_BRICKS))
                .offerTo(exporter, id("tuff_brick_stairs"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.POLISHED_TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICK_STAIRS, 1)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("tuff_brick_stairs_from_polished_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.TUFF_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICK_STAIRS, 1)
                .criterion("has_tuff_bricks", conditionsFromItem(ModTuffBlocks.TUFF_BRICKS))
                .offerTo(exporter, id("tuff_brick_stairs_from_tuff_bricks_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICK_STAIRS, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_brick_stairs_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModTuffBlocks.TUFF_BRICK_WALL, 6)
                .pattern("###")
                .pattern("###")
                .input('#', ModTuffBlocks.TUFF_BRICKS)
                .criterion("has_tuff_bricks", conditionsFromItem(ModTuffBlocks.TUFF_BRICKS))
                .offerTo(exporter, id("tuff_brick_wall"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.POLISHED_TUFF), RecipeCategory.DECORATIONS, ModTuffBlocks.TUFF_BRICK_WALL, 1)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("tuff_brick_wall_from_polished_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.TUFF_BRICKS), RecipeCategory.DECORATIONS, ModTuffBlocks.TUFF_BRICK_WALL, 1)
                .criterion("has_tuff_bricks", conditionsFromItem(ModTuffBlocks.TUFF_BRICKS))
                .offerTo(exporter, id("tuff_brick_wall_from_tuff_bricks_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.DECORATIONS, ModTuffBlocks.TUFF_BRICK_WALL, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_brick_wall_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICKS, 4)
                .pattern("SS")
                .pattern("SS")
                .input('S', ModTuffBlocks.POLISHED_TUFF)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("tuff_bricks"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModTuffBlocks.POLISHED_TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICKS, 1)
                .criterion("has_polished_tuff", conditionsFromItem(ModTuffBlocks.POLISHED_TUFF))
                .offerTo(exporter, id("tuff_bricks_from_polished_tuff_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_BRICKS, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_bricks_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_SLAB, 6)
                .pattern("###")
                .input('#', Items.TUFF)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_slab"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_SLAB, 2)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_slab_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_STAIRS, 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .input('#', Items.TUFF)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_stairs"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.BUILDING_BLOCKS, ModTuffBlocks.TUFF_STAIRS, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_stairs_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModTuffBlocks.TUFF_WALL, 6)
                .pattern("###")
                .pattern("###")
                .input('#', Items.TUFF)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_wall"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUFF), RecipeCategory.DECORATIONS, ModTuffBlocks.TUFF_WALL, 1)
                .criterion("has_tuff", conditionsFromItem(Items.TUFF))
                .offerTo(exporter, id("tuff_wall_from_tuff_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_CHISELED_COPPER, 1)
                .pattern("#")
                .pattern("#")
                .input('#', Items.WAXED_CUT_COPPER_SLAB)
                .group("waxed_cut_copper_chiseled")
                .criterion("has_waxed_cut_copper_slab", conditionsFromItem(Items.WAXED_CUT_COPPER_SLAB))
                .offerTo(exporter, id("waxed_chiseled_copper"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_CHISELED_COPPER, 1)
                .input(ModCopperBlocks.CHISELED_COPPER)
                .input(Items.HONEYCOMB)
                .group("waxed_chiseled_copper")
                .criterion("has_chiseled_copper", conditionsFromItem(ModCopperBlocks.CHISELED_COPPER))
                .offerTo(exporter, id("waxed_chiseled_copper_from_honeycomb"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_COPPER_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_CHISELED_COPPER, 4)
                .criterion("has_waxed_copper_block", conditionsFromItem(Items.WAXED_COPPER_BLOCK))
                .offerTo(exporter, id("waxed_chiseled_copper_from_waxed_copper_block_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_CUT_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_CHISELED_COPPER, 1)
                .criterion("has_waxed_cut_copper", conditionsFromItem(Items.WAXED_CUT_COPPER))
                .offerTo(exporter, id("waxed_chiseled_copper_from_waxed_cut_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_COPPER_BULB, 4)
                .pattern(" C ")
                .pattern("CBC")
                .pattern(" R ")
                .input('B', Items.BLAZE_ROD)
                .input('C', Items.WAXED_COPPER_BLOCK)
                .input('R', Items.REDSTONE)
                .criterion("has_waxed_copper_block", conditionsFromItem(Items.WAXED_COPPER_BLOCK))
                .offerTo(exporter, id("waxed_copper_bulb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_BULB, 1)
                .input(ModCopperBlocks.COPPER_BULB)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bulb")
                .criterion("has_copper_bulb", conditionsFromItem(ModCopperBlocks.COPPER_BULB))
                .offerTo(exporter, id("waxed_copper_bulb_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_COPPER_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', Items.WAXED_COPPER_BLOCK)
                .group("waxed_cut_copper_door")
                .criterion("has_waxed_copper_block", conditionsFromItem(Items.WAXED_COPPER_BLOCK))
                .offerTo(exporter, id("waxed_copper_door"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_DOOR, 1)
                .input(ModCopperBlocks.COPPER_DOOR)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_door")
                .criterion("has_copper_door", conditionsFromItem(ModCopperBlocks.COPPER_DOOR))
                .offerTo(exporter, id("waxed_copper_door_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_GRATE, 4)
                .pattern(" M ")
                .pattern("M M")
                .pattern(" M ")
                .input('M', Items.WAXED_COPPER_BLOCK)
                .criterion("has_waxed_copper_block", conditionsFromItem(Items.WAXED_COPPER_BLOCK))
                .offerTo(exporter, id("waxed_copper_grate"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_GRATE, 1)
                .input(ModCopperBlocks.COPPER_GRATE)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_grate")
                .criterion("has_copper_grate", conditionsFromItem(ModCopperBlocks.COPPER_GRATE))
                .offerTo(exporter, id("waxed_copper_grate_from_honeycomb"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_COPPER_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_GRATE, 4)
                .criterion("has_waxed_copper_block", conditionsFromItem(Items.WAXED_COPPER_BLOCK))
                .offerTo(exporter, id("waxed_copper_grate_from_waxed_copper_block_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_COPPER_TRAPDOOR, 2)
                .pattern("###")
                .pattern("###")
                .input('#', Items.WAXED_COPPER_BLOCK)
                .group("waxed_cut_copper_trapdoor")
                .criterion("has_waxed_copper_block", conditionsFromItem(Items.WAXED_COPPER_BLOCK))
                .offerTo(exporter, id("waxed_copper_trapdoor"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_TRAPDOOR, 1)
                .input(ModCopperBlocks.COPPER_TRAPDOOR)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_trapdoor")
                .criterion("has_copper_trapdoor", conditionsFromItem(ModCopperBlocks.COPPER_TRAPDOOR))
                .offerTo(exporter, id("waxed_copper_trapdoor_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER, 1)
                .pattern("#")
                .pattern("#")
                .input('#', Items.WAXED_EXPOSED_CUT_COPPER_SLAB)
                .group("waxed_exposed_cut_copper_chiseled")
                .criterion("has_waxed_exposed_cut_copper_slab", conditionsFromItem(Items.WAXED_EXPOSED_CUT_COPPER_SLAB))
                .offerTo(exporter, id("waxed_exposed_chiseled_copper"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER, 1)
                .input(ModCopperBlocks.EXPOSED_CHISELED_COPPER)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_chiseled_copper")
                .criterion("has_exposed_chiseled_copper", conditionsFromItem(ModCopperBlocks.EXPOSED_CHISELED_COPPER))
                .offerTo(exporter, id("waxed_exposed_chiseled_copper_from_honeycomb"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_EXPOSED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER, 4)
                .criterion("has_waxed_exposed_copper", conditionsFromItem(Items.WAXED_EXPOSED_COPPER))
                .offerTo(exporter, id("waxed_exposed_chiseled_copper_from_waxed_exposed_copper_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_EXPOSED_CUT_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER, 1)
                .criterion("has_waxed_exposed_cut_copper", conditionsFromItem(Items.WAXED_EXPOSED_CUT_COPPER))
                .offerTo(exporter, id("waxed_exposed_chiseled_copper_from_waxed_exposed_cut_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB, 4)
                .pattern(" C ")
                .pattern("CBC")
                .pattern(" R ")
                .input('B', Items.BLAZE_ROD)
                .input('C', Items.WAXED_EXPOSED_COPPER)
                .input('R', Items.REDSTONE)
                .criterion("has_waxed_exposed_copper", conditionsFromItem(Items.WAXED_EXPOSED_COPPER))
                .offerTo(exporter, id("waxed_exposed_copper_bulb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_BULB)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_copper_bulb")
                .criterion("has_exposed_copper_bulb", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_BULB))
                .offerTo(exporter, id("waxed_exposed_copper_bulb_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', Items.WAXED_EXPOSED_COPPER)
                .group("waxed_exposed_cut_copper_door")
                .criterion("has_waxed_exposed_copper", conditionsFromItem(Items.WAXED_EXPOSED_COPPER))
                .offerTo(exporter, id("waxed_exposed_copper_door"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_DOOR)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_copper_door")
                .criterion("has_exposed_copper_door", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_DOOR))
                .offerTo(exporter, id("waxed_exposed_copper_door_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE, 4)
                .pattern(" M ")
                .pattern("M M")
                .pattern(" M ")
                .input('M', Items.WAXED_EXPOSED_COPPER)
                .criterion("has_waxed_exposed_copper", conditionsFromItem(Items.WAXED_EXPOSED_COPPER))
                .offerTo(exporter, id("waxed_exposed_copper_grate"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_GRATE)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_copper_grate")
                .criterion("has_exposed_copper_grate", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_GRATE))
                .offerTo(exporter, id("waxed_exposed_copper_grate_from_honeycomb"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_EXPOSED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE, 4)
                .criterion("has_waxed_exposed_copper", conditionsFromItem(Items.WAXED_EXPOSED_COPPER))
                .offerTo(exporter, id("waxed_exposed_copper_grate_from_waxed_exposed_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR, 2)
                .pattern("###")
                .pattern("###")
                .input('#', Items.WAXED_EXPOSED_COPPER)
                .group("waxed_exposed_cut_copper_trapdoor")
                .criterion("has_waxed_exposed_copper", conditionsFromItem(Items.WAXED_EXPOSED_COPPER))
                .offerTo(exporter, id("waxed_exposed_copper_trapdoor"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_copper_trapdoor")
                .criterion("has_exposed_copper_trapdoor", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR))
                .offerTo(exporter, id("waxed_exposed_copper_trapdoor_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER, 1)
                .pattern("#")
                .pattern("#")
                .input('#', Items.WAXED_OXIDIZED_CUT_COPPER_SLAB)
                .group("waxed_oxidized_cut_copper_chiseled")
                .criterion("has_waxed_oxidized_cut_copper_slab", conditionsFromItem(Items.WAXED_OXIDIZED_CUT_COPPER_SLAB))
                .offerTo(exporter, id("waxed_oxidized_chiseled_copper"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER, 1)
                .input(ModCopperBlocks.OXIDIZED_CHISELED_COPPER)
                .input(Items.HONEYCOMB)
                .group("waxed_oxidized_chiseled_copper")
                .criterion("has_oxidized_chiseled_copper", conditionsFromItem(ModCopperBlocks.OXIDIZED_CHISELED_COPPER))
                .offerTo(exporter, id("waxed_oxidized_chiseled_copper_from_honeycomb"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_OXIDIZED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER, 4)
                .criterion("has_waxed_oxidized_copper", conditionsFromItem(Items.WAXED_OXIDIZED_COPPER))
                .offerTo(exporter, id("waxed_oxidized_chiseled_copper_from_waxed_oxidized_copper_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_OXIDIZED_CUT_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER, 1)
                .criterion("has_waxed_oxidized_cut_copper", conditionsFromItem(Items.WAXED_OXIDIZED_CUT_COPPER))
                .offerTo(exporter, id("waxed_oxidized_chiseled_copper_from_waxed_oxidized_cut_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB, 4)
                .pattern(" C ")
                .pattern("CBC")
                .pattern(" R ")
                .input('B', Items.BLAZE_ROD)
                .input('C', Items.WAXED_OXIDIZED_COPPER)
                .input('R', Items.REDSTONE)
                .criterion("has_waxed_oxidized_copper", conditionsFromItem(Items.WAXED_OXIDIZED_COPPER))
                .offerTo(exporter, id("waxed_oxidized_copper_bulb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_BULB)
                .input(Items.HONEYCOMB)
                .group("waxed_oxidized_copper_bulb")
                .criterion("has_oxidized_copper_bulb", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_BULB))
                .offerTo(exporter, id("waxed_oxidized_copper_bulb_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', Items.WAXED_OXIDIZED_COPPER)
                .group("waxed_oxidized_cut_copper_door")
                .criterion("has_waxed_oxidized_copper", conditionsFromItem(Items.WAXED_OXIDIZED_COPPER))
                .offerTo(exporter, id("waxed_oxidized_copper_door"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_DOOR)
                .input(Items.HONEYCOMB)
                .group("waxed_oxidized_copper_door")
                .criterion("has_oxidized_copper_door", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_DOOR))
                .offerTo(exporter, id("waxed_oxidized_copper_door_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE, 4)
                .pattern(" M ")
                .pattern("M M")
                .pattern(" M ")
                .input('M', Items.WAXED_OXIDIZED_COPPER)
                .criterion("has_waxed_oxidized_copper", conditionsFromItem(Items.WAXED_OXIDIZED_COPPER))
                .offerTo(exporter, id("waxed_oxidized_copper_grate"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_GRATE)
                .input(Items.HONEYCOMB)
                .group("waxed_oxidized_copper_grate")
                .criterion("has_oxidized_copper_grate", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_GRATE))
                .offerTo(exporter, id("waxed_oxidized_copper_grate_from_honeycomb"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_OXIDIZED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE, 4)
                .criterion("has_waxed_oxidized_copper", conditionsFromItem(Items.WAXED_OXIDIZED_COPPER))
                .offerTo(exporter, id("waxed_oxidized_copper_grate_from_waxed_oxidized_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR, 2)
                .pattern("###")
                .pattern("###")
                .input('#', Items.WAXED_OXIDIZED_COPPER)
                .group("waxed_oxidized_cut_copper_trapdoor")
                .criterion("has_waxed_oxidized_copper", conditionsFromItem(Items.WAXED_OXIDIZED_COPPER))
                .offerTo(exporter, id("waxed_oxidized_copper_trapdoor"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR)
                .input(Items.HONEYCOMB)
                .group("waxed_oxidized_copper_trapdoor")
                .criterion("has_oxidized_copper_trapdoor", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR))
                .offerTo(exporter, id("waxed_oxidized_copper_trapdoor_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER, 1)
                .pattern("#")
                .pattern("#")
                .input('#', Items.WAXED_WEATHERED_CUT_COPPER_SLAB)
                .group("waxed_weathered_cut_copper_chiseled")
                .criterion("has_waxed_weathered_cut_copper_slab", conditionsFromItem(Items.WAXED_WEATHERED_CUT_COPPER_SLAB))
                .offerTo(exporter, id("waxed_weathered_chiseled_copper"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER, 1)
                .input(ModCopperBlocks.WEATHERED_CHISELED_COPPER)
                .input(Items.HONEYCOMB)
                .group("waxed_weathered_chiseled_copper")
                .criterion("has_weathered_chiseled_copper", conditionsFromItem(ModCopperBlocks.WEATHERED_CHISELED_COPPER))
                .offerTo(exporter, id("waxed_weathered_chiseled_copper_from_honeycomb"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_WEATHERED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER, 4)
                .criterion("has_waxed_weathered_copper", conditionsFromItem(Items.WAXED_WEATHERED_COPPER))
                .offerTo(exporter, id("waxed_weathered_chiseled_copper_from_waxed_weathered_copper_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_WEATHERED_CUT_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER, 1)
                .criterion("has_waxed_weathered_cut_copper", conditionsFromItem(Items.WAXED_WEATHERED_CUT_COPPER))
                .offerTo(exporter, id("waxed_weathered_chiseled_copper_from_waxed_weathered_cut_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB, 4)
                .pattern(" C ")
                .pattern("CBC")
                .pattern(" R ")
                .input('B', Items.BLAZE_ROD)
                .input('C', Items.WAXED_WEATHERED_COPPER)
                .input('R', Items.REDSTONE)
                .criterion("has_waxed_weathered_copper", conditionsFromItem(Items.WAXED_WEATHERED_COPPER))
                .offerTo(exporter, id("waxed_weathered_copper_bulb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_BULB)
                .input(Items.HONEYCOMB)
                .group("waxed_weathered_copper_bulb")
                .criterion("has_weathered_copper_bulb", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_BULB))
                .offerTo(exporter, id("waxed_weathered_copper_bulb_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', Items.WAXED_WEATHERED_COPPER)
                .group("waxed_weathered_cut_copper_door")
                .criterion("has_waxed_weathered_copper", conditionsFromItem(Items.WAXED_WEATHERED_COPPER))
                .offerTo(exporter, id("waxed_weathered_copper_door"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_DOOR)
                .input(Items.HONEYCOMB)
                .group("waxed_weathered_copper_door")
                .criterion("has_weathered_copper_door", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_DOOR))
                .offerTo(exporter, id("waxed_weathered_copper_door_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE, 4)
                .pattern(" M ")
                .pattern("M M")
                .pattern(" M ")
                .input('M', Items.WAXED_WEATHERED_COPPER)
                .criterion("has_waxed_weathered_copper", conditionsFromItem(Items.WAXED_WEATHERED_COPPER))
                .offerTo(exporter, id("waxed_weathered_copper_grate"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_GRATE)
                .input(Items.HONEYCOMB)
                .group("waxed_weathered_copper_grate")
                .criterion("has_weathered_copper_grate", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_GRATE))
                .offerTo(exporter, id("waxed_weathered_copper_grate_from_honeycomb"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WAXED_WEATHERED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE, 4)
                .criterion("has_waxed_weathered_copper", conditionsFromItem(Items.WAXED_WEATHERED_COPPER))
                .offerTo(exporter, id("waxed_weathered_copper_grate_from_waxed_weathered_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR, 2)
                .pattern("###")
                .pattern("###")
                .input('#', Items.WAXED_WEATHERED_COPPER)
                .group("waxed_weathered_cut_copper_trapdoor")
                .criterion("has_waxed_weathered_copper", conditionsFromItem(Items.WAXED_WEATHERED_COPPER))
                .offerTo(exporter, id("waxed_weathered_copper_trapdoor"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR)
                .input(Items.HONEYCOMB)
                .group("waxed_weathered_copper_trapdoor")
                .criterion("has_weathered_copper_trapdoor", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR))
                .offerTo(exporter, id("waxed_weathered_copper_trapdoor_from_honeycomb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WEATHERED_CHISELED_COPPER, 1)
                .pattern("#")
                .pattern("#")
                .input('#', Items.WEATHERED_CUT_COPPER_SLAB)
                .criterion("has_weathered_cut_copper_slab", conditionsFromItem(Items.WEATHERED_CUT_COPPER_SLAB))
                .offerTo(exporter, id("weathered_chiseled_copper"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WEATHERED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WEATHERED_CHISELED_COPPER, 4)
                .criterion("has_weathered_copper", conditionsFromItem(Items.WEATHERED_COPPER))
                .offerTo(exporter, id("weathered_chiseled_copper_from_weathered_copper_stonecutting"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WEATHERED_CUT_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WEATHERED_CHISELED_COPPER, 1)
                .criterion("has_weathered_cut_copper", conditionsFromItem(Items.WEATHERED_CUT_COPPER))
                .offerTo(exporter, id("weathered_chiseled_copper_from_weathered_cut_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WEATHERED_COPPER_BULB, 4)
                .pattern(" C ")
                .pattern("CBC")
                .pattern(" R ")
                .input('B', Items.BLAZE_ROD)
                .input('C', Items.WEATHERED_COPPER)
                .input('R', Items.REDSTONE)
                .criterion("has_weathered_copper", conditionsFromItem(Items.WEATHERED_COPPER))
                .offerTo(exporter, id("weathered_copper_bulb"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WEATHERED_COPPER_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', Items.WEATHERED_COPPER)
                .criterion("has_weathered_copper", conditionsFromItem(Items.WEATHERED_COPPER))
                .offerTo(exporter, id("weathered_copper_door"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WEATHERED_COPPER_GRATE, 4)
                .pattern(" M ")
                .pattern("M M")
                .pattern(" M ")
                .input('M', Items.WEATHERED_COPPER)
                .criterion("has_weathered_copper", conditionsFromItem(Items.WEATHERED_COPPER))
                .offerTo(exporter, id("weathered_copper_grate"));
        SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.WEATHERED_COPPER), RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WEATHERED_COPPER_GRATE, 4)
                .criterion("has_weathered_copper", conditionsFromItem(Items.WEATHERED_COPPER))
                .offerTo(exporter, id("weathered_copper_grate_from_weathered_copper_stonecutting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR, 2)
                .pattern("###")
                .pattern("###")
                .input('#', Items.WEATHERED_COPPER)
                .criterion("has_weathered_copper", conditionsFromItem(Items.WEATHERED_COPPER))
                .offerTo(exporter, id("weathered_copper_trapdoor"));
    }

    // Content vanilla added in 1.21.9 (Copper Age): lanterns, chains, bars, tools, armor, nuggets, torch.
/*?}*/
/*? if fabric && <1.20.2 {*/
    private static void generateCopperAgeBackports(Consumer<RecipeJsonProvider> exporter) {
/*?}*/
/*? if fabric && >=1.20.2 && <1.21 {*/
/*    private static void generateCopperAgeBackports(RecipeExporter exporter) {*/
/*?}*/
/*? if fabric && <1.21 {*/
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModCopperItems.COPPER_AXE, 1)
                .pattern("XX")
                .pattern("X#")
                .pattern(" #")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_axe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModCopperBlocks.COPPER_BARS, 16)
                .pattern("###")
                .pattern("###")
                .input('#', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_bars"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_BOOTS, 1)
                .pattern("X X")
                .pattern("X X")
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_boots"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModCopperBlocks.COPPER_CHAIN, 1)
                .pattern("N")
                .pattern("I")
                .pattern("N")
                .input('N', ModTags.Items.COPPER_NUGGETS)
                .input('I', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .criterion("has_copper_nugget", conditionsFromTag(ModTags.Items.COPPER_NUGGETS))
                .offerTo(exporter, id("copper_chain"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_CHESTPLATE, 1)
                .pattern("X X")
                .pattern("XXX")
                .pattern("XXX")
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_chestplate"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_HELMET, 1)
                .pattern("XXX")
                .pattern("X X")
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_helmet"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModCopperItems.COPPER_HOE, 1)
                .pattern("XX")
                .pattern(" #")
                .pattern(" #")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_hoe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_HORSE_ARMOR, 1)
                .pattern("  #")
                .pattern("XWX")
                .pattern("H H")
                .input('#', ModCopperItems.COPPER_HELMET)
                .input('X', Items.COPPER_INGOT)
                .input('W', Items.WHITE_WOOL)
                .input('H', ModCopperItems.COPPER_LEGGINGS)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_horse_armor"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, Items.COPPER_INGOT, 1)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .input('#', ModTags.Items.COPPER_NUGGETS)
                .group("copper_ingot")
                .criterion("has_copper_nugget", conditionsFromItem(ModCopperItems.COPPER_NUGGET))
                .offerTo(exporter, id("copper_ingot_from_nugget"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModCopperBlocks.COPPER_LANTERN, 1)
                .pattern("XXX")
                .pattern("X#X")
                .pattern("XXX")
                .input('#', ModCopperItems.COPPER_TORCH)
                .input('X', ModCopperItems.COPPER_NUGGET)
                .criterion("has_copper_torch", conditionsFromItem(ModCopperItems.COPPER_TORCH))
                .offerTo(exporter, id("copper_lantern"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_LEGGINGS, 1)
                .pattern("XXX")
                .pattern("X X")
                .pattern("X X")
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_leggings"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModCopperItems.COPPER_NUGGET, 9)
                .input(Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_nugget"));
        CookingRecipeJsonBuilder.createBlasting(Ingredient.ofItems(ModCopperItems.COPPER_PICKAXE, ModCopperItems.COPPER_SHOVEL, ModCopperItems.COPPER_AXE, ModCopperItems.COPPER_HOE, ModCopperItems.COPPER_SWORD, ModCopperItems.COPPER_HELMET, ModCopperItems.COPPER_CHESTPLATE, ModCopperItems.COPPER_LEGGINGS, ModCopperItems.COPPER_BOOTS, ModCopperItems.COPPER_HORSE_ARMOR), RecipeCategory.MISC, ModCopperItems.COPPER_NUGGET, 0.1F, 100)
                .criterion("has_copper_pickaxe", conditionsFromItem(ModCopperItems.COPPER_PICKAXE))
                .criterion("has_copper_shovel", conditionsFromItem(ModCopperItems.COPPER_SHOVEL))
                .criterion("has_copper_axe", conditionsFromItem(ModCopperItems.COPPER_AXE))
                .criterion("has_copper_hoe", conditionsFromItem(ModCopperItems.COPPER_HOE))
                .criterion("has_copper_sword", conditionsFromItem(ModCopperItems.COPPER_SWORD))
                .criterion("has_copper_helmet", conditionsFromItem(ModCopperItems.COPPER_HELMET))
                .criterion("has_copper_chestplate", conditionsFromItem(ModCopperItems.COPPER_CHESTPLATE))
                .criterion("has_copper_leggings", conditionsFromItem(ModCopperItems.COPPER_LEGGINGS))
                .criterion("has_copper_boots", conditionsFromItem(ModCopperItems.COPPER_BOOTS))
                .criterion("has_copper_horse_armor", conditionsFromItem(ModCopperItems.COPPER_HORSE_ARMOR))
                .offerTo(exporter, id("copper_nugget_from_blasting"));
        CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(ModCopperItems.COPPER_PICKAXE, ModCopperItems.COPPER_SHOVEL, ModCopperItems.COPPER_AXE, ModCopperItems.COPPER_HOE, ModCopperItems.COPPER_SWORD, ModCopperItems.COPPER_HELMET, ModCopperItems.COPPER_CHESTPLATE, ModCopperItems.COPPER_LEGGINGS, ModCopperItems.COPPER_BOOTS, ModCopperItems.COPPER_HORSE_ARMOR), RecipeCategory.MISC, ModCopperItems.COPPER_NUGGET, 0.1F, 200)
                .criterion("has_copper_pickaxe", conditionsFromItem(ModCopperItems.COPPER_PICKAXE))
                .criterion("has_copper_shovel", conditionsFromItem(ModCopperItems.COPPER_SHOVEL))
                .criterion("has_copper_axe", conditionsFromItem(ModCopperItems.COPPER_AXE))
                .criterion("has_copper_hoe", conditionsFromItem(ModCopperItems.COPPER_HOE))
                .criterion("has_copper_sword", conditionsFromItem(ModCopperItems.COPPER_SWORD))
                .criterion("has_copper_helmet", conditionsFromItem(ModCopperItems.COPPER_HELMET))
                .criterion("has_copper_chestplate", conditionsFromItem(ModCopperItems.COPPER_CHESTPLATE))
                .criterion("has_copper_leggings", conditionsFromItem(ModCopperItems.COPPER_LEGGINGS))
                .criterion("has_copper_boots", conditionsFromItem(ModCopperItems.COPPER_BOOTS))
                .criterion("has_copper_horse_armor", conditionsFromItem(ModCopperItems.COPPER_HORSE_ARMOR))
                .offerTo(exporter, id("copper_nugget_from_smelting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModCopperItems.COPPER_PICKAXE, 1)
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_pickaxe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModCopperItems.COPPER_SHOVEL, 1)
                .pattern("X")
                .pattern("#")
                .pattern("#")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_shovel"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_SWORD, 1)
                .pattern("X")
                .pattern("X")
                .pattern("#")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_sword"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModCopperItems.COPPER_TORCH, 4)
                .pattern("C")
                .pattern("X")
                .pattern("#")
                .input('#', Items.STICK)
                .input('C', ModTags.Items.COPPER_NUGGETS)
                .input('X', Ingredient.ofItems(Items.COAL, Items.CHARCOAL))
                .criterion("has_copper_nugget", conditionsFromTag(ModTags.Items.COPPER_NUGGETS))
                .offerTo(exporter, id("copper_torch"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_BARS, 1)
                .input(ModCopperBlocks.COPPER_BARS)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bar")
                .criterion("has_copper_bars", conditionsFromItem(ModCopperBlocks.COPPER_BARS))
                .offerTo(exporter, id("waxed_copper_bars_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_CHAIN, 1)
                .input(ModCopperBlocks.COPPER_CHAIN)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_chain")
                .criterion("has_copper_chain", conditionsFromItem(ModCopperBlocks.COPPER_CHAIN))
                .offerTo(exporter, id("waxed_copper_chain_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_LANTERN, 1)
                .input(ModCopperBlocks.COPPER_LANTERN)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_copwaxed_copper_lanternper_lantern")
                .criterion("has_copper_lantern", conditionsFromItem(ModCopperBlocks.COPPER_LANTERN))
                .offerTo(exporter, id("waxed_copper_lantern_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_BARS)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bar")
                .criterion("has_exposed_copper_bars", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_BARS))
                .offerTo(exporter, id("waxed_exposed_copper_bars_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_CHAIN)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_chain")
                .criterion("has_exposed_copper_chain", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_CHAIN))
                .offerTo(exporter, id("waxed_exposed_copper_chain_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_LANTERN)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_copper_lantern")
                .criterion("has_exposed_copper_lantern", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_LANTERN))
                .offerTo(exporter, id("waxed_exposed_copper_lantern_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_BARS)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bar")
                .criterion("has_oxidized_copper_bars", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_BARS))
                .offerTo(exporter, id("waxed_oxidized_copper_bars_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_CHAIN)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_chain")
                .criterion("has_oxidized_copper_chain", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_CHAIN))
                .offerTo(exporter, id("waxed_oxidized_copper_chain_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_LANTERN)
                .input(Items.HONEYCOMB)
                .group("waxed_oxidized_copper_lantern")
                .criterion("has_oxidized_copper_lantern", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_LANTERN))
                .offerTo(exporter, id("waxed_oxidized_copper_lantern_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_BARS)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bar")
                .criterion("has_weathered_copper_bars", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_BARS))
                .offerTo(exporter, id("waxed_weathered_copper_bars_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_CHAIN)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_chain")
                .criterion("has_weathered_copper_chain", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_CHAIN))
                .offerTo(exporter, id("waxed_weathered_copper_chain_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_LANTERN)
                .input(Items.HONEYCOMB)
                .group("waxed_weathered_copper_lantern")
                .criterion("has_weathered_copper_lantern", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_LANTERN))
                .offerTo(exporter, id("waxed_weathered_copper_lantern_from_honeycomb"));
    }
}
/*?}*/
/*? if fabric && >=1.21 {*/
/*import net.alternateearth.copperandtuffbackport.CopperAndTuffBackport;
import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

// Every recipe, plus the recipe-book unlock advancement datagen writes alongside each one.
// Output is checked in under versions/data/<minecraft version>/src/main/generated.
public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        generateCopperAgeBackports(exporter);
    }

    private static Identifier id(String path) {
        return Identifier.of(CopperAndTuffBackport.MOD_ID, path);
    }

    // Content vanilla added in 1.21.9 (Copper Age): lanterns, chains, bars, tools, armor, nuggets, torch.
    private static void generateCopperAgeBackports(RecipeExporter exporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModCopperItems.COPPER_AXE, 1)
                .pattern("XX")
                .pattern("X#")
                .pattern(" #")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_axe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModCopperBlocks.COPPER_BARS, 16)
                .pattern("###")
                .pattern("###")
                .input('#', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_bars"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_BOOTS, 1)
                .pattern("X X")
                .pattern("X X")
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_boots"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModCopperBlocks.COPPER_CHAIN, 1)
                .pattern("N")
                .pattern("I")
                .pattern("N")
                .input('N', ModTags.Items.COPPER_NUGGETS)
                .input('I', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .criterion("has_copper_nugget", conditionsFromTag(ModTags.Items.COPPER_NUGGETS))
                .offerTo(exporter, id("copper_chain"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_CHESTPLATE, 1)
                .pattern("X X")
                .pattern("XXX")
                .pattern("XXX")
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_chestplate"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_HELMET, 1)
                .pattern("XXX")
                .pattern("X X")
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_helmet"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModCopperItems.COPPER_HOE, 1)
                .pattern("XX")
                .pattern(" #")
                .pattern(" #")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_hoe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_HORSE_ARMOR, 1)
                .pattern("  #")
                .pattern("XWX")
                .pattern("H H")
                .input('#', ModCopperItems.COPPER_HELMET)
                .input('X', Items.COPPER_INGOT)
                .input('W', Items.WHITE_WOOL)
                .input('H', ModCopperItems.COPPER_LEGGINGS)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_horse_armor"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, Items.COPPER_INGOT, 1)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .input('#', ModTags.Items.COPPER_NUGGETS)
                .group("copper_ingot")
                .criterion("has_copper_nugget", conditionsFromItem(ModCopperItems.COPPER_NUGGET))
                .offerTo(exporter, id("copper_ingot_from_nugget"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModCopperBlocks.COPPER_LANTERN, 1)
                .pattern("XXX")
                .pattern("X#X")
                .pattern("XXX")
                .input('#', ModCopperItems.COPPER_TORCH)
                .input('X', ModCopperItems.COPPER_NUGGET)
                .criterion("has_copper_torch", conditionsFromItem(ModCopperItems.COPPER_TORCH))
                .offerTo(exporter, id("copper_lantern"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_LEGGINGS, 1)
                .pattern("XXX")
                .pattern("X X")
                .pattern("X X")
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_leggings"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModCopperItems.COPPER_NUGGET, 9)
                .input(Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_nugget"));
        CookingRecipeJsonBuilder.createBlasting(Ingredient.ofItems(ModCopperItems.COPPER_PICKAXE, ModCopperItems.COPPER_SHOVEL, ModCopperItems.COPPER_AXE, ModCopperItems.COPPER_HOE, ModCopperItems.COPPER_SWORD, ModCopperItems.COPPER_HELMET, ModCopperItems.COPPER_CHESTPLATE, ModCopperItems.COPPER_LEGGINGS, ModCopperItems.COPPER_BOOTS, ModCopperItems.COPPER_HORSE_ARMOR), RecipeCategory.MISC, ModCopperItems.COPPER_NUGGET, 0.1F, 100)
                .criterion("has_copper_pickaxe", conditionsFromItem(ModCopperItems.COPPER_PICKAXE))
                .criterion("has_copper_shovel", conditionsFromItem(ModCopperItems.COPPER_SHOVEL))
                .criterion("has_copper_axe", conditionsFromItem(ModCopperItems.COPPER_AXE))
                .criterion("has_copper_hoe", conditionsFromItem(ModCopperItems.COPPER_HOE))
                .criterion("has_copper_sword", conditionsFromItem(ModCopperItems.COPPER_SWORD))
                .criterion("has_copper_helmet", conditionsFromItem(ModCopperItems.COPPER_HELMET))
                .criterion("has_copper_chestplate", conditionsFromItem(ModCopperItems.COPPER_CHESTPLATE))
                .criterion("has_copper_leggings", conditionsFromItem(ModCopperItems.COPPER_LEGGINGS))
                .criterion("has_copper_boots", conditionsFromItem(ModCopperItems.COPPER_BOOTS))
                .criterion("has_copper_horse_armor", conditionsFromItem(ModCopperItems.COPPER_HORSE_ARMOR))
                .offerTo(exporter, id("copper_nugget_from_blasting"));
        CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(ModCopperItems.COPPER_PICKAXE, ModCopperItems.COPPER_SHOVEL, ModCopperItems.COPPER_AXE, ModCopperItems.COPPER_HOE, ModCopperItems.COPPER_SWORD, ModCopperItems.COPPER_HELMET, ModCopperItems.COPPER_CHESTPLATE, ModCopperItems.COPPER_LEGGINGS, ModCopperItems.COPPER_BOOTS, ModCopperItems.COPPER_HORSE_ARMOR), RecipeCategory.MISC, ModCopperItems.COPPER_NUGGET, 0.1F, 200)
                .criterion("has_copper_pickaxe", conditionsFromItem(ModCopperItems.COPPER_PICKAXE))
                .criterion("has_copper_shovel", conditionsFromItem(ModCopperItems.COPPER_SHOVEL))
                .criterion("has_copper_axe", conditionsFromItem(ModCopperItems.COPPER_AXE))
                .criterion("has_copper_hoe", conditionsFromItem(ModCopperItems.COPPER_HOE))
                .criterion("has_copper_sword", conditionsFromItem(ModCopperItems.COPPER_SWORD))
                .criterion("has_copper_helmet", conditionsFromItem(ModCopperItems.COPPER_HELMET))
                .criterion("has_copper_chestplate", conditionsFromItem(ModCopperItems.COPPER_CHESTPLATE))
                .criterion("has_copper_leggings", conditionsFromItem(ModCopperItems.COPPER_LEGGINGS))
                .criterion("has_copper_boots", conditionsFromItem(ModCopperItems.COPPER_BOOTS))
                .criterion("has_copper_horse_armor", conditionsFromItem(ModCopperItems.COPPER_HORSE_ARMOR))
                .offerTo(exporter, id("copper_nugget_from_smelting"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModCopperItems.COPPER_PICKAXE, 1)
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_pickaxe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModCopperItems.COPPER_SHOVEL, 1)
                .pattern("X")
                .pattern("#")
                .pattern("#")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_shovel"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModCopperItems.COPPER_SWORD, 1)
                .pattern("X")
                .pattern("X")
                .pattern("#")
                .input('#', Items.STICK)
                .input('X', Items.COPPER_INGOT)
                .criterion("has_copper_ingot", conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(exporter, id("copper_sword"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ModCopperItems.COPPER_TORCH, 4)
                .pattern("C")
                .pattern("X")
                .pattern("#")
                .input('#', Items.STICK)
                .input('C', ModTags.Items.COPPER_NUGGETS)
                .input('X', Ingredient.ofItems(Items.COAL, Items.CHARCOAL))
                .criterion("has_copper_nugget", conditionsFromTag(ModTags.Items.COPPER_NUGGETS))
                .offerTo(exporter, id("copper_torch"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_BARS, 1)
                .input(ModCopperBlocks.COPPER_BARS)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bar")
                .criterion("has_copper_bars", conditionsFromItem(ModCopperBlocks.COPPER_BARS))
                .offerTo(exporter, id("waxed_copper_bars_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_CHAIN, 1)
                .input(ModCopperBlocks.COPPER_CHAIN)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_chain")
                .criterion("has_copper_chain", conditionsFromItem(ModCopperBlocks.COPPER_CHAIN))
                .offerTo(exporter, id("waxed_copper_chain_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_COPPER_LANTERN, 1)
                .input(ModCopperBlocks.COPPER_LANTERN)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_copwaxed_copper_lanternper_lantern")
                .criterion("has_copper_lantern", conditionsFromItem(ModCopperBlocks.COPPER_LANTERN))
                .offerTo(exporter, id("waxed_copper_lantern_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_BARS)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bar")
                .criterion("has_exposed_copper_bars", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_BARS))
                .offerTo(exporter, id("waxed_exposed_copper_bars_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_CHAIN)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_chain")
                .criterion("has_exposed_copper_chain", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_CHAIN))
                .offerTo(exporter, id("waxed_exposed_copper_chain_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN, 1)
                .input(ModCopperBlocks.EXPOSED_COPPER_LANTERN)
                .input(Items.HONEYCOMB)
                .group("waxed_exposed_copper_lantern")
                .criterion("has_exposed_copper_lantern", conditionsFromItem(ModCopperBlocks.EXPOSED_COPPER_LANTERN))
                .offerTo(exporter, id("waxed_exposed_copper_lantern_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_BARS)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bar")
                .criterion("has_oxidized_copper_bars", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_BARS))
                .offerTo(exporter, id("waxed_oxidized_copper_bars_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_CHAIN)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_chain")
                .criterion("has_oxidized_copper_chain", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_CHAIN))
                .offerTo(exporter, id("waxed_oxidized_copper_chain_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN, 1)
                .input(ModCopperBlocks.OXIDIZED_COPPER_LANTERN)
                .input(Items.HONEYCOMB)
                .group("waxed_oxidized_copper_lantern")
                .criterion("has_oxidized_copper_lantern", conditionsFromItem(ModCopperBlocks.OXIDIZED_COPPER_LANTERN))
                .offerTo(exporter, id("waxed_oxidized_copper_lantern_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_BARS)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_bar")
                .criterion("has_weathered_copper_bars", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_BARS))
                .offerTo(exporter, id("waxed_weathered_copper_bars_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_CHAIN)
                .input(Items.HONEYCOMB)
                .group("waxed_copper_chain")
                .criterion("has_weathered_copper_chain", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_CHAIN))
                .offerTo(exporter, id("waxed_weathered_copper_chain_from_honeycomb"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN, 1)
                .input(ModCopperBlocks.WEATHERED_COPPER_LANTERN)
                .input(Items.HONEYCOMB)
                .group("waxed_weathered_copper_lantern")
                .criterion("has_weathered_copper_lantern", conditionsFromItem(ModCopperBlocks.WEATHERED_COPPER_LANTERN))
                .offerTo(exporter, id("waxed_weathered_copper_lantern_from_honeycomb"));
    }
}*/
/*?}*/
