package net.alternateearth.copperandtuffbackport.registry;

import net.alternateearth.copperandtuffbackport.CopperAndTuffBackport;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
/*? if >=1.21 {*/
/*import net.minecraft.registry.entry.RegistryEntry;
*/
/*?}*/
/*? if forge {*/
/*import net.minecraftforge.registries.RegisterEvent;
*/
/*?}*/
/*? if neoforge {*/
/*import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.RegisterEvent;
*/
/*?}*/

import java.util.ArrayList;
import java.util.List;

/**
 * The one place this mod registers anything, so every registry class works unchanged on every loader.
 * <p>
 * Fabric registers each entry immediately. Forge and NeoForge only allow registration inside their
 * own {@code RegisterEvent}, so there entries are recorded and registered from {@link #onRegister}
 * when the event for their registry fires.
 */
public final class ModRegistrar {

    private record Entry<T>(Registry<T> registry, Identifier id, T value) {
    }

    private static final List<Entry<?>> PENDING = new ArrayList<>();

    private ModRegistrar() {
    }

    /** An identifier in this mod's namespace. */
    public static Identifier id(String path) {
        /*? if <1.21 {*/
        return new Identifier(CopperAndTuffBackport.MOD_ID, path);
        /*?} else {*/
        /*return Identifier.of(CopperAndTuffBackport.MOD_ID, path);*/
        /*?}*/
    }

    public static <T, V extends T> V register(Registry<T> registry, String name, V value) {
        Identifier id = id(name);
        /*? if fabric {*/
        Registry.register(registry, id, value);
        /*?} else {*/
        /*PENDING.add(new Entry<T>(registry, id, value));*/
        /*?}*/
        return value;
    }

    // Registers like register(), but returns the registry entry (a holder) instead of the value, for
    // the 1.21+ APIs that take one, such as armor materials and their equip sound. On NeoForge the
    // holder is unbound until the RegisterEvent for its registry has run.
    /*? if fabric && >=1.21 {*/
    /*public static <T> RegistryEntry<T> registerEntry(Registry<T> registry, String name, T value) {
        return Registry.registerReference(registry, id(name), value);
    }*/
    /*?}*/
    /*? if neoforge {*/
    /*public static <T> RegistryEntry<T> registerEntry(Registry<T> registry, String name, T value) {
        Identifier id = id(name);
        PENDING.add(new Entry<T>(registry, id, value));
        return DeferredHolder.create(registry.getKey(), id);
    }*/
    /*?}*/

    /*? if forgeLike {*/
    /*public static void onRegister(RegisterEvent event) {
        // The first RegisterEvent creates every block, item, sound, etc. (filling PENDING);
        // each event then registers just the entries that belong to its registry.
        CopperAndTuffBackport.registerContent();
        for (Entry<?> entry : PENDING) {
            registerIfMatching(event, entry);
        }
    }

    private static <T> void registerIfMatching(RegisterEvent event, Entry<T> entry) {
        if (event.getRegistryKey().equals(entry.registry().getKey())) {
            event.register(entry.registry().getKey(), entry.id(), entry::value);
        }
    }*/
    /*?}*/
}
