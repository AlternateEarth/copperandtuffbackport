# Contributing to Copper and Tuff Backport

Thanks for looking at contributing. This doc covers the "how do I actually do things" side
of working on this project. For why the code is organized the way it is, and its
conventions and pitfalls, see [AGENTS.md](../AGENTS.md). **Read AGENTS.md's "How this repo is
actually structured" section first**: this is a Stonecutter-chiseled, multi-version,
multi-loader project built from one source tree, and that changes how almost everything
below works.

## Setting up

See the README's "Requirements" and "Building" sections for the JDK/Gradle setup; they
aren't repeated here so the two can't drift apart.

### Running and debugging from an IDE

IntelliJ IDEA (or VS Code with the Java and Gradle extensions) creates one client/server run
configuration pair **per target** when it imports the Gradle project. Set the project SDK to
JDK 21.

Code completion follows the **active** Stonecutter version, `stonecutter active "..."` in
`stonecutter.gradle.kts`. Don't edit that line by hand (it's marked `DO NOT EDIT`); switch it
with the Stonecutter Gradle tasks (`./gradlew "Set active project to 1.21.1-neoforge"`) and
switch it back to `1.20.1-fabric` before committing, because the checked-in source is written
for that version. The active version has no effect on what gets built.

```bash
./gradlew :<target>:runServer   # dedicated server for one target
./gradlew :<target>:genSources  # readable Minecraft sources for "Go to definition"
```

If VS Code's Java support gets confused after switching versions, run "Java: Clean Java
Language Server Workspace" from the command palette.

## Adding a block or item

1. Create it in the matching registry class (`registry/ModCopperBlocks.java`,
   `ModCopperItems.java`, ...) and register it there with `ModRegistrar.register(...)`, next
   to the existing entries. Blocks with an item use `ModCopperBlocks.register(name, block)`.
2. If vanilla has it on some Minecraft version, gate it: see AGENTS.md's conventions. Today
   that means `/*? if <1.21 {*/` around the field, its registration, tab entries, oxidation
   family, loot and datagen, plus its asset names in `build.gradle.kts`'s exclude list.
3. Add it to the creative tabs in `registry/ModItemGroup.java` (`addToMod` and the matching
   vanilla tab method).
4. Add its translation key to `src/main/resources/assets/copperandtuffbackport/lang/en_us.json`,
   and its blockstate, models and textures under `src/main/resources/assets/copperandtuffbackport/`.
5. See-through textures: add `"render_type": "minecraft:cutout"` to the block model JSON
   (Forge/NeoForge) **and** the block to `CopperAndTuffBackportClient.cutoutBlocks()` (Fabric).
6. If it oxidizes, add its family to `util/ModOxidation.java`'s `FAMILIES` and make the
   unwaxed blocks implement `block/ModOxidizable`. That one table drives oxidation, axe
   scraping, wax removal and honeycomb waxing on every loader.
7. Recipes, loot table and tags: add them to the providers in `data/` and regenerate (below).

## Generated data

Recipes, recipe advancements, block loot tables and tags are **generated**, not hand-written.
The Fabric datagen providers live in `src/main/java/net/alternateearth/copperandtuffbackport/data/`:

| Provider | Produces |
| --- | --- |
| `ModRecipeProvider` | `recipes/` and their unlock advancements under `advancements/recipes/` |
| `ModBlockLootTableProvider` | `loot_tables/blocks/` |
| `ModBlockTagProvider` | block tags (mineable, needs-tool, walls, doors, …) |
| `ModItemTagProvider` | item tags (trim materials/templates, `c:copper_nuggets`, …) |

Each Minecraft version writes its own copy, because the JSON format changes between versions
(for example folder names and recipe result fields in 1.21):

```
versions/data/<mc>/src/main/generated/   output of runDatagen - committed, never edit by hand
versions/data/<mc>/src/main/resources/   hand-written data for that version (e.g. the bolt trim pattern)
```

Both folders are added to every loader's resources for that Minecraft version, so the Forge and
NeoForge jars ship the data that the Fabric target generated.

### Changing a recipe, loot table or tag

1. Edit the provider in `data/`.
2. Run datagen for each Minecraft version, one at a time:

   ```sh
   ./gradlew :1.20.1-fabric:runDatagen
   ./gradlew :1.20.3-fabric:runDatagen
   ./gradlew :1.21.1-fabric:runDatagen
   ```

3. Commit the provider change together with the regenerated files under `versions/data/`.

CI (`verify-datagen` in `.github/actions/build-mod/action.yml`) deletes each generated folder,
reruns datagen and fails if the result differs from what is committed, so a provider change
without regenerated files, or a hand edit to a generated file, will not merge.

Don't use `chiseledDatagen` to run every target at once: Emerald Isle Flora found that parallel
datagen runs can race each other's stale-file cleanup.

## Adding loot to vanilla loot tables

Add a line to `POOLS` in `util/ModLootSpawn.java` (vanilla table ID → a pool supplier). The
Fabric (`LootTableEvents.MODIFY`), Forge and NeoForge (`LootTableLoadEvent`) hooks all read
that map. Only vanilla's own tables are changed, never ones a datapack replaced.

## Real-install testing (deployToPrism)

`runClient` is broken on some targets (see AGENTS.md's "Other gotchas") and a green build
proves little about registration, rendering or interactions. Test a real installed instance:

```bash
./gradlew :<target>:deployToPrism   # copy that target's jar into a matching Prism instance
./gradlew deployToPrism             # same, for every target that has a matching instance
```

The task looks for a Prism Launcher instance whose **folder name is exactly the target name**
(e.g. `1.21.1-neoforge`) under `prismInstancesDir`. Override the default path in
`build.gradle.kts` with `-PprismInstancesDir=...` or a line in your user
`~/.gradle/gradle.properties`. Targets without an instance are skipped. Launch the instance
yourself afterwards.

Worth checking for most changes: the blocks place, render and drop correctly; oxidation over
time; axe scraping and wax removal; honeycomb waxing (doors and trapdoors while sneaking);
creative-tab placement; and, for 1.21.1, that a world from 1.20.1 still has its blocks on
NeoForge.

## Releasing

1. Set `mod.version` in `gradle.properties`.
2. Add a `## [<version>] - <date>` section to `CHANGELOG.md`, written for players. It becomes
   the Modrinth changelog for every target and the GitHub release notes.
3. Push a `v<version>` tag. `.github/workflows/release-tag.yml` checks the tag against
   `mod.version` and the changelog, builds every target (with the datagen check), publishes
   each one to Modrinth with `./gradlew publishMods`, and creates a GitHub release with all
   the jars. It needs the `PUBLISH_MODRINTH_TOKEN` and `PUBLISH_GITHUB_TOKEN` secrets.

`publishMods` only configures Modrinth when `MODRINTH_TOKEN` and `MODRINTH_ID` are set, and
Stonecraft runs it as a dry run unless `DO_PUBLISH=false`, so running it locally with just the
token and ID set shows what would be uploaded without uploading it.

## References

- [Fabric convention tags](https://github.com/FabricMC/fabric/tree/9aeeb6cc9e07bd402755a1b0770897032848028c/fabric-convention-tags-v2/src/generated/resources/data/c/tags)
- [Block tags](<https://minecraft.wiki/w/Block_tag_(Java_Edition)>) and [item tags](<https://minecraft.wiki/w/Item_tag_(Java_Edition)>) on the Minecraft Wiki
- [NeoForge docs: tools and armor](https://docs.neoforged.net/docs/1.20.4/items/tools/)
- Vanilla's own versions of the backported content, for matching stats and recipes:
  [copper](https://minecraft.wiki/w/Copper), [tuff](https://minecraft.wiki/w/Tuff),
  [copper helmet](https://minecraft.wiki/w/Copper_Helmet) (and the other armor pieces),
  [copper pickaxe](https://minecraft.wiki/w/Copper_Pickaxe) (and the other tools),
  [copper horse armor](https://minecraft.wiki/w/Copper_Horse_Armor)

## Before opening a PR

- [ ] `./gradlew build` passes for **every** target, not just the one you worked on.
- [ ] All three `runDatagen` runs leave `git status` clean (or their changes are committed).
- [ ] You deployed and launched a real instance (`deployToPrism`) for the targets your change
      affects, and checked it in game.
- [ ] New content has translation keys, models/textures, loot table and tags, and is gated on
      the versions where vanilla already has it.
- [ ] Any version or loader condition near your change still means what you think for every
      target (AGENTS.md's raw-numeric comparison gotcha).
- [ ] README.md, AGENTS.md and this file still agree with each other after your change.
