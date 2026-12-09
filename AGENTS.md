# AGENTS.md

Guidance for AI coding agents making changes in this repository. Read this before making
changes; it's shorter than re-deriving these conventions from scratch each session. For the
"how do I build/run/open a PR" side of things, see [docs/CONTRIBUTING.md](docs/CONTRIBUTING.md)
instead — this doc stays focused on code structure and conventions.

## What this project is

A Minecraft mod that backports the copper and tuff blocks from 1.21 (Tricky Trials) and the
copper gear from 1.21.9 (the Copper Age) to older versions. It is built with
[Stonecraft](https://stonecraft.meza.gg) (which wires [Stonecutter](https://stonecutter.kikugie.dev/)
for multi-version and [Architectury Loom](https://docs.architectury.dev/) for multi-loader) to
target 5 Minecraft-version × loader combinations from **one** copy of the source:

| Minecraft | Loaders          | Content                                         |
|-----------|------------------|-------------------------------------------------|
| 1.20.1    | Fabric, Forge    | Everything                                      |
| 1.20.3    | Fabric           | Everything                                      |
| 1.21.1    | Fabric, NeoForge | Copper Age content only (vanilla has the rest)  |

The 1.20.1 Fabric jar also runs on 1.20.2 and the 1.20.3 one on 1.20.4: the `supported` table in
`build.gradle.kts` sets each jar's `fabric.mod.json` range and extra Modrinth versions. Those
pairs were checked by building against both versions (identical classes apart from the
datagen-only recipe provider, identical generated data); re-check before claiming another one.

Mod ID is `copperandtuffbackport` (never change it: it's in every existing world); the Java
package root is `net.alternateearth.copperandtuffbackport`. Originally written by XanthianZ
for Fabric 1.20.1; see README.md for the player-facing content list.

Building needs JDK 21 to run Gradle, plus a JDK 17 the 1.20.x targets compile against — see
README.md's "Requirements".

## How this repo is actually structured (read this before touching anything)

This is **not** a classic Architectury `common`/`fabric`/`forge` split. There is exactly
**one** copy of the source (`src/main/java`, `src/main/resources`), written with every
version/loader variant it needs, gated behind Stonecutter comment directives. At build time
Stonecutter *chisels* it into one fully-resolved copy per target under
`versions/<target>/build/generated/stonecutter/`, and Loom builds each independently.

**Always edit the root `src/` tree, never anything under `versions/<target>/`** — that is
regenerated on every build. (`versions/data/` and `versions/dependencies/` are the
exceptions: they are checked-in inputs, see the layout below.)

### The Stonecutter comment syntax

```java
/*? if <1.21 {*/
public static final DefaultParticleType COPPER_FLAME = ...;
/*?} else {*/
/*public static final SimpleParticleType COPPER_FLAME = ...;*/
/*?}*/
```

The **active** branch for a target is plain Java; every other branch is wrapped in a real
`/* */` block comment. The source as checked in is written for the VCS version,
`1.20.1-fabric`. Conditions test the Minecraft version (`<1.21`, `>=1.21`, chained with `&&`)
and/or the loader (`fabric`, `forge`, `neoforge`, or `forgeLike` for "Forge or NeoForge").

**Three hard-won gotchas** (all real bugs in Emerald Isle Flora, which this setup is copied
from; see `ModRecipeProvider`, `ModCopperBlocks` and `ModOxidation` for how this repo avoids them):

1. **Version comparisons are raw numeric, not semantic.** `26.2 >= 1.21.11` is `true`. This
   repo's conditions are bare `<1.21` / `>=1.21`, which is only safe because 1.21.1 is the
   newest target. **Adding a newer target means re-checking every `>=1.21` block** — and
   from 1.21.9 vanilla also has the Copper Age content, so most of the mod goes away there.
2. **Never nest a directive inside a block that is disabled on some target.** A real Java
   block comment can't nest, so the inner marker's `*/` closes the outer comment and corrupts
   the file. E.g. the datagen providers are Fabric-only *and* differ by version, so instead of
   an `if fabric` block containing an `if <1.21` block they use sibling blocks
   `/*? if fabric && <1.21 {*/ ... /*?}*/` and `/*? if fabric && >=1.21 {*/ ... /*?}*/`.
   Nesting is only safe when the outer block is active on *every* target.
3. **No bare `//` comment directly after a `{*/` or `else {*/` marker.** Put the comment above
   the marker, or inside the `/* ... */` wrapper.

Also keep `/** javadoc */` and `/* */` comments out of any block that is disabled somewhere —
same nesting problem. Use `//` there.

### Repository layout

```
src/main/java/...              All Java code, common and client-only, one source set,
                                Stonecutter-conditioned for all 4 targets.
src/main/resources/            fabric.mod.json, META-INF/mods.toml (Forge),
                                META-INF/neoforge.mods.toml, assets (blockstates, models,
                                textures, sounds, lang). Shared by every target; 1.21+ jars
                                leave out the assets of content vanilla has there
                                (processResources in build.gradle.kts).
versions/data/<mc>/src/main/generated/
                                Fabric datagen output for that Minecraft version (recipes,
                                recipe advancements, block loot tables, tags). Checked in,
                                never hand-edited, used by every loader of that version.
versions/data/<mc>/src/main/resources/
                                Hand-written per-version resources (1.20.1 and 1.20.3: the bolt trim
                                pattern; 1.21.1: the horse armor texture under the mod's
                                namespace).
versions/dependencies/<mc>.properties
                                Fabric Loader/API, Yarn, Forge/NeoForge builds per version.
versions/<target>/              Generated per-target sources and build output. Never edit.
modrinth/assets/                Images for the Modrinth page (not shipped in the jar).
docs/                           CONTRIBUTING.md, migration-plan.md (history of the move to
                                this setup).
```

There is no `src/main/resources/data`: all data is generated or per-version.

### Packages

- `net.alternateearth.copperandtuffbackport` — `CopperAndTuffBackport` (main entrypoint:
  Fabric `onInitialize`, Forge/NeoForge `@Mod` constructors; `registerContent()` creates and
  registers everything), `CopperAndTuffBackportClient` (client-only: Fabric cutout layers and
  the copper flame particle on every loader), `CopperAndTuffBackportDataGenerator` (Fabric-only
  datagen entrypoint).
- `registry` — one class per content type: `ModCopperBlocks`, `ModTuffBlocks` (<1.21 only),
  `ModCopperItems`, `ModTrimItems` (<1.21 only), `ModSounds`, `ModParticles`,
  `ModBlockSetTypes` (copper door/trapdoor sounds, <1.21 only), `ModItemGroup` (own tab +
  vanilla-tab placement), and `ModRegistrar`, the **only** place that registers anything.
- `block` — block classes. Every oxidizing block implements `ModOxidizable`.
- `item` — `ModCopperArmorMaterial` (a class on 1.20.1, a registered `RegistryEntry` on 1.21+)
  and `ModCopperToolMaterial`.
- `data` — the Fabric datagen providers and `ModTags`.
- `util` — `ModOxidation` (which block oxidizes/waxes into which, for every loader),
  `ModLootSpawn` (extra pools in vanilla loot tables), `ModLegacyAliases` (NeoForge only: maps
  this mod's pre-1.21 IDs to the vanilla blocks so old worlds upgrade).

Client-only code is identified by `@Environment(EnvType.CLIENT)` and by only being reached
from the Fabric `client` entrypoint or the Forge/NeoForge `Dist.CLIENT` branch of the main
constructor — there is no client package. Common code must never import
`CopperAndTuffBackportClient`; it compiles fine and crashes a dedicated server.

## Conventions to follow when adding content

- **Register through `ModRegistrar.register(registry, name, value)`** (or `registerEntry`
  where a 1.21 API wants a `RegistryEntry`). Fabric registers immediately; Forge/NeoForge queue
  the entry and register it from `RegisterEvent`. Never call `Registry.register` directly.
- **Identifiers**: `ModRegistrar.id(path)` for this mod's namespace (it handles
  `new Identifier` vs `Identifier.of`). Reuse `CopperAndTuffBackport.MOD_ID`, never the string.
- **Content vanilla has on a version must not even be constructed there.** On 1.21+ an
  unregistered block crashes at startup ("intrusive holders"). Gate fields, registration, tab
  entries, oxidation families, loot and datagen together, and add the asset names to the
  `processResources` exclude list in `build.gradle.kts`.
- **Translation keys**: add every new block/item to
  `src/main/resources/assets/copperandtuffbackport/lang/en_us.json` in the same change.
- **See-through blocks** (doors, trapdoors, grates, lanterns, chains, bars, torches): Fabric
  needs the block in `CopperAndTuffBackportClient.cutoutBlocks()`; Forge/NeoForge read
  `"render_type": "minecraft:cutout"` from the block model JSON. Do both.
- **Oxidizing blocks**: add the family (4 stages + 4 waxed) to `ModOxidation`'s `FAMILIES`,
  make the unwaxed blocks implement `ModOxidizable`, and nothing else — Fabric's
  `OxidizableBlocksRegistry`, the Forge/NeoForge axe and honeycomb events and random-tick
  oxidation all read that one table.
- **Creative tabs**: add entries in `ModItemGroup`'s `addTo*` methods through `TabEntries`;
  each loader adapts its own API to it. NeoForge throws if an `addAfter` anchor is missing, so
  the adapter falls back to appending — keep using the adapter, not the event directly.
- **Recipes, loot tables, tags**: edit the providers in `data/` and rerun datagen for every
  Minecraft version (docs/CONTRIBUTING.md). Never hand-edit `versions/data/*/src/main/generated`.
- **Extra loot in vanilla tables**: add to `ModLootSpawn.POOLS`; every loader's hook reads it.
- **Mixins**: none exist. Prefer loader events/APIs; if one is unavoidable, it needs a mixin
  config per loader (`fabric.mod.json` `"mixins"`, `[[mixins]]` in both toml files).

## Build & verification commands

```bash
./gradlew build                          # every target
./gradlew :1.21.1-neoforge:build          # one target
./gradlew :1.20.1-fabric:runDatagen       # regenerate data, one Minecraft version at a time
./gradlew :1.20.3-fabric:runDatagen
./gradlew :1.21.1-fabric:runDatagen
./gradlew :1.20.1-forge:deployToPrism     # copy the jar into a Prism instance named after the target
```

There is no automated test suite. `./gradlew build` (all targets) plus all three datagen runs
leaving `git status` clean is the minimum bar. **For anything touching registration,
rendering or interaction, a real-install test with `deployToPrism` is the actual bar**, not
`runClient` or a green build.

## Other gotchas

- `runClient` crashes in the loader's own dev bootstrap on `1.20.1-forge` and `1.21.1-fabric`
  (same as Emerald Isle Flora) — not a bug in this repo. Use `deployToPrism`.
- Verify API changes against the real jars (`javap -cp <jar> <class>`), not memory: the
  Loom caches under `~/.gradle/caches/fabric-loom` and `.gradle/loom-cache` hold the
  Yarn-named Minecraft jars for each target, including the NeoForge-patched one.
- Vanilla's `AbstractBlock.Settings.copy()` does not copy the spawn/solid/suffocation/vision
  predicates (Fabric's old `FabricBlockSettings.copyOf()` did); families that need them build
  settings from a factory method in `ModCopperBlocks`.
- `Blocks.never`, `createLightLevelFromLitBlockState` and the particle type constructor are
  only reachable on Fabric (Fabric API access wideners). Use the local helpers / anonymous
  subclass already in the code.
- Forge/NeoForge: lightning does not un-oxidize this mod's blocks (Fabric's registry handles
  it; the Forge/NeoForge event route has no hook for it). Known, accepted gap.
- 1.20.3 swapped the door, trapdoor and torch constructor arguments (`BlockSetType`/particle
  first) and added experimental vanilla classes named like ours (`OxidizableDoorBlock`,
  `OxidizableTrapdoorBlock`, `GrateBlock`, `OxidizableGrateBlock`, `BulbBlock`,
  `OxidizableBulbBlock`). The door classes split their `super(...)` call into sibling
  `<1.20.3` / `>=1.20.3 && <1.21` blocks (not nested: the files are `<1.21` only), and
  `ModCopperBlocks` imports our classes by name, since two wildcard imports are ambiguous there.
- 1.20.2 changed the datagen recipe exporter type, so the `<1.21` copy of `ModRecipeProvider`
  splits just those lines the same way.
- Fabric 1.21.1 has no registry alias API, so `ModLegacyAliases` is NeoForge-only and a
  1.20.1 world opened on Fabric 1.21.1 loses this mod's 1.21-vanilla blocks.
- Releases: Stonecraft passes the `DO_PUBLISH` env var straight to mod-publish-plugin's
  `dryRun`, so `DO_PUBLISH: "false"` is what makes `publishMods` really upload.
- Don't run `chiseledDatagen`: parallel datagen runs race on Fabric's stale-file cleanup.
