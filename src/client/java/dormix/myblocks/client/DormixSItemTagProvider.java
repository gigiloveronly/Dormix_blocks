package dormix.myblocks.client;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class DormixSItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public DormixSItemTagProvider(FabricPackOutput output, CompletableFuture registryLookupFuture) {
        super(output, registryLookupFuture);
    }
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(ItemTags.METAL_NUGGETS)
                .add(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, "wrought_iron_nugget")));
    }
}
