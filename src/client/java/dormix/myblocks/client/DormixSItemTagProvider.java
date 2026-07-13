package dormix.myblocks.client;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class DormixSItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public DormixSItemTagProvider(FabricPackOutput output, CompletableFuture registryLookupFuture) {
        super(output, registryLookupFuture);
    }
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(ItemTags.METAL_NUGGETS)
                .add(createItemResoureKey(ModItems.WROUGHT_IRON_NUGGET));
        builder(ItemTags.PLANKS)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_PLANKS.asItem()));
        builder(ItemTags.WOODEN_DOORS)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_PLANK_DOOR.asItem()));
        builder(ItemTags.WOODEN_BUTTONS)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_PLANK_BUTTON.asItem()));
        builder(ItemTags.LOGS)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_LOG.asItem()));
        builder(ItemTags.WOODEN_FENCES)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_PLANK_FENCE.asItem()));
        builder(ItemTags.WOODEN_SLABS)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_PLANK_SLAB.asItem()));
        builder(ItemTags.WOODEN_SHELVES)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_PLANK_SHELF.asItem()));
        builder(ItemTags.WOODEN_PRESSURE_PLATES)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_PLANK_PRESSURE_PLATE.asItem()));
        builder(ItemTags.WOODEN_TRAPDOORS)
                .add(createItemResoureKey(ModBlocks.MAHOGANY_PLANK_TRAPDOOR.asItem()));
        builder(ItemTags.STONE_CRAFTING_MATERIALS)
                .add(createItemResoureKey(ModBlocks.LIMESTONE.asItem()));
    }

    public static ResourceKey<Item> createItemResoureKey(Item item) {
        return ResourceKey.create(Registries.ITEM, BuiltInRegistries.ITEM.getKey(item));
    }
}
