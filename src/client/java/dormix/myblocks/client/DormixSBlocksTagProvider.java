package dormix.myblocks.client;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class DormixSBlocksTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public DormixSBlocksTagProvider(FabricPackOutput output, CompletableFuture registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(BlockTags.BARS)
                .add(ModBlocks.keyOfBlock("wrought_iron_bar"));
        builder(BlockTags.BUTTONS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_button"));
        builder(BlockTags.WOODEN_DOORS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_door"));
        builder(BlockTags.DOORS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_door"));
        builder(BlockTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_trapdoor"));
        builder(BlockTags.WOODEN_SHELVES)
                .add(ModBlocks.keyOfBlock("mahogany_planks_shelf"));
        builder(BlockTags.LOGS)
                .add(ModBlocks.keyOfBlock("mahogany_log"));
        builder(BlockTags.PLANKS)
                .add(ModBlocks.keyOfBlock("mahogany_planks"));
        builder(BlockTags.TRAPDOORS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_trapdoor"));
        builder(BlockTags.FENCE_GATES)
                .add(ModBlocks.keyOfBlock("mahogany_planks_gate"));
        builder(BlockTags.LEAVES)
                .add(ModBlocks.keyOfBlock("mahogany_leaves"));
        builder(BlockTags.SIGNS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_sign"))
                .add(ModBlocks.keyOfBlock("mahogany_planks_wall_sign"));
        builder(BlockTags.ALL_HANGING_SIGNS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_hanging_sign"))
                .add(ModBlocks.keyOfBlock("mahogany_planks_wall_hanging_sign"));
        builder(BlockTags.CEILING_HANGING_SIGNS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_hanging_sign"));
        builder(BlockTags.WALL_HANGING_SIGNS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_wall_hanging_sign"));
        builder(BlockTags.STANDING_SIGNS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_sign"));
        builder(BlockTags.WALL_SIGNS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_wall_sign"));
        builder(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_button"));
        builder(BlockTags.PRESSURE_PLATES)
                .add(ModBlocks.keyOfBlock("mahogany_planks_pressure_plate"));
        builder(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.keyOfBlock("mahogany_planks_pressure_plate"));
        builder(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.keyOfBlock("mahogany_planks_fence"));
        builder(BlockTags.FENCES)
                .add(ModBlocks.keyOfBlock("mahogany_planks_fence"));
        builder(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_slab"));
        builder(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.keyOfBlock("mahogany_planks_stair"));
        builder(BlockTags.LOGS)
                .add(ModBlocks.keyOfBlock("mahogany_log"));
        builder(BlockTags.WALLS)
                .add(ModBlocks.keyOfBlock("limestone_wall"))
                .add(ModBlocks.keyOfBlock("polished_limestone_wall"))
                .add(ModBlocks.keyOfBlock("limestone_bricks_wall"))
                .add(ModBlocks.keyOfBlock("mossy_limestone_bricks_wall"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block_wall"));
        builder(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.keyOfBlock("wrought_iron_block"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block_stair"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block_slab"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block_wall"));
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.keyOfBlock("limestone_wall"))
                .add(ModBlocks.keyOfBlock("limestone"))
                .add(ModBlocks.keyOfBlock("limestone_stair"))
                .add(ModBlocks.keyOfBlock("limestone_slab"))
                .add(ModBlocks.keyOfBlock("polished_limestone"))
                .add(ModBlocks.keyOfBlock("polished_limestone_slab"))
                .add(ModBlocks.keyOfBlock("polished_limestone_stair"))
                .add(ModBlocks.keyOfBlock("polished_limestone_wall"))
                .add(ModBlocks.keyOfBlock("polished_limestone_pillar"))
                .add(ModBlocks.keyOfBlock("limestone_bricks"))
                .add(ModBlocks.keyOfBlock("limestone_bricks_slab"))
                .add(ModBlocks.keyOfBlock("limestone_bricks_wall"))
                .add(ModBlocks.keyOfBlock("limestone_bricks_slab"))
                .add(ModBlocks.keyOfBlock("mossy_limestone_bricks"))
                .add(ModBlocks.keyOfBlock("mossy_limestone_bricks_slab"))
                .add(ModBlocks.keyOfBlock("mossy_limestone_bricks_wall"))
                .add(ModBlocks.keyOfBlock("mossy_limestone_bricks_slab"))
                .add(ModBlocks.keyOfBlock("mossy_polished_limestone_pillar"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block_stair"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block_slab"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block_wall"))
                .add(createResoureKey(ModBlocks.WROUGHT_IRON_GRATE))
                .add(createResoureKey(ModBlocks.WROUGHT_IRON_BAR))
                .add(createResoureKey(ModBlocks.WROUGHT_IRON_PRESSURE_PLATE))
                .add(createResoureKey(ModBlocks.WROUGHT_IRON_TRAPDOOR));
    }
    public static ResourceKey<Block> createResoureKey(Block block) {
        return ResourceKey.create(Registries.BLOCK, BuiltInRegistries.BLOCK.getKey(block));
    }
}
