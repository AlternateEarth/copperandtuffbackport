package net.alternateearth.copperandtuffbackport.registry;

import net.minecraft.particle.DefaultParticleType;
import net.minecraft.registry.Registries;

public class ModParticles {
    // DefaultParticleType's constructor is protected, hence the anonymous subclass
    // (the same thing Fabric API's FabricParticleTypes.simple() does).
    public static final DefaultParticleType COPPER_FLAME = ModRegistrar.register(
            Registries.PARTICLE_TYPE, "copper_flame", new DefaultParticleType(false) {});

    public static void registerParticles() {
    }
}
