package net.alternateearth.copperandtuffbackport.registry;

import net.alternateearth.copperandtuffbackport.item.ModCopperArmorMaterial;
import net.alternateearth.copperandtuffbackport.item.ModCopperToolMaterial;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
/*? if >=1.21 {*/
/*import net.minecraft.registry.entry.RegistryEntry;
*/
/*?}*/
import net.minecraft.util.math.Direction;

public class ModCopperItems {
        private static final float PLAYER_DEFAULT_ATTACK_SPEED_INVERSE = -4F;

        /*? if <1.21 {*/
        public static final ModCopperArmorMaterial COPPER_ARMOR_MATERIAL = new ModCopperArmorMaterial();
        public static final ModCopperToolMaterial COPPER_TOOL_MATERIAL = new ModCopperToolMaterial();

        public static final Item COPPER_HELMET = new ArmorItem(COPPER_ARMOR_MATERIAL, ArmorItem.Type.HELMET, new Item.Settings());
        public static final Item COPPER_BOOTS = new ArmorItem(COPPER_ARMOR_MATERIAL, ArmorItem.Type.BOOTS, new Item.Settings());
        public static final Item COPPER_LEGGINGS = new ArmorItem(COPPER_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS, new Item.Settings());
        public static final Item COPPER_CHESTPLATE = new ArmorItem(COPPER_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE, new Item.Settings());

        public static final Item COPPER_HORSE_ARMOR = new HorseArmorItem(4, "copper", new Item.Settings().maxCount(1));

        // The type-specific attack damage bonus. 3 for swords, 1.5 for shovels, 1 for pickaxes, varying for axes and hoes.
        // This attack damage is combined with the base attack damage of the tool material.
        // Calculated Values:
        // - Sword: 5
        // - Pickaxe: 3
        // - Axe: 9
        // - Shovel: 3.5F
        // - Hoe: 1
        public static final Item COPPER_SWORD = new SwordItem(COPPER_TOOL_MATERIAL, 3, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 1.6F, new Item.Settings());
        public static final Item COPPER_PICKAXE = new PickaxeItem(COPPER_TOOL_MATERIAL, 1, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 1.2F, new Item.Settings());
        public static final Item COPPER_AXE = new AxeItem(COPPER_TOOL_MATERIAL, 7, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 0.8F, new Item.Settings());
        public static final Item COPPER_SHOVEL = new ShovelItem(COPPER_TOOL_MATERIAL, 1.5F, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 1F, new Item.Settings());
        public static final Item COPPER_HOE = new HoeItem(COPPER_TOOL_MATERIAL, -1, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 2F, new Item.Settings());
        /*?} else {*/
        /*public static final RegistryEntry<ArmorMaterial> COPPER_ARMOR_MATERIAL = ModCopperArmorMaterial.register();
        public static final ModCopperToolMaterial COPPER_TOOL_MATERIAL = new ModCopperToolMaterial();

        public static final Item COPPER_HELMET = armor(ArmorItem.Type.HELMET);
        public static final Item COPPER_BOOTS = armor(ArmorItem.Type.BOOTS);
        public static final Item COPPER_LEGGINGS = armor(ArmorItem.Type.LEGGINGS);
        public static final Item COPPER_CHESTPLATE = armor(ArmorItem.Type.CHESTPLATE);

        public static final Item COPPER_HORSE_ARMOR = new AnimalArmorItem(COPPER_ARMOR_MATERIAL, AnimalArmorItem.Type.EQUESTRIAN, false, new Item.Settings().maxCount(1));

        // Same damage bonuses and attack speeds as the older version above.
        public static final Item COPPER_SWORD = new SwordItem(COPPER_TOOL_MATERIAL, new Item.Settings()
                        .attributeModifiers(SwordItem.createAttributeModifiers(COPPER_TOOL_MATERIAL, 3, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 1.6F)));
        public static final Item COPPER_PICKAXE = new PickaxeItem(COPPER_TOOL_MATERIAL, new Item.Settings()
                        .attributeModifiers(MiningToolItem.createAttributeModifiers(COPPER_TOOL_MATERIAL, 1, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 1.2F)));
        public static final Item COPPER_AXE = new AxeItem(COPPER_TOOL_MATERIAL, new Item.Settings()
                        .attributeModifiers(MiningToolItem.createAttributeModifiers(COPPER_TOOL_MATERIAL, 7, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 0.8F)));
        public static final Item COPPER_SHOVEL = new ShovelItem(COPPER_TOOL_MATERIAL, new Item.Settings()
                        .attributeModifiers(MiningToolItem.createAttributeModifiers(COPPER_TOOL_MATERIAL, 1.5F, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 1F)));
        public static final Item COPPER_HOE = new HoeItem(COPPER_TOOL_MATERIAL, new Item.Settings()
                        .attributeModifiers(MiningToolItem.createAttributeModifiers(COPPER_TOOL_MATERIAL, -1, PLAYER_DEFAULT_ATTACK_SPEED_INVERSE + 2F)));

        private static Item armor(ArmorItem.Type type) {
                return new ArmorItem(COPPER_ARMOR_MATERIAL, type,
                                new Item.Settings().maxDamage(type.getMaxDamage(ModCopperArmorMaterial.DURABILITY_MULTIPLIER)));
        }*/
        /*?}*/

        public static final Item COPPER_NUGGET = new Item(new Item.Settings());

        public static final Item COPPER_TORCH = new VerticallyAttachableBlockItem(ModCopperBlocks.COPPER_TORCH, ModCopperBlocks.COPPER_WALL_TORCH, new Item.Settings().fireproof(), Direction.DOWN);

        public static void registerItems() {
                register("copper_helmet", COPPER_HELMET);
                register("copper_boots", COPPER_BOOTS);
                register("copper_leggings", COPPER_LEGGINGS);
                register("copper_chestplate", COPPER_CHESTPLATE);

                register("copper_horse_armor", COPPER_HORSE_ARMOR);

                register("copper_sword", COPPER_SWORD);
                register("copper_pickaxe", COPPER_PICKAXE);
                register("copper_axe", COPPER_AXE);
                register("copper_shovel", COPPER_SHOVEL);
                register("copper_hoe", COPPER_HOE);

                register("copper_nugget", COPPER_NUGGET);

                register("copper_torch", COPPER_TORCH);
        }

        private static void register(String name, Item item) {
                ModRegistrar.register(Registries.ITEM, name, item);
        }
}
