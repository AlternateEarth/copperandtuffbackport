package net.alternateearth.copperandtuffbackport.registry;

import net.alternateearth.copperandtuffbackport.CopperAndTuffBackport;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
/*? if forge {*/
/*import net.minecraftforge.registries.RegisterEvent;
*/
/*?}*/

import java.util.ArrayList;
import java.util.List;

/**
 * The one place this mod registers anything, so every registry class works unchanged on every loader.
 * <p>
 * Fabric registers each entry immediately. Forge only allows registration inside its own
 * {@code RegisterEvent}, so there entries are recorded and registered from {@link #onRegister}
 * when the event for their registry fires.
 */
public final class ModRegistrar {

    private record Entry<T>(Registry<T> registry, Identifier id, T value) {
    }

    private static final List<Entry<?>> PENDING = new ArrayList<>();

    private ModRegistrar() {
    }

    public static <T, V extends T> V register(Registry<T> registry, String name, V value) {
        Identifier id = new Identifier(CopperAndTuffBackport.MOD_ID, name);
        /*? if fabric {*/
        Registry.register(registry, id, value);
        /*?} else {*/
        /*PENDING.add(new Entry<T>(registry, id, value));*/
        /*?}*/
        return value;
    }

    /*? if forge {*/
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
