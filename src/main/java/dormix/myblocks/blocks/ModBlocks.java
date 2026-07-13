package dormix.myblocks.blocks;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.classes.blocks.ModLeavesBlock;
import dormix.myblocks.blocks.classes.blocks.ModSapling;
import dormix.myblocks.blocks.classes.blocks.ModShelfBlock;
import dormix.myblocks.blocks.classes.blocks.WroughtIronBars;
import dormix.myblocks.worldgen.DormixSBlocksWorldPlacedFeatures;
import dormix.myblocks.worldgen.trees.ModSaplingGen;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.Optional;
import java.util.function.Function;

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

    public static final Block LIMESTONE_TILES = register(
            "limestone_tiles",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.QUARTZ).sound(SoundType.TUFF),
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

    public static final Block CRACKED_LIMESTONE_BRICKS = register(
            "cracked_limestone_bricks",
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

    public static final Block MOSSY_POLISHED_LIMESTONE = register(
            "mossy_polished_limestone",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MOSSY_COBBLESTONE).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
            true
    );

    public static final Block CRACKED_MOSSY_LIMESTONE_BRICKS = register(
            "cracked_mossy_limestone_bricks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MOSSY_COBBLESTONE).mapColor(MapColor.QUARTZ).sound(SoundType.STONE),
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

    public static final Block WROUGHT_IRON_BAR = register(
            "wrought_iron_bar",
            WroughtIronBars::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BARS).mapColor(MapColor.COLOR_BLACK).sound(SoundType.IRON),
            true
    );

    public static final Block WROUGHT_IRON_GRATE = register(
            "wrought_iron_grate",
            WaterloggedTransparentBlock::new,
            BlockBehaviour.Properties.of().noOcclusion()
                    .requiresCorrectToolForDrops()
                    .isValidSpawn(Blocks::never)
                    .isRedstoneConductor(Blocks::never)
                    .isSuffocating(Blocks::never)
                    .isViewBlocking(Blocks::never)
                    .sound(SoundType.IRON)
                    .mapColor(MapColor.COLOR_BLACK),
            true
    );

    public static final Block WROUGHT_IRON_TRAPDOOR = register(
            "wrought_iron_trapdoor",
            p -> {return new TrapDoorBlock(ModTypes.WROUGHT_IRON, p);},
            BlockBehaviour.Properties.ofFullCopy(ModBlocks.WROUGHT_IRON_BLOCK).noOcclusion()
                    .requiresCorrectToolForDrops()
                    .isValidSpawn(Blocks::never)
                    .isRedstoneConductor(Blocks::never)
                    .isSuffocating(Blocks::never)
                    .isViewBlocking(Blocks::never),
            true
    );

    public static final Block WROUGHT_IRON_PRESSURE_PLATE = register(
            "wrought_iron_pressure_plate",
            p -> new PressurePlateBlock(ModTypes.WROUGHT_IRON, p),
            BlockBehaviour.Properties.ofFullCopy(ModBlocks.WROUGHT_IRON_BLOCK),
            true
    );

    public static final Block MAHOGANY_LOG = register(
            "mahogany_log",
            RotatedPillarBlock::new,
            logProperties(MapColor.TERRACOTTA_RED, MapColor.TERRACOTTA_LIGHT_BLUE, SoundType.WOOD),
            true

    );

    public static final Block STRIPPED_MAHOGANY_LOG = register(
            "stripped_mahogany_log",
            RotatedPillarBlock::new,
            logProperties(MapColor.TERRACOTTA_RED, MapColor.TERRACOTTA_RED, SoundType.WOOD),
            true

    );

    public static final Block MAHOGANY_WOOD = register(
            "mahogany_wood",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WOOD).mapColor(MapColor.TERRACOTTA_RED),
            true

    );

    public static final Block STRIPPED_MAHOGANY_WOOD = register(
            "stripped_mahogany_wood",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WOOD).mapColor(MapColor.TERRACOTTA_RED),
            true

    );

    public static final Block MAHOGANY_PLANKS = register(
            "mahogany_planks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).mapColor(MapColor.TERRACOTTA_RED),
            true

    );

    public static final Block MAHOGANY_PLANK_SLAB = register(
            "mahogany_planks_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).mapColor(MapColor.TERRACOTTA_RED),
            true

    );

    public static final Block MAHOGANY_PLANK_FENCE = register(
            "mahogany_planks_fence",
            FenceBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).mapColor(MapColor.TERRACOTTA_RED),
            true

    );

    public static final Block MAHOGANY_PLANK_GATE = register(
            "mahogany_planks_gate",
            p -> new FenceGateBlock(ModTypes.MAHOGANY, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).mapColor(MapColor.TERRACOTTA_RED),
            true

    );

    public static final Block MAHOGANY_PLANK_BUTTON = register(
            "mahogany_planks_button",
            p -> new ButtonBlock(ModTypes.MAHOGANY.setType(), 30, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).mapColor(MapColor.TERRACOTTA_RED),
            true

    );

    public static final Block MAHOGANY_PLANK_PRESSURE_PLATE = register(
            "mahogany_planks_pressure_plate",
            p -> new PressurePlateBlock(ModTypes.MAHOGANY.setType(), p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).mapColor(MapColor.TERRACOTTA_RED),
            true
    );

    public static final Block MAHOGANY_PLANK_STAIR = registerStair(
            "mahogany_planks_stair",
            MAHOGANY_PLANKS,
            true
    );

    public static final Block MAHOGANY_PLANK_TRAPDOOR = register(
            "mahogany_planks_trapdoor",
            p -> {return new TrapDoorBlock(ModTypes.MAHOGANY.setType(), p);},
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_TRAPDOOR).mapColor(MapColor.TERRACOTTA_RED),
            true
    );

    public static final Block MAHOGANY_PLANK_DOOR = register(
            "mahogany_planks_door",
            p -> {return new DoorBlock(ModTypes.MAHOGANY.setType(), p);},
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_DOOR).mapColor(MapColor.TERRACOTTA_RED),
            true
    );

    public static final Block MAHOGANY_PLANK_SHELF = register(
            "mahogany_planks_shelf",
            ModShelfBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SHELF).mapColor(MapColor.TERRACOTTA_RED),
            true
    );

    public static final Block MAHOGANY_LEAVES = register(
            "mahogany_leaves",
            properties -> {return new ModLeavesBlock(0.01f, properties);},
            BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_LEAVES),
            true
    );
    public static final Block MAHOGANY_SAPLING = register(
            "mahogany_sapling",
            properties -> new ModSapling(ModSaplingGen.MAHOGANY, properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_SAPLING),
            true
    );

    public static final Block MAHOGANY_SAPLING_POTTED = register(
            "mahogany_sapling_potted",
            properties -> new FlowerPotBlock(MAHOGANY_SAPLING, properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ACACIA_SAPLING),
            true
    );

    public static final Block MAHOGANY_PLANK_SIGN = register(
            "mahogany_planks_sign",
            properties -> {return new StandingSignBlock(ModTypes.MAHOGANY, properties);},
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SIGN).mapColor(MapColor.TERRACOTTA_RED),
            true
    );

    public static final Block MAHOGANY_PLANK_HANGING_SIGN = register(
            "mahogany_planks_hanging_sign",
            properties -> {return new CeilingHangingSignBlock(ModTypes.MAHOGANY, properties); },
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_HANGING_SIGN).mapColor(MapColor.TERRACOTTA_RED),
            true
    );

    public static final Block MAHOGANY_PLANK_WALL_SIGN = register(
            "mahogany_planks_wall_sign",
            properties -> {return new WallSignBlock(ModTypes.MAHOGANY, properties);},
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_WALL_SIGN).mapColor(MapColor.TERRACOTTA_RED),
            true
    );

    public static final Block MAHOGANY_PLANK_WALL_HANGING_SIGN = register(
            "mahogany_planks_wall_hanging_sign",
            properties -> {return new WallHangingSignBlock(ModTypes.MAHOGANY, properties);},
            BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_WALL_HANGING_SIGN).mapColor(MapColor.TERRACOTTA_RED),
            true
    );

    public static final Block GENERIC_MAHOGANY_SIGN = MAHOGANY_PLANK_SIGN;


    private static void AddCreativeBlocks(Block[] MyBlock, ResourceKey<CreativeModeTab> PlaceforTab) {
            CreativeModeTabEvents.modifyOutputEvent(PlaceforTab).register((creativeTab) -> {
                for (Block block : MyBlock) {
                    creativeTab.accept(block.asItem());
                }
            });
    }
    private static BlockBehaviour.Properties logProperties(final MapColor topColor, final MapColor sideColor, final SoundType soundType) {
        return BlockBehaviour.Properties.of()
                .mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? topColor : sideColor)
                .instrument(NoteBlockInstrument.BASS)
                .strength(2.0F)
                .sound(soundType)
                .ignitedByLava();
    }

    public static void initialize() {
        InsertFlammable(
                MAHOGANY_PLANK_SLAB,
                MAHOGANY_PLANK_BUTTON,
                MAHOGANY_PLANK_PRESSURE_PLATE,
                MAHOGANY_PLANK_GATE,
                MAHOGANY_PLANK_SHELF,
                MAHOGANY_WOOD,
                STRIPPED_MAHOGANY_WOOD,
                MAHOGANY_LOG,
                MAHOGANY_PLANKS,
                STRIPPED_MAHOGANY_LOG,
                MAHOGANY_PLANK_FENCE,
                MAHOGANY_PLANK_STAIR,
                MAHOGANY_PLANK_DOOR,
                MAHOGANY_PLANK_TRAPDOOR,
                MAHOGANY_PLANK_SHELF,
                MAHOGANY_PLANK_SIGN,
                MAHOGANY_LEAVES,
                MAHOGANY_PLANK_WALL_SIGN,
                MAHOGANY_PLANK_WALL_HANGING_SIGN
        );
        StrippableBlockRegistry.register(MAHOGANY_LOG, STRIPPED_MAHOGANY_LOG);
        StrippableBlockRegistry.register(MAHOGANY_WOOD, STRIPPED_MAHOGANY_WOOD);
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
                ModBlocks.LIMESTONE_TILES,
                ModBlocks.CRACKED_LIMESTONE_BRICKS,
                ModBlocks.MOSSY_LIMESTONE_BRICKS,
                ModBlocks.MOSSY_LIMESTONE_BRICKS_WALL,
                ModBlocks.MOSSY_LIMESTONE_BRICKS_SLAB,
                ModBlocks.MOSSY_LIMESTONE_BRICKS_STAIR,
                ModBlocks.MOSSY_POLISHED_LIMESTONE_PILLAR,
                ModBlocks.MOSSY_POLISHED_LIMESTONE,
                ModBlocks.CRACKED_MOSSY_LIMESTONE_BRICKS,
                ModBlocks.WROUGHT_IRON_BLOCK,
                ModBlocks.WROUGHT_IRON_BLOCK_SLAB,
                ModBlocks.WROUGHT_IRON_BLOCK_STAIR,
                ModBlocks.WROUGHT_IRON_BLOCK_WALL,
                ModBlocks.WROUGHT_IRON_BAR,
                ModBlocks.WROUGHT_IRON_GRATE,
                ModBlocks.MAHOGANY_PLANKS,
                ModBlocks.STRIPPED_MAHOGANY_LOG,
                ModBlocks.MAHOGANY_PLANK_SLAB,
                ModBlocks.MAHOGANY_PLANK_STAIR,
                ModBlocks.MAHOGANY_PLANK_FENCE,
                ModBlocks.MAHOGANY_PLANK_GATE,
                ModBlocks.MAHOGANY_PLANK_TRAPDOOR,
                ModBlocks.MAHOGANY_PLANK_DOOR,
                ModBlocks.WROUGHT_IRON_TRAPDOOR,
                ModBlocks.MAHOGANY_PLANK_SHELF,
                ModBlocks.STRIPPED_MAHOGANY_WOOD
        }, CreativeModeTabs.BUILDING_BLOCKS);
        AddCreativeBlocks(new Block[]{
                ModBlocks.LIMESTONE,
                ModBlocks.MAHOGANY_LOG,
                ModBlocks.MAHOGANY_WOOD,
                ModBlocks.MAHOGANY_LEAVES,
                ModBlocks.MAHOGANY_SAPLING
        }, CreativeModeTabs.NATURAL_BLOCKS);
        AddCreativeBlocks(new Block[]{
                ModBlocks.MAHOGANY_PLANK_BUTTON,
                ModBlocks.MAHOGANY_PLANK_PRESSURE_PLATE,
                ModBlocks.WROUGHT_IRON_PRESSURE_PLATE
        }, CreativeModeTabs.REDSTONE_BLOCKS);
    }

    private static void InsertFlammable(Block... blocks) {
        for (Block block : blocks) {
            FlammableBlockRegistry.getDefaultInstance().add(block, 5, 5);
        }
    }
}
