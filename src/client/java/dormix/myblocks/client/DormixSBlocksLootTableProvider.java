package dormix.myblocks.client;


import dormix.myblocks.blocks.ModBlockEntities;
import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModFamilies;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.fabricmc.fabric.impl.datagen.loot.ConditionBlockLootSubProvider;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;

import java.util.concurrent.CompletableFuture;
public class DormixSBlocksLootTableProvider extends FabricBlockLootSubProvider {
    public DormixSBlocksLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    public void setDrop(BlockFamily blockFamilies) {
        blockFamilies.getVariants()
                .forEach((variant, block) -> {
                    if (!(variant == BlockFamily.Variant.DOOR)) {
                        dropSelf(block);
                    }
                });
        dropSelf(blockFamilies.getBaseBlock());
    }
    @Override
    public void generate() {

        setDrop(ModFamilies.MAHOGANY_WOOD);
        setDrop(ModFamilies.MOSSY_LIMESTONE_BRICKS);
        setDrop(ModFamilies.LIMESTONE);
        setDrop(ModFamilies.WROUGHT_IRON);
        setDrop(ModFamilies.POLISHED_LIMESTONE);

        add(ModBlocks.MAHOGANY_PLANK_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.MAHOGANY_PLANK_SHELF);
        dropSelf(ModBlocks.MOSSY_POLISHED_LIMESTONE_PILLAR);
        dropSelf(ModBlocks.LIMESTONE_TILES);
        dropSelf(ModBlocks.MOSSY_POLISHED_LIMESTONE);
        dropSelf(ModBlocks.STRIPPED_MAHOGANY_LOG);
        dropSelf(ModBlocks.MAHOGANY_LOG);
        dropSelf(ModBlocks.MAHOGANY_WOOD);
        dropSelf(ModBlocks.STRIPPED_MAHOGANY_WOOD);
        dropSelf(ModBlocks.WROUGHT_IRON_BAR);
        dropSelf(ModBlocks.WROUGHT_IRON_GRATE);
        createPotFlowerItemTable(ModBlocks.MAHOGANY_SAPLING_POTTED);
        createLeavesDrops(ModBlocks.MAHOGANY_LEAVES, ModBlocks.MAHOGANY_SAPLING, 0.1f);
    }
}
