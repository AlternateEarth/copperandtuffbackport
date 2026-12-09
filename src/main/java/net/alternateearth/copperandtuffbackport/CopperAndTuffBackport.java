package net.alternateearth.copperandtuffbackport;

import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.alternateearth.copperandtuffbackport.registry.ModItemGroup;
import net.alternateearth.copperandtuffbackport.registry.ModParticles;
import net.alternateearth.copperandtuffbackport.registry.ModSounds;
/*? if <1.21 {*/
import net.alternateearth.copperandtuffbackport.registry.ModTrimItems;
import net.alternateearth.copperandtuffbackport.registry.ModTuffBlocks;
/*?}*/
import net.alternateearth.copperandtuffbackport.util.ModLootSpawn;
import net.alternateearth.copperandtuffbackport.util.ModOxidation;
/*? if fabric {*/
import net.fabricmc.api.ModInitializer;
/*?}*/
/*? if forge {*/
/*import net.alternateearth.copperandtuffbackport.registry.ModRegistrar;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
*/
/*?}*/
/*? if neoforge {*/
/*import net.alternateearth.copperandtuffbackport.registry.ModRegistrar;
import net.alternateearth.copperandtuffbackport.util.ModLegacyAliases;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
*/
/*?}*/

/**
 * Main (common) entrypoint, running on both client and dedicated server.
 * Fabric calls {@code onInitialize}; Forge and NeoForge construct this class, and registration is
 * driven by their {@code RegisterEvent} through {@code ModRegistrar}.
 */
/*? if forgeLike {*/
/*@Mod(CopperAndTuffBackport.MOD_ID)*/
/*?}*/
/*? if fabric {*/
public class CopperAndTuffBackport implements ModInitializer {
/*?} else {*/
/*public class CopperAndTuffBackport {*/
/*?}*/

    /** Must match the "id" field in fabric.mod.json / mods.toml. */
    public static final String MOD_ID = "copperandtuffbackport";

    private static boolean contentRegistered = false;

    /*? if forge {*/
    /*public CopperAndTuffBackport() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(ModRegistrar::onRegister);
        modEventBus.addListener(ModItemGroup::onBuildCreativeTabContents);
        ModLootSpawn.register();
        ModOxidation.register();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            CopperAndTuffBackportClient.register(modEventBus);
        }
    }*/
    /*?}*/

    /*? if neoforge {*/
    /*public CopperAndTuffBackport(IEventBus modEventBus) {
        modEventBus.addListener(ModRegistrar::onRegister);
        modEventBus.addListener(ModLegacyAliases::onRegister);
        modEventBus.addListener(ModItemGroup::onBuildCreativeTabContents);
        ModLootSpawn.register();
        ModOxidation.register();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            CopperAndTuffBackportClient.register(modEventBus);
        }
    }*/
    /*?}*/

    /*? if fabric {*/
    @Override
    public void onInitialize() {
        registerContent();
        ModItemGroup.register();
        ModLootSpawn.register();
        ModOxidation.register();
    }
    /*?}*/

    /**
     * Creates and registers every block, item, sound, particle and creative tab. Safe to call
     * more than once; only the first call does anything.
     */
    public static void registerContent() {
        if (contentRegistered) return;
        contentRegistered = true;

        ModSounds.registerSounds();
        ModParticles.registerParticles();
        ModCopperBlocks.registerBlocks();
        ModCopperItems.registerItems();
        /*? if <1.21 {*/
        ModTuffBlocks.registerBlocks();
        ModTrimItems.registerItems();
        /*?}*/
        ModItemGroup.registerItemGroup();
    }
}
