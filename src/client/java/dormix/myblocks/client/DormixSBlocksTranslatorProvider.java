package dormix.myblocks.client;

import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class DormixSBlocksTranslatorProvider extends FabricLanguageProvider {

    protected DormixSBlocksTranslatorProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Specifying en_us is optional, as it's the default language code
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModBlocks.LIMESTONE, "Limestone");
        translationBuilder.add(ModBlocks.LIMESTONE_STAIR, "Limestone Stair");
        translationBuilder.add(ModBlocks.LIMESTONE_SLAB, "Limestone Slab");
        translationBuilder.add(ModBlocks.LIMESTONE_WALL, "Limestone Wall");
        translationBuilder.add(ModBlocks.POLISHED_LIMESTONE, "Polished Limestone");
        translationBuilder.add(ModBlocks.POLISHED_LIMESTONE_STAIR, "Polished Limestone Stair");
        translationBuilder.add(ModBlocks.POLISHED_LIMESTONE_SLAB, "Polished Limestone Slab");
        translationBuilder.add(ModBlocks.POLISHED_LIMESTONE_WALL, "Polished Limestone Wall");
        translationBuilder.add(ModBlocks.LIMESTONE_BRICKS, "Limestone Bricks");
        translationBuilder.add(ModBlocks.LIMESTONE_BRICKS_SLAB, "Limestone Bricks Slab");
        translationBuilder.add(ModBlocks.LIMESTONE_BRICKS_WALL, "Limestone Bricks Wall");
        translationBuilder.add(ModBlocks.LIMESTONE_BRICKS_STAIR, "Limestone Bricks Stair");
        translationBuilder.add(ModBlocks.POLISHED_LIMESTONE_PILLAR, "Polished Limestone Pillar");
        translationBuilder.add(ModBlocks.MOSSY_LIMESTONE_BRICKS, "Mossy Limestone Bricks");
        translationBuilder.add(ModBlocks.MOSSY_LIMESTONE_BRICKS_SLAB, "Mossy Limestone Bricks Slab");
        translationBuilder.add(ModBlocks.MOSSY_LIMESTONE_BRICKS_WALL, "Mossy Limestone Bricks Wall");
        translationBuilder.add(ModBlocks.MOSSY_LIMESTONE_BRICKS_STAIR, "Mossy Limestone Bricks Stair");
        translationBuilder.add(ModBlocks.MOSSY_POLISHED_LIMESTONE_PILLAR, "Mossy Polished Limestone Pillar");
        translationBuilder.add(ModBlocks.CRACKED_MOSSY_LIMESTONE_BRICKS, "Cracked Mossy Limestone Bricks");
        translationBuilder.add(ModBlocks.CRACKED_LIMESTONE_BRICKS, "Cracked Limestone Bricks");
        translationBuilder.add(ModBlocks.LIMESTONE_TILES, "Limestone Tiles");
        translationBuilder.add(ModBlocks.MOSSY_POLISHED_LIMESTONE, "Mossy Polished Limestone");
        translationBuilder.add(ModBlocks.WROUGHT_IRON_BLOCK, "Wrought Iron Block");
        translationBuilder.add(ModBlocks.WROUGHT_IRON_BLOCK_STAIR, "Wrought Iron Stair");
        translationBuilder.add(ModBlocks.WROUGHT_IRON_BAR, "Wrought Iron Bars");
        translationBuilder.add(ModBlocks.WROUGHT_IRON_GRATE, "Wrought Iron Grate");
        translationBuilder.add(ModBlocks.WROUGHT_IRON_BLOCK_SLAB, "Wrought Iron Slab");
        translationBuilder.add(ModBlocks.WROUGHT_IRON_BLOCK_WALL, "Wrought Iron Wall");
        translationBuilder.add(ModItems.WROUGHT_IRON_INGOT, "Wrought Iron Ingot");
        translationBuilder.add(ModItems.WROUGHT_IRON_NUGGET, "Wrought Iron Nugget");
        translationBuilder.add(ModBlocks.WROUGHT_IRON_TRAPDOOR, "Wrought Iron Trapdoor");
        translationBuilder.add(ModBlocks.MAHOGANY_LOG, "Mahogany Log");
        translationBuilder.add(ModBlocks.STRIPPED_MAHOGANY_LOG, "Stripped Mahogany Log");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANKS, "Mahogany Planks");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_SLAB, "Mahogany Planks Slab");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_STAIR, "Mahogany Planks Stair");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_FENCE, "Mahogany Fence");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_TRAPDOOR, "Mahogany Trapdoor");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_DOOR, "Mahogany Door");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_SHELF, "Mahogany Shelf");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_PRESSURE_PLATE, "Mahogany Pressure Plate");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_BUTTON, "Mahogany Button");
        translationBuilder.add(ModBlocks.MAHOGANY_PLANK_GATE, "Mahogany Fence Gate");
        translationBuilder.add(ModBlocks.MAHOGANY_WOOD, "Mahogany Wood");
        translationBuilder.add(ModBlocks.STRIPPED_MAHOGANY_WOOD, "Stripped Mahogany Wood");
        translationBuilder.add(ModBlocks.MAHOGANY_SAPLING, "Mahogany Sapling");
        translationBuilder.add(ModItems.MAHOGANY_SIGN, "Mahogany Sign");
        translationBuilder.add(ModItems.MAHOGANY_HANGING_SIGN, "Mahogany Hanging Sign");
        translationBuilder.add(ModBlocks.WROUGHT_IRON_PRESSURE_PLATE, "Wrought Iron Pressure Plate");
    }
}
