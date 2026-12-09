package net.alternateearth.copperandtuffbackport.registry;

// Vanilla has this content from 1.21 on, so this file only builds for older versions.
/*? if <1.21 {*/
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.alternateearth.copperandtuffbackport.CopperAndTuffBackport;

public class ModTrimItems {
    public static final Item BOLT_ARMOR_TRIM_SMITHING_TEMPLATE = SmithingTemplateItem.of(new Identifier(CopperAndTuffBackport.MOD_ID, "bolt_armor_trim_smithing_template"));

    public static void registerItems() {
        register("bolt_armor_trim_smithing_template", BOLT_ARMOR_TRIM_SMITHING_TEMPLATE);
    }

    private static void register(String name, Item item) {
        ModRegistrar.register(Registries.ITEM, name, item);
    }
}
/*?}*/
