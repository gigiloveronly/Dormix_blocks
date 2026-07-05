package dormix.myblocks.client;


import dormix.myblocks.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;
public class DormixSBlocksLootTableProvider extends FabricBlockLootSubProvider {
    public DormixSBlocksLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.LIMESTONE);
        dropSelf(ModBlocks.POLISHED_LIMESTONE);
        dropSelf(ModBlocks.LIMESTONE_SLAB);
        dropSelf(ModBlocks.LIMESTONE_STAIR);
        dropSelf(ModBlocks.LIMESTONE_WALL);
    }
}
