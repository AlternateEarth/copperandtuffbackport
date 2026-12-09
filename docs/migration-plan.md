# Migration plan: Copper and Tuff Backport → Emerald Isle Flora standards

Reference repo: `AlternateEarth/emerald-isle-flora` (EIF), as of its current `main`.

## 1. Where the two repos stand today

| Area | Copper and Tuff Backport (now) | Emerald Isle Flora (target standard) |
|---|---|---|
| Build tooling | Plain `fabric-loom`, Groovy `build.gradle` | Stonecraft `gg.meza.stonecraft` 1.12.5 + Stonecutter 0.9.7, Kotlin DSL (`*.gradle.kts`) |
| Gradle / JDK | Gradle 9.6.1 wrapper, but `it.options.release = 17` and comments claim Loom 1.10 / JDK 17 | Gradle 9.6.1, JDK 21 to build, toolchains per target |
| Targets | 1.20.1 Fabric only | 1.20.1 Fabric+Forge, 1.21.1 Fabric+NeoForge, 1.21.11 Fabric+NeoForge, 26.2 Fabric+NeoForge |
| Per-version deps | `gradle.properties` | `versions/dependencies/<mc>.properties` |
| Properties naming | `mod_version`, `maven_group=xanthian`, `archives_base_name` | `mod.id`, `mod.name`, `mod.version`, `mod.group=net.alternateearth`, `mod.description` |
| Java package | `xanthian.copperandtuffbackport` | `net.alternateearth.<modid>` |
| Data files | Hand-written JSON, 1.20.1 layout only (`recipes/`, `advancements/`, `loot_tables/`, `tags/blocks`) | Shared `src/main/resources` + per-format-group overrides in `versions/data/<group>/`; datagen output in `src/main/generated/{yarn,mojmap}` |
| Loader metadata | `fabric.mod.json` only (old `"fabric"` dependency id) | `fabric.mod.json` + `META-INF/mods.toml` + `META-INF/neoforge.mods.toml`, templated per target |
| Publishing | `Kir-Antipov/mc-publish`, Fabric 1.20.1 only, `MAX_GAME_VERSION=1.20.2` | Stonecraft `publishMods` (all targets in one run), changelog section taken from `CHANGELOG.md` |
| CI action | `build-mod` defaults to Java 17, has **no** `verify-datagen` input (yet the workflows pass it) | Java 21, `verify-datagen` regenerates and diffs checked-in data |
| Docs | `readme.md`, `docs/modding_reference.md` | `README.md`, `AGENTS.md`, `docs/CONTRIBUTING.md`, `CHANGELOG.md`, `.github/pull_request_template.md`, `modrinth/assets/` |
| Dev tasks | none | `deployToPrism`, per-target `runClient`/`runServer`/`runDatagen` |
| Unused deps | Cloth Config + Mod Menu in `build.gradle`, but no config code and not declared in `fabric.mod.json` | Used for a real config screen |

## 2. Targets (decided: 1.20.1 and 1.21.1)

This mod backports content that vanilla now ships. Matching EIF's matrix row for row means
shipping blocks that duplicate vanilla ones:

| Content | Vanilla since | Still useful on 1.21.1? | On 1.21.11 / 26.2? |
|---|---|---|---|
| Chiseled copper, copper grate, bulb, door, trapdoor (all oxidation/wax stages) | 1.21 | No, vanilla has them | No |
| All tuff variants (polished, bricks, chiseled, slabs/stairs/walls) | 1.21 | No | No |
| Bolt armor trim | 1.21 | No | No |
| Copper lantern, chain, bars (all stages) | 1.21.9 (Copper Age) | **Yes** | No |
| Copper armor, tools, nugget, horse armor, torch | 1.21.9 | **Yes** | No |

**Decision:** adopt EIF's tooling, layout and standards in full, but ship this matrix:

| Minecraft | Loaders | Content |
|---|---|---|
| 1.20.1 | Fabric, Forge | Everything (as today) |
| 1.21.1 | Fabric, NeoForge | Copper Age subset only (lantern, chain, bars, armor, tools, nugget, horse armor, torch) |
| 1.21.11 | — | Not shipped: vanilla already has every item |
| 26.2 | — | Not shipped: vanilla already has every item |

The Stonecutter `settings.gradle.kts` is written the same way as EIF's, so adding a row
later is a one-line change.

**Mod ID stays `copperandtuffbackport`.** Changing it would delete every placed block in existing worlds.

## 3. Phase 0 — Clean-up on the current single-target build (one small PR) — DONE

Low risk, makes later diffs smaller:

1. Rename `readme.md` → `README.md`.
2. Fix `gradle.properties` comments that contradict the values (Loom 1.10/JDK 17 text vs `loom_version=1.17-SNAPSHOT`).
3. Remove the unused Cloth Config and Mod Menu dependencies and repositories (no config code uses them). Re-add only if a config screen is wanted.
4. `.github/actions/build-mod/action.yml`: default Java 21; add the `verify-datagen` input (no-op for now) so the workflows stop passing an undeclared input.
5. `fabric.mod.json`: dependency id `fabric` → `fabric-api`; tighten `fabricloader`.
6. Replace `.gitignore` with EIF's (adds `.agents/`, `run/`, generated `.cache` dirs; drops unrelated `*.jar` noise rules). This plan lives in `docs/` so it stays tracked.
7. Add `CHANGELOG.md` (Keep a Changelog, same header text as EIF) with a `## [1.4.0]` entry, and `.github/pull_request_template.md` (checklist naming this repo's targets).

Verify: `./gradlew build` green; jar loads in a 1.20.1 Fabric instance.

## 4. Phase 1 — Move to Stonecraft/Stonecutter with a single target (1.20.1-fabric) — DONE, real-install test pending

Goal: same jar as today, new build system. No new loaders or versions yet.

1. Delete `build.gradle`, `settings.gradle`; add `settings.gradle.kts`, `stonecutter.gradle.kts`, `build.gradle.kts` modelled on EIF's (repositories, plugin versions, `deployToPrism`, `publishMods`, changelog extraction, LICENSE in jar).
   `settings.gradle.kts` starts with only `mc("1.20.1", "fabric")`, `vcsVersion = "1.20.1-fabric"`.
2. `gradle.properties` → EIF shape:
   ```
   mod.id=copperandtuffbackport
   mod.name=Copper and Tuff Backport
   mod.version=1.4.0
   mod.group=net.alternateearth
   mod.description=Backport of 1.21 Copper & Tuff features
   ```
   plus EIF's `systemProp` network-retry settings.
3. Create `versions/dependencies/1.20.1.properties` by copying EIF's (same Fabric Loader 0.19.3, Fabric API 0.92.9+1.20.1, Yarn 1.20.1+build.10, Forge 1.20.1-47.4.10).
4. Move the package `xanthian.copperandtuffbackport` → `net.alternateearth.copperandtuffbackport`; rename `Initialise`/`ClientInit` to `CopperAndTuffBackport`/`CopperAndTuffBackportClient`; update `fabric.mod.json` entrypoints. Resulting layout:
   - `registry/`: `ModCopperBlocks`, `ModTuffBlocks`, `ModCopperItems`, `ModTrimItems`, `ModParticles`, `ModSounds`, `ModBlockSetTypes`, `ModItemGroup`
   - `block/`: the custom block classes (bulb, grate, door, trapdoor, lantern, chain, bars)
   - `item/`: `ModCopperArmorMaterial`, `ModCopperToolMaterial`
   - `util/`: `ModOxidation` (was `ModRegistries`), `ModLootSpawn`
5. Template `fabric.mod.json` with `${version}`/`${minecraft_version}`-style tokens as Stonecraft expects (copy EIF's file shape).

Notes from doing it: the jar is now named `copperandtuffbackport-fabric-<version>+mc1.20.1.jar` under `versions/1.20.1-fabric/build/libs/`, so the CI upload path and the release workflow's file glob and `mod.version` check were updated in the same PR. Building needs a JDK 17 install alongside JDK 21 (GitHub's Ubuntu runners have both).

Verify: `./gradlew :1.20.1-fabric:build`; diff the new jar's contents against the Phase 0 jar (only package names should differ); `deployToPrism` into a 1.20.1-fabric instance and load an existing world: all blocks must still be present.

## 5. Phase 2 — Add 1.20.1-forge — DONE, real-install test pending

Every Fabric API call now has a Forge path, inside `/*? if fabric {*/ … /*?} else {*/ … /*?}*/` blocks. What was actually done (differs from the original sketch in a few places):

| Fabric API used before | Now (both loaders unless stated) |
|---|---|
| `Registry.register` at init | `registry/ModRegistrar`: every registry class calls `ModRegistrar.register(...)` once. Fabric registers immediately; Forge records the entry and registers it from `RegisterEvent` (the first event runs `CopperAndTuffBackport.registerContent()`). One list instead of EIF's duplicated Fabric/Forge lists. |
| `FabricBlockSettings`, `FabricItemSettings` | Vanilla `AbstractBlock.Settings` / `Item.Settings`. Vanilla `copy()` does **not** copy the spawn/solid/suffocation/vision predicates that Fabric's `copyOf()` did, so grates, trapdoors and bulbs now build their settings from `grateSettings`/`trapdoorSettings`/`bulbSettings` factories (same values as before for every stage and waxed twin). `Blocks.never` and `createLightLevelFromLitBlockState` are private in vanilla, so `ModCopperBlocks` has local copies. |
| `BlockSetTypeBuilder` | Kept on Fabric (vanilla `BlockSetType.register` is private there); vanilla constructor + `BlockSetType.register` on Forge. |
| `OxidizableBlocksRegistry` | `util/ModOxidation` holds the 8 block families (same 56 pairs as before). Blocks implement `block/ModOxidizable`, which reads that table for random-tick oxidation; chiseled copper uses the new `OxidizableCopperBlock`. Fabric still feeds every pair to `OxidizableBlocksRegistry`. Forge: axe scrape/wax-off via `BlockToolModificationEvent`, honeycomb via `PlayerInteractEvent.RightClickBlock` (doors/trapdoors only while sneaking, matching vanilla's use order). |
| `ItemGroupEvents`, `FabricItemGroup` | Own tab built with the vanilla builder's `entries(...)`; vanilla-tab placement written once against `ModItemGroup.TabEntries`, adapted to Fabric's `ItemGroupEvents` and Forge's `BuildCreativeModeTabContentsEvent` (`putAfter`/`putBefore`). |
| `LootTableEvents.MODIFY` | Shared table of pools in `util/ModLootSpawn`. Forge uses `LootTableLoadEvent` (no global-loot-modifier JSON needed on 1.20.1); pools are named `copperandtuffbackport:extra_loot` because Forge rejects duplicate pool names. |
| `BlockRenderLayerMap` | Still used on Fabric. Forge: `"render_type": "minecraft:cutout"` added to the 86 block models used by the 50 see-through blocks (Fabric ignores the key). |
| `ParticleFactoryRegistry` | Forge: `RegisterParticleProvidersEvent`, wired from the main constructor only on the physical client. |
| `FabricParticleTypes.simple()` | `new DefaultParticleType(false) {}` (constructor is protected). |

Also added: `META-INF/mods.toml`, `forge_version=1.20.1-47.4.10` in `versions/dependencies/1.20.1.properties`.

Known Forge gaps (not handled, low impact): lightning does not un-oxidize this mod's blocks, since that reads vanilla's table, which Forge gives no way to extend.

Release: until Phase 4 the release workflow still publishes only the Fabric jar; the push-to-main CI artifact already includes both.

Verify: `./gradlew build` (both targets) — passes. Still to do, real-install test in a 1.20.1-forge Prism instance (EIF's AGENTS.md notes `runClient` is broken on 1.20.1-forge, so use `deployToPrism`): oxidation over time, axe scrape, axe wax-off, honeycomb wax (including doors while sneaking), creative tab + vanilla-tab placement, horse armor loot, bolt template drop, copper torch particle, cutout rendering, door/trapdoor sounds, copper pickaxe mining iron ore. Re-check the same on 1.20.1-fabric, since its registration and block settings code changed too.

## 6. Phase 3 — Add 1.21.1 Fabric + NeoForge (Copper Age subset) — done

3a. **Generated data (done first, as Phase 3a).** Done, slightly differently from EIF: Fabric datagen (`CopperAndTuffBackportDataGenerator` with recipe, block loot table and block/item tag providers) writes straight into a per-version folder, so no shared output directory and no copying step.
   - `versions/data/<mc>/src/main/generated/`: datagen output (`modSettings.generatedResources`), committed. 1.20.1 reproduces the old hand-written JSON exactly (checked file by file; the only differences are omitted defaults such as `"count": 1`, consistent recipe-book categories, and new unlock advancements for the three nugget recipes that had none).
   - `versions/data/<mc>/src/main/resources/`: hand-written per-version data (the bolt `trim_pattern`, which 1.21.1 doesn't need).
   - Both are resource dirs for every loader of that Minecraft version (`build.gradle.kts`). The 1.21.1 run produces the singular folder names, `"id"` results and `c:nuggets/copper` by itself; each provider keeps one full copy per version range (`fabric && <1.21`, `fabric && >=1.21`), like EIF.
   - CI `verify-datagen` wipes each generated folder, reruns datagen and fails on any `git status` change. How-to: `docs/CONTRIBUTING.md`, "Generated data".
3b. **1.21.1 targets.** `mc("1.21.1", "fabric", "neoforge")`; `versions/dependencies/1.21.1.properties` copied from EIF (Fabric API 0.116.15+1.21.1, Yarn 1.21.1+build.3, NeoForge 21.1.248, `yarn_mappings_neoforge_patch=1.21+build.6`); `META-INF/neoforge.mods.toml`.
   - **Content gating.** Everything vanilla has from 1.21 is behind `/*? if <1.21 {*/`: whole files for the block classes only those families use (`BulbBlock`, `GrateBlock`, `CopperDoorBlock`, the `Oxidizable*` door/trapdoor/grate/bulb/copper blocks), `ModTuffBlocks` and `ModTrimItems`; fields, registration, settings helpers, sounds, oxidation families, creative-tab entries, cutout list and the bolt loot entry elsewhere. Unregistered blocks must not even be constructed on 1.21 (intrusive holders), which this also guarantees. `ModBlockSetTypes` is an empty class on 1.21. The matching blockstates/models/textures and the trim atlas are left out of 1.21 jars in `processResources`; sounds stay (`sounds.json` lists them).
   - **Version checks** are bare `<1.21` / `>=1.21`. That is safe while 1.21.1 is the newest target; any later target (and certainly 1.21.9+, where vanilla has the Copper Age content too) has to revisit every `>=1.21` block, per EIF's raw-numeric comparison gotcha.
   - **API changes** (all checked with `javap` against the 1.21.1 jars): `ArmorMaterial` is a registered record, so `ModCopperArmorMaterial.register()` returns a `RegistryEntry` (layer texture kept at `minecraft:copper`; `BODY` = 4 for the horse armor), and the equip sound is a `RegistryEntry` too. `ModRegistrar.registerEntry` returns `Registry.registerReference` on Fabric and a `DeferredHolder` on NeoForge (`ArmorItem` resolves its material lazily, so an unbound holder is fine at construction). `HorseArmorItem` → `AnimalArmorItem` (texture now `copperandtuffbackport:textures/entity/horse/armor/horse_armor_copper.png`, shipped from `versions/data/1.21.1/src/main/resources`). Tool material: `getInverseTag()` = `INCORRECT_FOR_STONE_TOOL`; tools take their damage/speed through `attributeModifiers(...)` with the same numbers. `Identifier.of`, `SimpleParticleType`, particle-first torch constructors, `LootTableEvents` v3.
   - **NeoForge** reuses the Forge code paths (`RegisterEvent`, `BuildCreativeModeTabContentsEvent`, `LootTableLoadEvent`, `BlockToolModificationEvent` with `ItemAbilities`, `RightClickBlock` honeycomb, `RegisterParticleProvidersEvent`) instead of the `neoforge:oxidizables`/`waxables` data maps, so oxidation stays defined in one place (`ModOxidation`) for every loader. Its creative-tab `insertAfter` throws when the anchor is missing, so the adapter falls back to appending, like the other loaders.
   - **World upgrade.** NeoForge: `util/ModLegacyAliases` adds `Registry#addAlias` entries from every old `copperandtuffbackport:` block/item ID to the vanilla one (all 53 blocks keep the same path, and their state properties match vanilla's). Fabric 1.21.1 has no alias API (none in vanilla or Fabric API), so those blocks and items are lost there; a mixin into registry lookups would be needed and is not done. Trim patterns are a data registry and can't be aliased this way, so bolt-trimmed armor loses its trim on both. All of this is in the README and CHANGELOG.

Verify: full `./gradlew build` (all four targets) passes, both datagen runs are reproducible, and the 1.21.1 jars contain no 1.21-vanilla classes or assets and no model/texture references to missing files. Still to do, real-install: 1.21.1-neoforge (`runClient` or Prism; not tried yet) and 1.21.1-fabric via `deployToPrism`: every block, oxidation over time, axe scrape/wax-off, honeycomb waxing, creative tabs, armor/horse armor textures and protection, copper tools mining iron ore, loot. Then open a 1.20.1 world containing every block on 1.21.1-neoforge and check the aliases.

## 7. Phase 4 — CI, release, docs — done

1. Copy EIF's three workflows + `build-mod` action; change the artifact name to `copper-and-tuff-backport-…` and paths to `versions/*/build/libs/*.jar`; `MODRINTH_ID: Cl2pHhNx`; keep the Modrinth images out of CI triggers (`paths-ignore`).
   `verify-datagen` runs one datagen per format group (e.g. `:1.20.1-fabric:runDatagen`, `:1.21.1-fabric:runDatagen`), never `chiseledDatagen` (EIF documents a race with parallel runs).
2. Release: tag check reads `mod.version`; CHANGELOG section check; `./gradlew publishMods`; `gh release create` with all jars. Drop `mc-publish`.
3. Docs:
   - `README.md` restructured like EIF's (matrix table up front, content table, which items exist on which version, Requirements = JDK 21, build/run per target). Keep the XanthianZ credit and links.
   - `AGENTS.md` adapted from EIF's: Stonecutter syntax and its three gotchas, package layout, conventions (one registry class per content type, `MOD_ID` constant, lang keys in the same PR, cutout via model JSON on Forge/NeoForge, oxidation pairs registered in one place, loot changes on every loader), verification bar = `deployToPrism`.
   - `docs/CONTRIBUTING.md` from EIF's; fold the useful links from `docs/modding_reference.md` into it and delete that file.
   - Move `assets/` Modrinth images to `modrinth/assets/` to match.
4. `CHANGELOG.md` entry for the release, written for players (new loaders/versions, what is not on 1.21.1 and why, world-upgrade note).

Done:
- Workflows and the `build-mod` action match EIF's; `release-tag.yml` has `MODRINTH_ID: Cl2pHhNx` and a release title for this mod. The push/PR workflows ignore `**.md` and `modrinth/**`.
- **`DO_PUBLISH` is inverted.** Stonecraft passes the env var straight to mod-publish-plugin's `dryRun` (default `"true"`), so `DO_PUBLISH: "false"` is what really uploads (checked with `javap` on Stonecraft's `PublishingKt`, and with a local `./gradlew publishMods`, which printed "Dry run publishModrinth" for all four jars). EIF's workflow comment says the opposite; this repo's comments describe the real behaviour.
- Release needs the `PUBLISH_MODRINTH_TOKEN` and `PUBLISH_GITHUB_TOKEN` repository secrets, and a `## [1.4.0] - <date>` CHANGELOG heading before tagging `v1.4.0`.
- `AGENTS.md`, `docs/CONTRIBUTING.md` (with the links from `modding_reference.md`, now deleted) and the README restructure are in; the README item table has an "On 1.21.1" column. The Modrinth images moved to `modrinth/assets/`; the Modrinth page's description may still link the old `assets/modrinth/` URLs.
- `mod.description` in `gradle.properties` now feeds `fabric.mod.json` as well as both toml files.

Verify: `./gradlew build` (all four targets) and a local dry-run `publishMods` pass. Real-install testing from Phases 2 and 3 is still outstanding.

## 7a. After Phase 4 — 1.20.3 Fabric (also 1.20.2 and 1.20.4) — done

The old repo had a separate `versions/1.20.3` branch: a Fabric build against 1.20.3, published for 1.20.3–1.20.6, and `main` published 1.20.1 for 1.20.1–1.20.2. That branch's changes are now a `1.20.3-fabric` target in the one source tree:
- 1.20.3 swapped the door/trapdoor/torch constructor arguments. The door classes and a `waxedTrapdoor` helper split their constructor call into sibling `<1.20.3` / `>=1.20.3 && <1.21` blocks; the torch's existing `<1.21` / else pair became `<1.20.3` / else.
- 1.20.3's experimental vanilla classes share names with ours (`OxidizableDoorBlock`, `GrateBlock`, `BulbBlock`, ...); `ModCopperBlocks` imports ours by name instead of the branch's fully-qualified names.
- 1.20.2 changed datagen's recipe exporter type; `ModRecipeProvider` splits those five lines.
- `versions/data/1.20.3` holds its own datagen output (1.20.3 recipes add `show_notification`; advancement criteria are written differently) and the bolt trim pattern.
- Extra versions per jar: `build.gradle.kts`'s `supported` table sets `fabric.mod.json`'s `minecraft` range (`>=1.20.1 <1.20.3`, `>=1.20.3 <1.20.5`, `1.21.1`, replacing the old `~${minecraftVersion}`, which let the 1.20.1 jar load on 1.20.3+ and the 1.21.1 jar on 1.21.2+) and adds 1.20.2 / 1.20.4 to the Fabric jars' Modrinth versions. Checked with temporary 1.20.2 and 1.20.4 targets: the remapped jars' classes were identical to 1.20.1's / 1.20.3's apart from the datagen-only `ModRecipeProvider`, and the generated data matched (1.20.1 vs 1.20.2 only reorders advancement requirements; 1.20.3 vs 1.20.4 byte-identical).
- Not claimed any more: 1.20.5 and 1.20.6. The old branch listed them, but 1.20.5 changed items, armor materials, horse armor and the loot APIs, so a 1.20.3 jar can't work there. A `1.20.6` target would need the 1.21-style APIs with the full content.

Verify: `./gradlew build` (all five targets) and the three datagen runs pass; still to do, a real-install test of `1.20.3-fabric` on 1.20.3 and 1.20.4 (doors, trapdoors, torches especially) and of `1.20.1-fabric` on 1.20.2.

## 8. Suggested PR sequence

1. Phase 0 clean-up
2. Phase 1 Stonecraft, 1.20.1-fabric only, package rename
3. Phase 2 1.20.1-forge
4. Phase 3a datagen + `versions/data` split, still building only 1.20.1
5. Phase 3b 1.21.1 Fabric + NeoForge, content gating, aliases
6. Phase 4 CI/release/docs → tag `v1.4.0` (`mod.version`)

Each PR must pass `./gradlew build` for every target defined at that point, and include a real-install test of the targets it touches.

## 9. Decisions and open questions

Decided:
- Targets: 1.20.1 (Fabric, Forge) and 1.21.1 (Fabric, NeoForge).
- Package rename to `net.alternateearth.copperandtuffbackport`: yes (done in Phase 1).
- 1.21 data files: generate them with Fabric datagen (Phase 3a), not a one-off conversion script.

Open:
1. Add a config screen (Cloth Config / Mod Menu, EIF-style)? Phase 0 removed the unused dependencies; re-add them only if a config screen is wanted.
