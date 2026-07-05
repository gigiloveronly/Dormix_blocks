package dormix.myblocks.client;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class DormixSBlocksTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public DormixSBlocksTagProvider(FabricPackOutput output, CompletableFuture registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    public static final TagKey<Block> LIMESTONE_WALL_TAG = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, "limestone_wall"));
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(BlockTags.WALLS)
                .add(ModBlocks.keyOfBlock("limestone_wall"))
                .add(ModBlocks.keyOfBlock("polished_limestone_wall"))
                .add(ModBlocks.keyOfBlock("limestone_bricks_wall"))
                .add(ModBlocks.keyOfBlock("mossy_limestone_bricks_wall"))
                .add(ModBlocks.keyOfBlock("wrought_iron_block_wall"));
        builder(BlockTags.STONE_ORE_REPLACEABLES)
                .add(ModBlocks.keyOfBlock("limestone"));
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
                .add(ModBlocks.keyOfBlock("wrought_iron_block_wall"));
    }
}
