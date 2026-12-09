import gg.meza.stonecraft.mod
import org.gradle.api.tasks.bundling.AbstractArchiveTask
import org.gradle.language.jvm.tasks.ProcessResources

plugins {
    id("gg.meza.stonecraft")
}

java {
    // Loom will automatically attach sourcesJar to a RemapSourcesJar task and to the
    // "build" task if it is present. If you remove this, sources will not be generated.
    withSourcesJar()
}

// What each target's jar runs on. A target also covers the next Minecraft versions when nothing
// the mod uses changed between them: building against those versions gave identical classes
// (apart from the datagen-only recipe provider) and identical generated data. Re-check that
// before adding a version here. Only the Fabric jars claim the extra versions: Forge and NeoForge
// builds are made for one Minecraft version each.
//  - fabricRange: the "minecraft" dependency in fabric.mod.json.
//  - extraVersions: also listed on Modrinth for the Fabric jar.
data class Supported(val fabricRange: String, val extraVersions: List<String>, val vanillaHasTrickyTrialsContent: Boolean)
val supported = when (mod.minecraftVersion) {
    "1.20.1" -> Supported(">=1.20.1 <1.20.3", listOf("1.20.2"), false)
    "1.20.3" -> Supported(">=1.20.3 <1.20.5", listOf("1.20.4"), false)
    "1.21.1" -> Supported("1.21.1", emptyList(), true)
    else -> error("No supported-versions entry for Minecraft ${mod.minecraftVersion} in build.gradle.kts")
}

modSettings {
    variableReplacements.put("minecraftRange", supported.fabricRange)
}

// Data is split per Minecraft version, because recipe/advancement/loot-table/tag formats and
// folder names changed at 1.21 (see docs/CONTRIBUTING.md):
//  - versions/data/<mc>/src/main/generated: Fabric datagen output (./gradlew :<mc>-fabric:runDatagen),
//    checked in and shared with every loader for that Minecraft version.
//  - versions/data/<mc>/src/main/resources: hand-written data for that version only.
val versionDataDir = rootProject.layout.projectDirectory.dir("versions/data/${mod.minecraftVersion}/src/main")

modSettings {
    generatedResources = versionDataDir.dir("generated")
}

// Stonecraft only auto-adds generatedResources for Forge-like targets; Fabric needs it added
// explicitly or the datagen output drops out of the built jar.
if (mod.isFabric) {
    sourceSets.main {
        resources.srcDir(modSettings.generatedResources)
    }
}
sourceSets.main {
    resources.srcDir(versionDataDir.dir("resources"))
}

// Fabric datagen keeps its own bookkeeping in a .cache folder inside the output directory.
tasks.named<ProcessResources>("processResources") {
    exclude(".cache/**")
}

// From 1.21 vanilla has chiseled copper, copper grates, bulbs, doors and trapdoors, the tuff
// variants and the bolt trim, so the code doesn't register this mod's copies there. Leave out their
// blockstates, models and textures too. Their sounds stay: sounds.json lists them, and a sound file
// missing from it would be logged at every resource load.
val vanillaHasTrickyTrialsContent = supported.vanillaHasTrickyTrialsContent
if (vanillaHasTrickyTrialsContent) {
    tasks.named<ProcessResources>("processResources") {
        listOf("chiseled_copper", "copper_door", "copper_trapdoor", "copper_grate", "copper_bulb", "tuff", "bolt").forEach { name ->
            exclude("assets/copperandtuffbackport/blockstates/*$name*")
            exclude("assets/copperandtuffbackport/models/**/*$name*")
            exclude("assets/copperandtuffbackport/textures/**/*$name*")
        }
        exclude("assets/minecraft/atlases/armor_trims.json")
    }
}

tasks.named<Jar>("jar") {
    from(rootProject.layout.projectDirectory.file("LICENSE")) {
        rename { "${it}_${mod.id}" }
    }
}

// Dev convenience: copy this target's built jar into the matching Prism Launcher
// instance's mods folder. Instance folder names are expected to match
// the chiseled subproject name exactly (e.g. "1.20.1-fabric").
val prismInstancesDir = (project.findProperty("prismInstancesDir") as String?)
    ?: "/home/Rhonan/.var/app/org.prismlauncher.PrismLauncher/data/PrismLauncher/instances"

tasks.register<Copy>("deployToPrism") {
    group = "deployment"
    description = "Copies the built jar into this target's matching Prism Launcher instance's mods folder."

    val instanceDir = file(prismInstancesDir).resolve(project.name)
    val modsDir = instanceDir.resolve("minecraft/mods")
    // Mojmap-only targets have nothing to remap, so Loom doesn't create a remapJar task
    // there - fall back to the plain jar task's output.
    val jarTaskName = if (tasks.names.contains("remapJar")) "remapJar" else "jar"
    val jarTask = tasks.named<AbstractArchiveTask>(jarTaskName)
    dependsOn(jarTask)

    onlyIf {
        val exists = instanceDir.exists()
        if (!exists) logger.warn("deployToPrism: no Prism instance '${project.name}' at $instanceDir, skipping")
        exists
    }

    doFirst {
        modsDir.mkdirs()
        modsDir.listFiles { f -> f.name.startsWith("${mod.id}-") && f.name.endsWith(".jar") }
            ?.forEach { it.delete() }
    }

    from(jarTask.flatMap { it.archiveFile })
    into(modsDir)
}

// Changelog for the current version is extracted from the CHANGELOG.md file, if it exists and has an entry for this version.
val changelogForCurrentVersion = run {
    val file = rootProject.layout.projectDirectory.file("CHANGELOG.md").asFile
    if (!file.exists()) return@run "No changelog provided."
    val lines = file.readLines()
    val start = lines.indexOfFirst { it.startsWith("## [${mod.version}]") }
    if (start == -1) return@run "No changelog provided."
    val end = lines.drop(start + 1).indexOfFirst { it.startsWith("## ") }
        .let { if (it == -1) lines.size else start + 1 + it }
    lines.subList(start + 1, end).joinToString("\n").trim()
}

// mod.loader is the lowercase Stonecutter loader id ("fabric"/"forge"/"neoforge").
val loaderDisplayName = when (mod.loader) {
    "neoforge" -> "NeoForge"
    else -> mod.loader.replaceFirstChar { it.uppercase() }
}

publishMods {
    version.set("${mod.version}+${mod.minecraftVersion}-${mod.loader}")
    displayName.set("${mod.name} ${mod.version} ($loaderDisplayName ${mod.minecraftVersion})")
    changelog.set(changelogForCurrentVersion)

    // Only do Modrinth if the environment variables are present, so CI can skip it if the secrets aren't set up.
    if (project.providers.environmentVariable("MODRINTH_TOKEN").isPresent &&
        project.providers.environmentVariable("MODRINTH_ID").isPresent) {
        modrinth {
            // Only require fabric-api if this is a Fabric build.
            if (mod.isFabric) {
                requires("fabric-api")
                minecraftVersions.addAll(supported.extraVersions)
            }
        }
    }
}
