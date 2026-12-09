pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.kikugie.dev/releases")
        maven("https://maven.fabricmc.net/")
        maven("https://maven.architectury.dev")
        maven("https://maven.minecraftforge.net")
        maven("https://maven.neoforged.net/releases/")
    }
}

plugins {
    id("gg.meza.stonecraft") version "1.12.5"
    id("dev.kikugie.stonecutter") version "0.9.7"
}

stonecutter {
    centralScript = "build.gradle.kts"
    kotlinController = true
    shared {
        fun mc(version: String, vararg loaders: String) {
            // Makes the relevant version directories, e.g. "1.20.1-fabric".
            for (loader in loaders) version("$version-$loader", version)
        }

        // The 1.20.1 and 1.20.3 Fabric jars also run on 1.20.2 and 1.20.4: see the supported-versions
        // table in build.gradle.kts.
        mc("1.20.1", "fabric", "forge")
        mc("1.20.3", "fabric")
        mc("1.21.1", "fabric", "neoforge")

        vcsVersion = "1.20.1-fabric"
    }
    create(rootProject)
}

rootProject.name = "copperandtuffbackport"
