# Copper and Tuff Backport

## Summary

Backports the copper and tuff blocks from Minecraft 1.21 (Tricky Trials) and the copper gear from 1.21.9 (the Copper Age) to older versions of Minecraft.

| Minecraft | Loaders           | Content                                                   |
|-----------|-------------------|-----------------------------------------------------------|
| 1.20.1    | Fabric, Forge     | Everything below                                          |
| 1.20.2    | Fabric            | Everything below (the 1.20.1 Fabric jar)                  |
| 1.20.3, 1.20.4 | Fabric       | Everything below                                          |
| 1.21.1    | Fabric, NeoForge  | Copper Age content only (see [On 1.21.1](#on-1211))       |

On Fabric, [Fabric API](https://modrinth.com/mod/fabric-api) is required.

Original version created by [XanthianZ](https://github.com/xanthian), last updated August 2024.

## Features

### Items and blocks

| Block                             | Type     | Minecraft Tags | Recipe | Loot Table | Advancements | Tool Required | On 1.21.1 |
| --------------------------------- | -------- | -------------- | ------ | ---------- | ------------ | ------------- | --------- |
| Chiseled Copper                   | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Exposed Chiseled Copper           | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Weathered Chiseled Copper         | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Oxidized Chiseled Copper          | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Chiseled Copper             | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Exposed Chiseled Copper     | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Weathered Chiseled Copper   | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Oxidized Chiseled Copper    | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Copper Grate                      | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Exposed Copper Grate              | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Weathered Copper Grate            | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Oxidized Copper Grate             | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Copper Grate                | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Exposed Copper Grate        | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Weathered Copper Grate      | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Oxidized Copper Grate       | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Copper Bulb                       | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Exposed Copper Bulb               | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Weathered Copper Bulb             | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Oxidized Copper Bulb              | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Copper Bulb                 | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Exposed Copper Bulb         | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Weathered Copper Bulb       | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Oxidized Copper Bulb        | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Copper Door                       | Door     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Exposed Copper Door               | Door     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Weathered Copper Door             | Door     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Oxidized Copper Door              | Door     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Waxed Copper Door                 | Door     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Waxed Exposed Copper Door         | Door     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Waxed Weathered Copper Door       | Door     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Waxed Oxidized Copper Door        | Door     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Copper Trapdoor                   | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Exposed Copper Trapdoor           | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Weathered Copper Trapdoor         | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Oxidized Copper Trapdoor          | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Copper Trapdoor             | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Exposed Copper Trapdoor     | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Weathered Copper Trapdoor   | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Waxed Oxidized Copper Trapdoor    | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe | Vanilla   |
| Copper Lantern                    | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Exposed Copper Lantern            | Lantern  | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Weathered Copper Lantern          | Lantern  | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Oxidized Copper Lantern           | Lantern  | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Waxed Copper Lantern              | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Exposed Copper Lantern      | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Weathered Copper Lantern    | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Oxidized Copper Lantern     | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Copper Chain                      | Chain    | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Exposed Copper Chain              | Chain    | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Weathered Copper Chain            | Chain    | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Oxidized Copper Chain             | Chain    | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Waxed Copper Chain                | Chain    | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Exposed Copper Chain        | Chain    | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Weathered Copper Chain      | Chain    | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Oxidized Copper Chain       | Chain    | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Copper Bars                       | Bars     | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Exposed Copper Bars               | Bars     | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Weathered Copper Bars             | Bars     | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Oxidized Copper Bars              | Bars     | Y              | N/A    | Y          | N/A          | Pickaxe       | Y         |
| Waxed Copper Bars                 | Bars     | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Exposed Copper Bars         | Bars     | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Weathered Copper Bars       | Bars     | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Waxed Oxidized Copper Bars        | Bars     | Y              | Y      | Y          | Y            | Pickaxe       | Y         |
| Chiseled Tuff                     | Block    | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Chiseled Tuff Bricks              | Block    | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Polished Tuff                     | Block    | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Polished Tuff Slab                | Slab     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Polished Tuff Stairs              | Stair    | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Polished Tuff Wall                | Wall     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Tuff Slab                         | Slab     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Tuff Stairs                       | Stair    | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Tuff Wall                         | Wall     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Tuff Bricks                       | Block    | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Tuff Brick Slab                   | Slab     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Tuff Brick Stairs                 | Stair    | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Tuff Brick Wall                   | Wall     | Y              | Y      | Y          | Y            | Pickaxe       | Vanilla   |
| Copper Helmet                     | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Chestplate                 | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Leggings                   | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Boots                      | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Sword                      | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Shovel                     | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Pickaxe                    | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Axe                        | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Hoe                        | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Horse Armor                | Item     | N/A            | Y      | N/A        | Y            | N/A           | Y         |
| Copper Nugget                     | Item     | Y              | Y      | N/A        | Y            | N/A           | Y         |
| Copper Torch                      | Item     | Y              | Y      | Y          | Y            | N/A           | Y         |
| Bolt Armor Trim Smithing Template | Item     | Y              | Y      | N/A        | Y            | N/A           | Vanilla   |

### Notes

- **On 1.21.1**: "Vanilla" means Minecraft 1.21 already has it, so this mod doesn't add it there.
- **N/A** means the column doesn't apply, or the thing doesn't exist. Items have no loot table, and the exposed, weathered and oxidized stages of copper lanterns, chains and bars have no crafting recipe or advancement. Those stages are only reached by oxidation.
- **Waxed** blocks are made by combining the unwaxed block with honeycomb, or crafted from waxed copper blocks where a recipe exists.
- The **Bolt Armor Trim Smithing Template** is a smithing template for the bolt armor trim, which works on copper armor.

### On 1.21.1

Minecraft 1.21 already has chiseled copper, copper grates, bulbs, doors and trapdoors, the tuff variants and the bolt armor trim, so on 1.21.1 this mod only adds what vanilla gets later in 1.21.9: copper lanterns, chains and bars (every oxidation stage, waxed and unwaxed), the copper torch, copper nuggets, copper tools, copper armor and copper horse armor. Their recipes, loot and tags are the same as on 1.20.1, and the bolt template no longer drops from skeleton horses (vanilla has it in trial chambers).

**Upgrading a 1.20.1 world to 1.21.1:** on NeoForge, this mod's old chiseled copper, grate, bulb, door, trapdoor, tuff and bolt template IDs are mapped to the vanilla blocks and items, so they carry over. Fabric 1.21.1 has no way to map registry IDs, so on Fabric those blocks and items are lost when the world is opened. Copper armor with the bolt trim loses the trim either way. Back up the world first.

### Loot

Copper horse armor is added to these chest loot tables, one roll at the stated chance: simple dungeon 19.4%, desert pyramid 17%, nether bridge 17.9%, village weaponsmith 5.6%, end city treasure 4.6%, jungle temple 4.4%, stronghold corridor 2.5%. The bolt armor trim smithing template drops from skeleton horses at 25%.

## Dependencies

- **Fabric**: [Fabric API](https://modrinth.com/mod/fabric-api).
- **Forge / NeoForge**: nothing else.

## Contributing

See [docs/CONTRIBUTING.md](docs/CONTRIBUTING.md) for how to add content, regenerate data and
test, and [AGENTS.md](AGENTS.md) for how the code is organized and its conventions.

## Local Development

This mod is built with [Stonecraft](https://stonecraft.meza.gg) (Stonecutter + Architectury Loom), the same setup as Emerald Isle Flora, so more Minecraft versions and loaders can be built from this one codebase. Current targets: **1.20.1 Fabric** (also runs on 1.20.2), **1.20.1 Forge**, **1.20.3 Fabric** (also runs on 1.20.4), **1.21.1 Fabric** and **1.21.1 NeoForge** (`1.20.1-fabric`, `1.20.1-forge`, `1.20.3-fabric`, `1.21.1-fabric`, `1.21.1-neoforge`). Which extra Minecraft versions each jar claims is set in one table in `build.gradle.kts`. The source lives once under `src/`, with loader- and version-specific code in `/*? if fabric {*/ ... /*?}*/` and `/*? if <1.21 {*/ ... /*?}*/`-style Stonecutter blocks. Recipes, loot tables and tags are generated; see [docs/CONTRIBUTING.md](docs/CONTRIBUTING.md).

### Requirements

- **JDK 21** on `JAVA_HOME` to run Gradle (the 1.21.1 targets also compile with it).
- **JDK 17** installed as well: the 1.20.x targets compile against a Java 17 toolchain, which Gradle finds automatically in the usual install locations.
- No local Gradle install is needed; the wrapper downloads Gradle 9.6.1. On Linux, make it executable first: `chmod +x gradlew`.

### Building

```bash
./gradlew build                        # every target
./gradlew :1.20.1-fabric:build          # one target
./gradlew :1.20.1-fabric:runClient      # dev client for one target
./gradlew :1.20.1-fabric:deployToPrism  # copy the jar into a Prism instance named "1.20.1-fabric"
./gradlew :1.20.1-forge:deployToPrism   # same for Forge (its runClient crashes in Forge's own bootstrap, so test here)
./gradlew :1.20.3-fabric:deployToPrism  # 1.20.3 Fabric (the same jar covers 1.20.4)
./gradlew :1.21.1-neoforge:deployToPrism # 1.21.1 NeoForge
./gradlew :1.21.1-fabric:deployToPrism  # 1.21.1 Fabric (test in Prism; see Emerald Isle Flora's notes on its runClient)
```

Built jars land in `versions/<target>/build/libs/`. Edit only `src/` - everything under `versions/<target>/` is generated.

## Releasing

- Update `mod.version` in `gradle.properties`.
- Add a `## [<version>] - <date>` section to `CHANGELOG.md`, written for players.
- Tag the release commit `v<version>` and push the tag. The release workflow checks the tag
  matches `mod.version` and that the changelog has the section, publishes every target to
  Modrinth and creates the GitHub release. Details in [docs/CONTRIBUTING.md](docs/CONTRIBUTING.md#releasing).

## License

[MIT](LICENSE).

## Credits

Original mod by [XanthianZ](https://github.com/xanthian): [Discord](https://discord.com/invite/JMxYXtMz5r),
[GitHub](https://github.com/xanthian/copperandtuffbackport),
[original mod page](https://www.curseforge.com/minecraft/mc-mods/copper-and-tuff-backport).
XanthianZ, if you want to take this repository over, please get in touch.

## References

- [Copper Blocks and Items](https://minecraft.wiki/w/Copper)
- [Tuff Blocks](https://minecraft.wiki/w/Tuff)
