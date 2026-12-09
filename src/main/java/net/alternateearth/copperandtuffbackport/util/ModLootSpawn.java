package net.alternateearth.copperandtuffbackport.util;

import net.alternateearth.copperandtuffbackport.registry.ModCopperItems;
import net.alternateearth.copperandtuffbackport.registry.ModTrimItems;
import net.minecraft.item.ItemConvertible;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.BinomialLootNumberProvider;
import net.minecraft.util.Identifier;
/*? if fabric {*/
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
/*?}*/
/*? if forge {*/
/*import net.alternateearth.copperandtuffbackport.CopperAndTuffBackport;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.LootTableLoadEvent;
*/
/*?}*/

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Extra loot this mod adds to vanilla loot tables: one roll of the item at the given chance.
 * The table is shared; each loader adds the pools through its own loot-table hook.
 */
public class ModLootSpawn {
    private static final int TREASURE_AMOUNT = 1;

    private static final Map<String, Supplier<LootPool.Builder>> POOLS = Map.of(
            "minecraft:chests/simple_dungeon", () -> pool(ModCopperItems.COPPER_HORSE_ARMOR, .194F),
            "minecraft:chests/desert_pyramid", () -> pool(ModCopperItems.COPPER_HORSE_ARMOR, .17F),
            "minecraft:chests/end_city_treasure", () -> pool(ModCopperItems.COPPER_HORSE_ARMOR, .046F),
            "minecraft:chests/jungle_temple", () -> pool(ModCopperItems.COPPER_HORSE_ARMOR, .044F),
            "minecraft:chests/nether_bridge", () -> pool(ModCopperItems.COPPER_HORSE_ARMOR, .179F),
            "minecraft:chests/stronghold_corridor", () -> pool(ModCopperItems.COPPER_HORSE_ARMOR, .025F),
            "minecraft:chests/village/village_weaponsmith", () -> pool(ModCopperItems.COPPER_HORSE_ARMOR, .056F),
            "minecraft:entities/skeleton_horse", () -> pool(ModTrimItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE, .25F)
    );

    private static LootPool.Builder pool(ItemConvertible item, float chance) {
        return LootPool.builder()
                .with(ItemEntry.builder(item))
                .rolls(BinomialLootNumberProvider.create(TREASURE_AMOUNT, chance));
    }

    private static Optional<LootPool.Builder> poolFor(Identifier tableId) {
        return Optional.ofNullable(POOLS.get(tableId.toString())).map(Supplier::get);
    }

    public static void register() {
        /*? if fabric {*/
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            // We are only adding to the built-in loot tables, not custom ones.
            if (!source.isBuiltin()) return;
            poolFor(id).ifPresent(tableBuilder::pool);
        });
        /*?} else {*/
        /*// Forge fires this for vanilla's own tables, not for ones a datapack replaced. Forge pools
        // need a name unique within their table.
        MinecraftForge.EVENT_BUS.addListener((LootTableLoadEvent event) ->
                poolFor(event.getName()).ifPresent(pool -> event.getTable().addPool(
                        pool.name(CopperAndTuffBackport.MOD_ID + ":extra_loot").build())));*/
        /*?}*/
    }
}
