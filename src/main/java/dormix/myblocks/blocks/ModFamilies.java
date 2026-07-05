package dormix.myblocks.blocks;

import com.google.common.collect.Maps;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.stream.Stream;

public class ModFamilies {
    private static final Map<Block, BlockFamily> MAP = Maps.newHashMap();

    public static final BlockFamily LIMESTONE = new BlockFamily.Builder(ModBlocks.LIMESTONE)
            .stairs(ModBlocks.LIMESTONE_STAIR)
            .slab(ModBlocks.LIMESTONE_SLAB)
            .wall(ModBlocks.LIMESTONE_WALL)
            // .bricks(ModBlocks.LIMESTONE_BRICKS).dontGenerateModel()
            // .polished(ModBlocks.POLISHED_LIMESTONE).dontGenerateModel()
            .generateStonecutterRecipe()
            .getFamily();

    public static final BlockFamily LIMESTONE_STONECUTTER = new BlockFamily.Builder(ModBlocks.LIMESTONE)
            .stairs(ModBlocks.LIMESTONE_STAIR)
            .slab(ModBlocks.LIMESTONE_SLAB)
            .wall(ModBlocks.LIMESTONE_WALL)
            .bricks(ModBlocks.LIMESTONE_BRICKS).dontGenerateModel()
            .polished(ModBlocks.POLISHED_LIMESTONE).dontGenerateModel()
            .generateStonecutterRecipe()
            .getFamily();

    public static final BlockFamily POLISHED_LIMESTONE = new BlockFamily.Builder(ModBlocks.POLISHED_LIMESTONE)
            .stairs(ModBlocks.POLISHED_LIMESTONE_STAIR)
            .slab(ModBlocks.POLISHED_LIMESTONE_SLAB)
            .wall(ModBlocks.POLISHED_LIMESTONE_WALL)
            .pillar(ModBlocks.POLISHED_LIMESTONE_PILLAR)
            .generateStonecutterRecipe()
            .getFamily();

    public static final BlockFamily LIMESTONE_BRICKS = new BlockFamily.Builder(ModBlocks.LIMESTONE_BRICKS)
            .stairs(ModBlocks.LIMESTONE_BRICKS_STAIR)
            .slab(ModBlocks.LIMESTONE_BRICKS_SLAB)
            .wall(ModBlocks.LIMESTONE_BRICKS_WALL)
            .generateStonecutterRecipe()
            .getFamily();

    public static final BlockFamily MOSSY_LIMESTONE_BRICKS = new BlockFamily.Builder(ModBlocks.MOSSY_LIMESTONE_BRICKS)
            .stairs(ModBlocks.MOSSY_LIMESTONE_BRICKS_STAIR)
            .slab(ModBlocks.MOSSY_LIMESTONE_BRICKS_SLAB)
            .wall(ModBlocks.MOSSY_LIMESTONE_BRICKS_WALL)
            .generateStonecutterRecipe()
            .getFamily();

    public static final BlockFamily WROUGHT_IRON = new BlockFamily.Builder(ModBlocks.WROUGHT_IRON_BLOCK)
            .stairs(ModBlocks.WROUGHT_IRON_BLOCK_STAIR)
            .slab(ModBlocks.WROUGHT_IRON_BLOCK_SLAB)
            .wall(ModBlocks.WROUGHT_IRON_BLOCK_WALL)
            .getFamily();

    public static Stream<BlockFamily> getAllFamilies() {
        return MAP.values().stream();
    }
}
