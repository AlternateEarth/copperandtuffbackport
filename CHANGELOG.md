# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
Each version's section below is meant to be published as that version's changelog on
Modrinth — write entries with players in mind, not as a commit log.

## [1.4.0] - Unreleased

### Added

- **Forge 1.20.1 support.** Everything in the mod (blocks, oxidation and waxing, tools,
  armor, loot, creative tabs) now works on Forge as well as Fabric.
- **Minecraft 1.20.3 and 1.20.4 support (Fabric)**, with everything the 1.20.1 version has,
  now released together with the other versions. The 1.20.1 Fabric version also works on
  1.20.2.
- **Minecraft 1.21.1 support, on Fabric and NeoForge.** 1.21 already has chiseled copper,
  copper grates, bulbs, doors and trapdoors, tuff variants and the bolt armor trim, so on
  1.21.1 the mod adds only the Copper Age content: copper lanterns, chains and bars, the
  copper torch, nuggets, tools, armor and horse armor.
- Smelting copper gear into nuggets, and crafting nuggets back into an ingot, now unlock in
  the recipe book like every other recipe.
- Copper blocks can now be used to build a beacon base, and copper ingots can be used to
  power a beacon.

### Upgrading a world from 1.20.1 to 1.21.1

- On NeoForge, this mod's chiseled copper, grates, bulbs, doors, trapdoors, tuff blocks and
  bolt template turn into the vanilla ones when a 1.20.1 world is opened on 1.21.1.
- On Fabric there is no way to do that, so those blocks and items disappear from the world.
- Either way, armor trimmed with this mod's bolt trim loses the trim.
- Back up your world before upgrading.

### Fixed

- Several recipes (chiseled copper, copper grates, chiseled tuff, the copper horse armor,
  and some waxed copper blocks) now unlock in the recipe book when they should.
