package dormix.myblocks.blocks;

import dormix.myblocks.DormixSBlocks;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;
import java.util.stream.Stream;

public class ModBlocks {
    private static Block register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties, boolean shouldRegisterItem) {
        // Create a registry key for the block
        ResourceKey<Block> blockKey = keyOfBlock(name);
        // Create the block instance
        Block block = blockFactory.apply(properties.setId(blockKey));

        // Sometimes, you may not want to register an item for the block.
        // Eg: if it's a technical block like `minecraft:moving_piston` or `minecraft:end_gateway`
        if (shouldRegisterItem) {
            // Items need to be registered with a different type of registry key, but the ID
            // can be the same.
            ResourceKey<Item> itemKey = keyOfItem(name);

            BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
            Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        }

        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static Block registerStair(String id, Block base, boolean ShouldRegister) {
        return register(
                id,
                p -> new StairBlock(base.defaultBlockState(), p),
                BlockBehaviour.Properties.ofFullCopy(base),
                ShouldRegister);
    }

    public static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, name));
    }

    public static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, name));
    }

    public static final Block LIMESTONE = register(
            "limestone",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ANDESITE).sound(SoundType.TUFF),
            true
    );
    public static final Block LIMESTONE_STAIR = registerStair(
            "limestone_stair",
            ModBlocks.LIMESTONE,
            true
    );

    public static final Block LIMESTONE_SLAB = register(
            "limestone_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ANDESITE_SLAB).mapColor(MapColor.QUARTZ).sound(SoundType.TUFF),
            true
    );
    public static final Block LIMESTONE_WALL = register(
            "limestone_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ANDESITE_WALL).mapColor(MapColor.QUARTZ).sound(SoundType.TUFF),
            true
    );


    public static final Block POLISHED_LIMESTONE = register(
            "polished_limestone",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block POLISHED_LIMESTONE_PILLAR = register(
            "polished_limestone_pillar",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block POLISHED_LIMESTONE_SLAB = register(
            "polished_limestone_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE_STAIRS).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block POLISHED_LIMESTONE_WALL = register(
            "polished_limestone_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block POLISHED_LIMESTONE_STAIR = registerStair(
            "polished_limestone_stair",
            ModBlocks.POLISHED_LIMESTONE,
            true
    );

    public static final Block LIMESTONE_BRICKS = register(
            "limestone_bricks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block LIMESTONE_BRICKS_STAIR = registerStair(
            "limestone_bricks_stair",
            ModBlocks.LIMESTONE_BRICKS,
            true
    );

    public static final Block LIMESTONE_BRICKS_SLAB = register(
            "limestone_bricks_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BRICK_SLAB).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block MOSSY_LIMESTONE_BRICKS = register(
            "mossy_limestone_bricks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MOSSY_COBBLESTONE).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block MOSSY_LIMESTONE_BRICKS_STAIR = registerStair(
            "mossy_limestone_bricks_stair",
            ModBlocks.LIMESTONE_BRICKS,
            true
    );

    public static final Block MOSSY_LIMESTONE_BRICKS_SLAB = register(
            "mossy_limestone_bricks_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MOSSY_COBBLESTONE_SLAB).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block MOSSY_POLISHED_LIMESTONE_PILLAR = register(
            "mossy_polished_limestone_pillar",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MOSSY_COBBLESTONE_WALL).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block MOSSY_LIMESTONE_BRICKS_WALL = register(
            "mossy_limestone_bricks_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MOSSY_COBBLESTONE_WALL).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block LIMESTONE_BRICKS_WALL = register(
            "limestone_bricks_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BRICK_WALL).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );


    public static final Block WROUGHT_IRON_BLOCK = register(
            "wrought_iron_block",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_BLACK).sound(SoundType.IRON),
            true
    );


    public static final Block WROUGHT_IRON_BLOCK_SLAB = register(
            "wrought_iron_block_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_BLACK).sound(SoundType.IRON),
            true
    );

    public static final Block WROUGHT_IRON_BLOCK_WALL = register(
            "wrought_iron_block_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_BLACK).sound(SoundType.IRON),
            true
    );

    public static final Block WROUGHT_IRON_BLOCK_STAIR = registerStair(
            "wrought_iron_block_stair",
            ModBlocks.WROUGHT_IRON_BLOCK,
            true
    );

    private static void AddCreativeBlocks(Block[] MyBlock, ResourceKey<CreativeModeTab> PlaceforTab) {
            CreativeModeTabEvents.modifyOutputEvent(PlaceforTab).register((creativeTab) -> {
                for (Block block : MyBlock) {
                    creativeTab.accept(block.asItem());
                }
            });
    }
    public static void initialize() {
        AddCreativeBlocks(new Block[]{
                ModBlocks.LIMESTONE_SLAB,
                ModBlocks.LIMESTONE_STAIR,
                ModBlocks.LIMESTONE_WALL,
                ModBlocks.POLISHED_LIMESTONE,
                ModBlocks.POLISHED_LIMESTONE_SLAB,
                ModBlocks.POLISHED_LIMESTONE_STAIR,
                ModBlocks.POLISHED_LIMESTONE_WALL,
                ModBlocks.POLISHED_LIMESTONE_PILLAR,
                ModBlocks.LIMESTONE_BRICKS,
                ModBlocks.LIMESTONE_BRICKS_SLAB,
                ModBlocks.LIMESTONE_BRICKS_WALL,
                ModBlocks.LIMESTONE_BRICKS_STAIR,
                ModBlocks.MOSSY_LIMESTONE_BRICKS,
                ModBlocks.MOSSY_LIMESTONE_BRICKS_WALL,
                ModBlocks.MOSSY_LIMESTONE_BRICKS_SLAB,
                ModBlocks.MOSSY_LIMESTONE_BRICKS_STAIR,
                ModBlocks.MOSSY_POLISHED_LIMESTONE_PILLAR,
                ModBlocks.WROUGHT_IRON_BLOCK,
                ModBlocks.WROUGHT_IRON_BLOCK_SLAB,
                ModBlocks.WROUGHT_IRON_BLOCK_STAIR,
                ModBlocks.WROUGHT_IRON_BLOCK_WALL
        }, CreativeModeTabs.BUILDING_BLOCKS);
        AddCreativeBlocks(new Block[]{
                ModBlocks.LIMESTONE,
        }, CreativeModeTabs.NATURAL_BLOCKS);
    }
}
