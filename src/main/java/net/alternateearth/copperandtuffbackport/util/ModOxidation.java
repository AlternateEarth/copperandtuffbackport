package net.alternateearth.copperandtuffbackport.util;

import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.alternateearth.copperandtuffbackport.registry.ModCopperBlocks;
import net.minecraft.block.Block;
/*? if fabric {*/
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
/*?}*/
/*? if forge {*/
/*import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;
import net.minecraft.world.event.GameEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
*/
/*?}*/

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Which of this mod's copper blocks oxidize into which, and which are the waxed versions of which.
 * This is the single source of truth for both loaders:
 * <ul>
 *   <li>The blocks' own random-tick oxidation reads it directly (see {@code ModOxidizable}).</li>
 *   <li>Fabric: every pair is also handed to Fabric API's {@code OxidizableBlocksRegistry}, which
 *       makes vanilla's axe scraping, honeycomb waxing and lightning un-oxidizing handle them.</li>
 *   <li>Forge has no equivalent registry, so axe scraping/wax-off go through
 *       {@code BlockToolModificationEvent} and honeycomb waxing through {@code RightClickBlock}.</li>
 * </ul>
 */
public final class ModOxidation {

    /** One block family: its four oxidation stages and their waxed twins, both ordered unaffected to oxidized. */
    private record Family(Block[] stages, Block[] waxed) {
    }

    private static final Supplier<List<Family>> FAMILIES = Suppliers.memoize(() -> List.of(
                family(ModCopperBlocks.CHISELED_COPPER, ModCopperBlocks.EXPOSED_CHISELED_COPPER, ModCopperBlocks.WEATHERED_CHISELED_COPPER, ModCopperBlocks.OXIDIZED_CHISELED_COPPER, ModCopperBlocks.WAXED_CHISELED_COPPER, ModCopperBlocks.WAXED_EXPOSED_CHISELED_COPPER, ModCopperBlocks.WAXED_WEATHERED_CHISELED_COPPER, ModCopperBlocks.WAXED_OXIDIZED_CHISELED_COPPER),
                family(ModCopperBlocks.COPPER_DOOR, ModCopperBlocks.EXPOSED_COPPER_DOOR, ModCopperBlocks.WEATHERED_COPPER_DOOR, ModCopperBlocks.OXIDIZED_COPPER_DOOR, ModCopperBlocks.WAXED_COPPER_DOOR, ModCopperBlocks.WAXED_EXPOSED_COPPER_DOOR, ModCopperBlocks.WAXED_WEATHERED_COPPER_DOOR, ModCopperBlocks.WAXED_OXIDIZED_COPPER_DOOR),
                family(ModCopperBlocks.COPPER_TRAPDOOR, ModCopperBlocks.EXPOSED_COPPER_TRAPDOOR, ModCopperBlocks.WEATHERED_COPPER_TRAPDOOR, ModCopperBlocks.OXIDIZED_COPPER_TRAPDOOR, ModCopperBlocks.WAXED_COPPER_TRAPDOOR, ModCopperBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR, ModCopperBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR, ModCopperBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR),
                family(ModCopperBlocks.COPPER_GRATE, ModCopperBlocks.EXPOSED_COPPER_GRATE, ModCopperBlocks.WEATHERED_COPPER_GRATE, ModCopperBlocks.OXIDIZED_COPPER_GRATE, ModCopperBlocks.WAXED_COPPER_GRATE, ModCopperBlocks.WAXED_EXPOSED_COPPER_GRATE, ModCopperBlocks.WAXED_WEATHERED_COPPER_GRATE, ModCopperBlocks.WAXED_OXIDIZED_COPPER_GRATE),
                family(ModCopperBlocks.COPPER_BULB, ModCopperBlocks.EXPOSED_COPPER_BULB, ModCopperBlocks.WEATHERED_COPPER_BULB, ModCopperBlocks.OXIDIZED_COPPER_BULB, ModCopperBlocks.WAXED_COPPER_BULB, ModCopperBlocks.WAXED_EXPOSED_COPPER_BULB, ModCopperBlocks.WAXED_WEATHERED_COPPER_BULB, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BULB),
                family(ModCopperBlocks.COPPER_LANTERN, ModCopperBlocks.EXPOSED_COPPER_LANTERN, ModCopperBlocks.WEATHERED_COPPER_LANTERN, ModCopperBlocks.OXIDIZED_COPPER_LANTERN, ModCopperBlocks.WAXED_COPPER_LANTERN, ModCopperBlocks.WAXED_EXPOSED_COPPER_LANTERN, ModCopperBlocks.WAXED_WEATHERED_COPPER_LANTERN, ModCopperBlocks.WAXED_OXIDIZED_COPPER_LANTERN),
                family(ModCopperBlocks.COPPER_CHAIN, ModCopperBlocks.EXPOSED_COPPER_CHAIN, ModCopperBlocks.WEATHERED_COPPER_CHAIN, ModCopperBlocks.OXIDIZED_COPPER_CHAIN, ModCopperBlocks.WAXED_COPPER_CHAIN, ModCopperBlocks.WAXED_EXPOSED_COPPER_CHAIN, ModCopperBlocks.WAXED_WEATHERED_COPPER_CHAIN, ModCopperBlocks.WAXED_OXIDIZED_COPPER_CHAIN),
                family(ModCopperBlocks.COPPER_BARS, ModCopperBlocks.EXPOSED_COPPER_BARS, ModCopperBlocks.WEATHERED_COPPER_BARS, ModCopperBlocks.OXIDIZED_COPPER_BARS, ModCopperBlocks.WAXED_COPPER_BARS, ModCopperBlocks.WAXED_EXPOSED_COPPER_BARS, ModCopperBlocks.WAXED_WEATHERED_COPPER_BARS, ModCopperBlocks.WAXED_OXIDIZED_COPPER_BARS)
    ));

    private static final Supplier<BiMap<Block, Block>> OXIDATION_LEVEL_INCREASES = Suppliers.memoize(() -> {
        BiMap<Block, Block> map = HashBiMap.create();
        for (Family family : FAMILIES.get()) {
            for (int i = 0; i < family.stages().length - 1; i++) {
                map.put(family.stages()[i], family.stages()[i + 1]);
            }
        }
        return map;
    });

    private static final Supplier<BiMap<Block, Block>> UNWAXED_TO_WAXED = Suppliers.memoize(() -> {
        BiMap<Block, Block> map = HashBiMap.create();
        for (Family family : FAMILIES.get()) {
            for (int i = 0; i < family.stages().length; i++) {
                map.put(family.stages()[i], family.waxed()[i]);
            }
        }
        return map;
    });

    private ModOxidation() {
    }

    private static Family family(Block unaffected, Block exposed, Block weathered, Block oxidized,
                                 Block waxedUnaffected, Block waxedExposed, Block waxedWeathered, Block waxedOxidized) {
        return new Family(new Block[]{unaffected, exposed, weathered, oxidized},
                new Block[]{waxedUnaffected, waxedExposed, waxedWeathered, waxedOxidized});
    }

    public static Optional<Block> getIncreasedOxidationBlock(Block block) {
        return Optional.ofNullable(OXIDATION_LEVEL_INCREASES.get().get(block));
    }

    public static Optional<Block> getDecreasedOxidationBlock(Block block) {
        return Optional.ofNullable(OXIDATION_LEVEL_INCREASES.get().inverse().get(block));
    }

    public static Optional<Block> getWaxedBlock(Block block) {
        return Optional.ofNullable(UNWAXED_TO_WAXED.get().get(block));
    }

    public static Optional<Block> getUnwaxedBlock(Block block) {
        return Optional.ofNullable(UNWAXED_TO_WAXED.get().inverse().get(block));
    }

    public static void register() {
        /*? if fabric {*/
        OXIDATION_LEVEL_INCREASES.get().forEach(OxidizableBlocksRegistry::registerOxidizableBlockPair);
        UNWAXED_TO_WAXED.get().forEach(OxidizableBlocksRegistry::registerWaxableBlockPair);
        /*?} else {*/
        /*MinecraftForge.EVENT_BUS.addListener(ModOxidation::onToolModification);
        MinecraftForge.EVENT_BUS.addListener(ModOxidation::onRightClickBlock);*/
        /*?}*/
    }

    /*? if forge {*/
    /*// Axe scraping and wax removal. Forge's AxeItem asks for these through the event, then plays
    // the matching sound and particles itself.
    private static void onToolModification(BlockEvent.BlockToolModificationEvent event) {
        BlockState state = event.getState();
        Optional<Block> result = Optional.empty();
        if (event.getToolAction() == ToolActions.AXE_SCRAPE) {
            result = getDecreasedOxidationBlock(state.getBlock());
        } else if (event.getToolAction() == ToolActions.AXE_WAX_OFF) {
            result = getUnwaxedBlock(state.getBlock());
        }
        result.ifPresent(block -> event.setFinalState(block.getStateWithProperties(state)));
    }

    // Honeycomb waxing, mirroring vanilla HoneycombItem#useOnBlock. Vanilla's honeycomb only knows
    // vanilla's blocks, so this handles ours before the item is used.
    private static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        if (!stack.isOf(Items.HONEYCOMB)) return;

        World world = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = world.getBlockState(pos);
        PlayerEntity player = event.getEntity();

        // Doors and trapdoors open on right-click before any held item is used, so (as in vanilla)
        // they only get waxed while sneaking.
        if ((state.getBlock() instanceof DoorBlock || state.getBlock() instanceof TrapdoorBlock) && !player.shouldCancelInteraction()) {
            return;
        }

        Optional<Block> waxed = getWaxedBlock(state.getBlock());
        if (waxed.isEmpty()) return;

        BlockState waxedState = waxed.get().getStateWithProperties(state);
        if (player instanceof ServerPlayerEntity serverPlayer) {
            Criteria.ITEM_USED_ON_BLOCK.trigger(serverPlayer, pos, stack);
        }
        stack.decrement(1);
        world.setBlockState(pos, waxedState, 11);
        world.emitGameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(player, waxedState));
        world.syncWorldEvent(player, WorldEvents.BLOCK_WAXED, pos, 0);

        event.setCancellationResult(ActionResult.success(world.isClient));
        event.setCanceled(true);
    }*/
    /*?}*/
}
