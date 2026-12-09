package net.alternateearth.copperandtuffbackport;

import net.alternateearth.copperandtuffbackport.registry.ModParticles;
import net.minecraft.client.particle.FlameParticle;
/*? if fabric {*/
import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.render.RenderLayer;
/*?}*/
/*? if forge {*/
/*import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
*/
/*?}*/

/**
 * Client-only setup. Never reference this class from common code.
 * <p>
 * Fabric: the "client" entrypoint in fabric.mod.json. Forge: {@link #register} is called from the
 * main mod constructor, only on the physical client. Blocks with see-through textures need the
 * cutout render layer: Fabric sets it here, Forge reads {@code "render_type": "cutout"} from the
 * block model JSON instead.
 */
/*? if fabric {*/
@Environment(EnvType.CLIENT)
public class CopperAndTuffBackportClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ParticleFactoryRegistry.getInstance().register(ModParticles.COPPER_FLAME, FlameParticle.Factory::new);
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutout(),
                ModCopperBlocks.COPPER_TORCH,
                ModCopperBlocks.COPPER_WALL_TORCH,
                ModCopperBlocks.COPPER_DOOR,
                ModCopperBlocks.COPPER_GRATE,
                ModCopperBlocks.COPPER_TRAPDOOR,
                ModCopperBlocks.COPPER_LANTERN,
                ModCopperBlocks.COPPER_CHAIN,
                ModCopperBlocks.COPPER_BARS,
                ModCopperBlocks.EXPOSED_COPPER_DOOR,
                ModCopperBlocks.EXPOSED_COPPER_GRATE,
                ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR,
                ModCopperBlocks.EXPOSED_COPPER_LANTERN,
                ModCopperBlocks.EXPOSED_COPPER_CHAIN,
                ModCopperBlocks.EXPOSED_COPPER_BARS,
                ModCopperBlocks.OXIDIZED_COPPER_DOOR,
                ModCopperBlocks.OXIDIZED_COPPER_GRATE,
                ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR,
                ModCopperBlocks.OXIDIZED_COPPER_LANTERN,
                ModCopperBlocks.OXIDIZED_COPPER_CHAIN,
                ModCopperBlocks.OXIDIZED_COPPER_BARS,
                ModCopperBlocks.WEATHERED_COPPER_DOOR,
                ModCopperBlocks.WEATHERED_COPPER_GRATE,
                ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR,
                ModCopperBlocks.WEATHERED_COPPER_LANTERN,
                ModCopperBlocks.WEATHERED_COPPER_CHAIN,
                ModCopperBlocks.WEATHERED_COPPER_BARS,
                ModCopperBlocks.WAXED_COPPER_DOOR,
                ModCopperBlocks.WAXED_COPPER_GRATE,
                ModCopperBlocks.WAXED_COPPER_TRAPDOOR,
                ModCopperBlocks.WAXED_COPPER_LANTERN,
                ModCopperBlocks.WAXED_COPPER_CHAIN,
                ModCopperBlocks.WAXED_COPPER_BARS,
                ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR,
                ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE,
                ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR,
                ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN,
                ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN,
                ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS,
                ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR,
                ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE,
                ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR,
                ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN,
                ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN,
                ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS,
                ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR,
                ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE,
                ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR,
                ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN,
                ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN,
                ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS
        );
    }
}
/*?} else {*/
/*public class CopperAndTuffBackportClient {

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(CopperAndTuffBackportClient::onRegisterParticleProviders);
    }

    private static void onRegisterParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.COPPER_FLAME, FlameParticle.Factory::new);
    }
}*/
/*?}*/
