# Contributing

The rest of this guide arrives with the Phase 4 docs work (see `docs/migration-plan.md`).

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
   ./gradlew :1.21.1-fabric:runDatagen
   ```

3. Commit the provider change together with the regenerated files under `versions/data/`.

CI (`verify-datagen` in `.github/actions/build-mod/action.yml`) deletes each generated folder,
reruns datagen and fails if the result differs from what is committed, so a provider change
without regenerated files, or a hand edit to a generated file, will not merge.

Don't use `chiseledDatagen` to run every target at once: Emerald Isle Flora found that parallel
datagen runs can race each other's stale-file cleanup.
