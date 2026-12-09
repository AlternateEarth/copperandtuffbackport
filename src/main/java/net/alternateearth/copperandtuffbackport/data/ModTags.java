package net.alternateearth.copperandtuffbackport.data;

import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

/** Tags this mod's data refers to that have no vanilla constant. */
public final class ModTags {
    private ModTags() {
    }

    public static final class Items {
        // Convention tag for copper nuggets, shared with other mods that add them. The convention
        // tags were renamed in 1.21 (c:copper_nuggets became c:nuggets/copper).
        /*? if <1.21 {*/
        public static final TagKey<Item> COPPER_NUGGETS = TagKey.of(RegistryKeys.ITEM, new Identifier("c", "copper_nuggets"));
        /*?} else {*/
        /*public static final TagKey<Item> COPPER_NUGGETS = TagKey.of(RegistryKeys.ITEM, Identifier.of("c", "nuggets/copper"));*/
        /*?}*/

        private Items() {
        }
    }
}
