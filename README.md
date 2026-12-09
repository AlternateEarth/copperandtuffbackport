# Copper and Tuff Backport

## Summary

Backports the copper and tuff blocks from Minecraft 1.21 (Tricky Trials) and the copper gear from 1.21.9 (the Copper Age) to older versions of Minecraft.

| Minecraft | Loaders           | Content                                                   |
|-----------|-------------------|-----------------------------------------------------------|
| 1.20.1    | Fabric, Forge     | Everything below                                          |
| 1.21.1    | Fabric, NeoForge  | Copper Age content only (see [On 1.21.1](#on-1211))       |

On Fabric, [Fabric API](https://modrinth.com/mod/fabric-api) is required.

Original version created by [XanthianZ](https://github.com/xanthian), last updated August 2024.

## Features

### Items and blocks

| Block                             | Type     | Minecraft Tags | Recipe | Loot Table | Advancements | Tool Required |
| --------------------------------- | -------- | -------------- | ------ | ---------- | ------------ | ------------- |
| Chiseled Copper                   | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Exposed Chiseled Copper           | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Weathered Chiseled Copper         | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Oxidized Chiseled Copper          | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Chiseled Copper             | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Exposed Chiseled Copper     | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Weathered Chiseled Copper   | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Oxidized Chiseled Copper    | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Copper Grate                      | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Exposed Copper Grate              | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Weathered Copper Grate            | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Oxidized Copper Grate             | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Copper Grate                | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Exposed Copper Grate        | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Weathered Copper Grate      | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Oxidized Copper Grate       | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Copper Bulb                       | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Exposed Copper Bulb               | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Weathered Copper Bulb             | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Oxidized Copper Bulb              | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Copper Bulb                 | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Exposed Copper Bulb         | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Weathered Copper Bulb       | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Oxidized Copper Bulb        | Block    | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Copper Door                       | Door     | Y              | Y      | Y          | Y            | Pickaxe       |
| Exposed Copper Door               | Door     | Y              | Y      | Y          | Y            | Pickaxe       |
| Weathered Copper Door             | Door     | Y              | Y      | Y          | Y            | Pickaxe       |
| Oxidized Copper Door              | Door     | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Copper Door                 | Door     | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Exposed Copper Door         | Door     | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Weathered Copper Door       | Door     | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Oxidized Copper Door        | Door     | Y              | Y      | Y          | Y            | Pickaxe       |
| Copper Trapdoor                   | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Exposed Copper Trapdoor           | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Weathered Copper Trapdoor         | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Oxidized Copper Trapdoor          | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Copper Trapdoor             | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Exposed Copper Trapdoor     | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Weathered Copper Trapdoor   | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Waxed Oxidized Copper Trapdoor    | Trapdoor | Y              | Y      | Y          | Y            | Stone Pickaxe |
| Copper Lantern                    | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       |
| Exposed Copper Lantern            | Lantern  | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Weathered Copper Lantern          | Lantern  | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Oxidized Copper Lantern           | Lantern  | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Waxed Copper Lantern              | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Exposed Copper Lantern      | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Weathered Copper Lantern    | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Oxidized Copper Lantern     | Lantern  | Y              | Y      | Y          | Y            | Pickaxe       |
| Copper Chain                      | Chain    | Y              | Y      | Y          | Y            | Pickaxe       |
| Exposed Copper Chain              | Chain    | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Weathered Copper Chain            | Chain    | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Oxidized Copper Chain             | Chain    | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Waxed Copper Chain                | Chain    | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Exposed Copper Chain        | Chain    | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Weathered Copper Chain      | Chain    | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Oxidized Copper Chain       | Chain    | Y              | Y      | Y          | Y            | Pickaxe       |
| Copper Bars                       | Bars     | Y              | Y      | Y          | Y            | Pickaxe       |
| Exposed Copper Bars               | Bars     | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Weathered Copper Bars             | Bars     | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Oxidized Copper Bars              | Bars     | Y              | N/A    | Y          | N/A          | Pickaxe       |
| Waxed Copper Bars                 | Bars     | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Exposed Copper Bars         | Bars     | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Weathered Copper Bars       | Bars     | Y              | Y      | Y          | Y            | Pickaxe       |
| Waxed Oxidized Copper Bars        | Bars     | Y              | Y      | Y          | Y            | Pickaxe       |
| Chiseled Tuff                     | Block    | Y              | Y      | Y          | Y            | Pickaxe       |
| Chiseled Tuff Bricks              | Block    | Y              | Y      | Y          | Y            | Pickaxe       |
| Polished Tuff                     | Block    | Y              | Y      | Y          | Y            | Pickaxe       |
| Polished Tuff Slab                | Slab     | Y              | Y      | Y          | Y            | Pickaxe       |
| Polished Tuff Stairs              | Stair    | Y              | Y      | Y          | Y            | Pickaxe       |
| Polished Tuff Wall                | Wall     | Y              | Y      | Y          | Y            | Pickaxe       |
| Tuff Slab                         | Slab     | Y              | Y      | Y          | Y            | Pickaxe       |
| Tuff Stairs                       | Stair    | Y              | Y      | Y          | Y            | Pickaxe       |
| Tuff Wall                         | Wall     | Y              | Y      | Y          | Y            | Pickaxe       |
| Tuff Bricks                       | Block    | Y              | Y      | Y          | Y            | Pickaxe       |
| Tuff Brick Slab                   | Slab     | Y              | Y      | Y          | Y            | Pickaxe       |
| Tuff Brick Stairs                 | Stair    | Y              | Y      | Y          | Y            | Pickaxe       |
| Tuff Brick Wall                   | Wall     | Y              | Y      | Y          | Y            | Pickaxe       |
| Copper Helmet                     | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Chestplate                 | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Leggings                   | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Boots                      | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Sword                      | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Shovel                     | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Pickaxe                    | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Axe                        | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Hoe                        | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Horse Armor                | Item     | N/A            | Y      | N/A        | Y            | N/A           |
| Copper Nugget                     | Item     | Y              | Y      | N/A        | Y            | N/A           |
| Copper Torch                      | Item     | Y              | Y      | Y          | Y            | N/A           |
| Bolt Armor Trim Smithing Template | Item     | Y              | Y      | N/A        | Y            | N/A           |

### Notes

- **N/A** means the column doesn't apply, or the thing doesn't exist. Items have no loot table, and the exposed, weathered and oxidized stages of copper lanterns, chains and bars have no crafting recipe or advancement. Those stages are only reached by oxidation.
- **Waxed** blocks are made by combining the unwaxed block with honeycomb, or crafted from waxed copper blocks where a recipe exists.
- The **Bolt Armor Trim Smithing Template** is a smithing template for the bolt armor trim, which works on copper armor.

### On 1.21.1

Minecraft 1.21 already has chiseled copper, copper grates, bulbs, doors and trapdoors, the tuff variants and the bolt armor trim, so on 1.21.1 this mod only adds what vanilla gets later in 1.21.9: copper lanterns, chains and bars (every oxidation stage, waxed and unwaxed), the copper torch, copper nuggets, copper tools, copper armor and copper horse armor. Their recipes, loot and tags are the same as on 1.20.1, and the bolt template no longer drops from skeleton horses (vanilla has it in trial chambers).

**Upgrading a 1.20.1 world to 1.21.1:** on NeoForge, this mod's old chiseled copper, grate, bulb, door, trapdoor, tuff and bolt template IDs are mapped to the vanilla blocks and items, so they carry over. Fabric 1.21.1 has no way to map registry IDs, so on Fabric those blocks and items are lost when the world is opened. Copper armor with the bolt trim loses the trim either way. Back up the world first.

### Loot

Copper horse armor is added to these chest loot tables, one roll at the stated chance: simple dungeon 19.4%, desert pyramid 17%, nether bridge 17.9%, village weaponsmith 5.6%, end city treasure 4.6%, jungle temple 4.4%, stronghold corridor 2.5%. The bolt armor trim smithing template drops from skeleton horses at 25%.

## References

- [Copper Blocks and Items](https://minecraft.wiki/w/Copper)
- [Tuff Blocks](https://minecraft.wiki/w/Tuff)

## XanthianZ's Links

- [Discord](https://discord.com/invite/JMxYXtMz5r)
- [GitHub](https://github.com/xanthian/copperandtuffbackport)
- [Original Mod](https://www.curseforge.com/minecraft/mc-mods/copper-and-tuff-backport)

## Notifications

XanthianZ if you want to take over this repository, please contact me.

## Local Development

This mod is built with [Stonecraft](https://stonecraft.meza.gg) (Stonecutter + Architectury Loom), the same setup as Emerald Isle Flora, so more Minecraft versions and loaders can be built from this one codebase. Current targets: **1.20.1 Fabric**, **1.20.1 Forge**, **1.21.1 Fabric** and **1.21.1 NeoForge** (`1.20.1-fabric`, `1.20.1-forge`, `1.21.1-fabric`, `1.21.1-neoforge`). The source lives once under `src/`, with loader- and version-specific code in `/*? if fabric {*/ ... /*?}*/` and `/*? if <1.21 {*/ ... /*?}*/`-style Stonecutter blocks. Recipes, loot tables and tags are generated; see [docs/CONTRIBUTING.md](docs/CONTRIBUTING.md).

### Requirements

- **JDK 21** on `JAVA_HOME` to run Gradle (the 1.21.1 targets also compile with it).
- **JDK 17** installed as well: the 1.20.1 targets compile against a Java 17 toolchain, which Gradle finds automatically in the usual install locations.
- No local Gradle install is needed; the wrapper downloads Gradle 9.6.1. On Linux, make it executable first: `chmod +x gradlew`.

### Building

```bash
./gradlew build                        # every target
./gradlew :1.20.1-fabric:build          # one target
./gradlew :1.20.1-fabric:runClient      # dev client for one target
./gradlew :1.20.1-fabric:deployToPrism  # copy the jar into a Prism instance named "1.20.1-fabric"
./gradlew :1.20.1-forge:deployToPrism   # same for Forge (its runClient crashes in Forge's own bootstrap, so test here)
./gradlew :1.21.1-neoforge:deployToPrism # 1.21.1 NeoForge
./gradlew :1.21.1-fabric:deployToPrism  # 1.21.1 Fabric (test in Prism; see Emerald Isle Flora's notes on its runClient)
```

Built jars land in `versions/<target>/build/libs/`. Edit only `src/` - everything under `versions/<target>/` is generated.

## Updating the mod

When an update is made to the mod, the following needs to be done to bump the version:

- Update `mod.version` in `gradle.properties`.
- Add a `## [<version>] - <date>` section to `CHANGELOG.md`, written for players.
- Tag the release commit `v<version>`. The tag must match `mod.version`, or the release workflow fails.
