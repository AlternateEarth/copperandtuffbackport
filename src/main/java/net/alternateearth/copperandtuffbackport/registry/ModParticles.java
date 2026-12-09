package net.alternateearth.copperandtuffbackport.registry;

/*? if <1.21 {*/
import net.minecraft.particle.DefaultParticleType;
/*?} else {*/
/*import net.minecraft.particle.SimpleParticleType;*/
/*?}*/
import net.minecraft.registry.Registries;

public class ModParticles {
    // DefaultParticleType's (SimpleParticleType from 1.21) constructor is protected, hence the anonymous subclass
    // (the same thing Fabric API's FabricParticleTypes.simple() does).
    /*? if <1.21 {*/
    public static final DefaultParticleType COPPER_FLAME = ModRegistrar.register(
            Registries.PARTICLE_TYPE, "copper_flame", new DefaultParticleType(false) {});
    /*?} else {*/
    /*public static final SimpleParticleType COPPER_FLAME = ModRegistrar.register(
            Registries.PARTICLE_TYPE, "copper_flame", new SimpleParticleType(false) {});*/
    /*?}*/

    public static void registerParticles() {
    }
}
