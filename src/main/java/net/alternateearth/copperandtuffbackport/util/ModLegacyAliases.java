package net.alternateearth.copperandtuffbackport.util;

// NeoForge only: there is no registry alias API on Fabric 1.21.1 (see the README's world upgrade note).
/*? if neoforge {*/
/*import net.alternateearth.copperandtuffbackport.registry.ModRegistrar;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.ArrayList;
import java.util.List;

// Before 1.21 this mod added chiseled copper, copper doors, trapdoors, grates and bulbs, the tuff
// variants and the bolt armor trim template. Vanilla has all of them from 1.21 on, under the same
// names, so this mod no longer registers its own. Aliasing the old copperandtuffbackport: names to
// the vanilla ones means a world from the 1.20.1 version of this mod keeps those blocks and items
// instead of losing them when it is opened on 1.21.1.
public final class ModLegacyAliases {

    private static final List<String> OXIDIZING_FAMILIES = List.of(
            "chiseled_copper", "copper_door", "copper_trapdoor", "copper_grate", "copper_bulb");

    private static final List<String> OXIDATION_PREFIXES = List.of(
            "", "exposed_", "weathered_", "oxidized_",
            "waxed_", "waxed_exposed_", "waxed_weathered_", "waxed_oxidized_");

    private static final List<String> TUFF_BLOCKS = List.of(
            "tuff_stairs", "tuff_slab", "tuff_wall", "chiseled_tuff",
            "polished_tuff", "polished_tuff_stairs", "polished_tuff_slab", "polished_tuff_wall",
            "tuff_bricks", "tuff_brick_stairs", "tuff_brick_slab", "tuff_brick_wall", "chiseled_tuff_bricks");

    private ModLegacyAliases() {
    }

    static List<String> blockNames() {
        List<String> names = new ArrayList<>();
        for (String family : OXIDIZING_FAMILIES) {
            for (String prefix : OXIDATION_PREFIXES) {
                names.add(prefix + family);
            }
        }
        names.addAll(TUFF_BLOCKS);
        return names;
    }

    public static void onRegister(RegisterEvent event) {
        if (event.getRegistryKey().equals(RegistryKeys.BLOCK)) {
            alias(event.getRegistry(RegistryKeys.BLOCK), blockNames());
        } else if (event.getRegistryKey().equals(RegistryKeys.ITEM)) {
            List<String> items = blockNames();
            items.add("bolt_armor_trim_smithing_template");
            alias(event.getRegistry(RegistryKeys.ITEM), items);
        }
    }

    private static void alias(Registry<?> registry, List<String> names) {
        for (String name : names) {
            registry.addAlias(ModRegistrar.id(name), Identifier.ofVanilla(name));
        }
    }
}*/
/*?}*/
