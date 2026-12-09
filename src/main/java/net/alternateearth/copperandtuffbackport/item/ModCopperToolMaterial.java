package net.alternateearth.copperandtuffbackport.item;

import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
/*? if >=1.21 {*/
/*import net.minecraft.block.Block;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
*/
/*?}*/

public class ModCopperToolMaterial implements ToolMaterial {

    @Override
    public int getDurability() {
        return 190;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return 5.0F;
    }

    @Override
    public float getAttackDamage() {
        return 1F;
    }

    // Copper tools mine what stone tools mine.
    /*? if <1.21 {*/
    @Override
    public int getMiningLevel() {
        return 1;
    }
    /*?} else {*/
    /*@Override
    public TagKey<Block> getInverseTag() {
        return BlockTags.INCORRECT_FOR_STONE_TOOL;
    }*/
    /*?}*/

    @Override
    public int getEnchantability() {
        return 13; // Copper has a moderate enchantability
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(Items.COPPER_INGOT);
    }
}
