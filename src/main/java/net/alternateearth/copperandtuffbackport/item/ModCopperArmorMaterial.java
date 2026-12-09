package net.alternateearth.copperandtuffbackport.item;

import net.alternateearth.copperandtuffbackport.registry.ModSounds;
import net.minecraft.item.ArmorItem.Type;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
/*? if <1.21 {*/
import net.minecraft.sound.SoundEvent;
/*?} else {*/
/*import net.alternateearth.copperandtuffbackport.registry.ModRegistrar;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

import java.util.EnumMap;
import java.util.List;
*/
/*?}*/

/*? if <1.21 {*/
public class ModCopperArmorMaterial implements ArmorMaterial {

    @Override
    public int getDurability(Type type) {
        int DURABILITY_MULTIPLIER = 11;
        return switch (type) {
            case BOOTS -> 13 * DURABILITY_MULTIPLIER;
            case LEGGINGS -> 15 * DURABILITY_MULTIPLIER;
            case CHESTPLATE -> 16 * DURABILITY_MULTIPLIER;
            case HELMET -> 11 * DURABILITY_MULTIPLIER;
            default -> 0;
        };
    }

    // Protection maps to Armor value in Minecraft
    @Override
    public int getProtection(Type type) {
        return switch (type) {
            case BOOTS -> 1;
            case HELMET -> 2;
            case LEGGINGS -> 3;
            case CHESTPLATE -> 4;
            default -> 0;
        };
    }

    @Override
    public int getEnchantability() {
        return 8; // Enchantability for Copper Armor
    }

    @Override
    public SoundEvent getEquipSound() {
        return ModSounds.BLOCK_COPPER_ARMOR_EQUIP;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(Items.COPPER_INGOT);
    }

    @Override
    public String getName() {
        return "copper";
    }

    @Override
    public float getToughness() {
        return 0.0F; // Copper Armor has no toughness
    }

    @Override
    public float getKnockbackResistance() {
        return 0.0F; // Copper Armor has no knockback resistance
    }
}
/*?} else {*/
/*public final class ModCopperArmorMaterial {

    // Base durability per piece (helmet 11, chestplate 16, leggings 15, boots 13) times this.
    public static final int DURABILITY_MULTIPLIER = 11;

    private ModCopperArmorMaterial() {
    }

    // From 1.21 armor materials are registry entries. The same values as the older class;
    // BODY is the copper horse armor's protection. The layer texture stays at the minecraft:copper
    // path this mod has always used.
    public static RegistryEntry<ArmorMaterial> register() {
        EnumMap<Type, Integer> defense = new EnumMap<>(Type.class);
        defense.put(Type.BOOTS, 1);
        defense.put(Type.LEGGINGS, 3);
        defense.put(Type.CHESTPLATE, 4);
        defense.put(Type.HELMET, 2);
        defense.put(Type.BODY, 4);
        return ModRegistrar.registerEntry(Registries.ARMOR_MATERIAL, "copper", new ArmorMaterial(
                defense,
                8,
                ModSounds.COPPER_ARMOR_EQUIP,
                () -> Ingredient.ofItems(Items.COPPER_INGOT),
                List.of(new ArmorMaterial.Layer(Identifier.ofVanilla("copper"))),
                0.0F,
                0.0F));
    }
}*/
/*?}*/
