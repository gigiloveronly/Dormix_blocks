package dormix.myblocks.client;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.sun.jna.platform.win32.Variant;
import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModFamilies;
import dormix.myblocks.blocks.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.item.Item;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.StonecutterRecipe;

public class DormixSBlocksRecipeProvider extends FabricRecipeProvider {
    public DormixSBlocksRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WROUGHT_IRON_BLOCK.asItem())
                        .pattern("ll")
                        .pattern("ll")
                    .define('l', ModItems.WROUGHT_IRON_INGOT)
                        .unlockedBy(getHasName(ModItems.WROUGHT_IRON_INGOT), has(ModItems.WROUGHT_IRON_INGOT))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WROUGHT_IRON_BLOCK_WALL.asItem(), 6)
                        .pattern("lll")
                        .pattern("lll")
                        .define('l', ModBlocks.WROUGHT_IRON_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.WROUGHT_IRON_BLOCK), has(ModBlocks.WROUGHT_IRON_BLOCK))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WROUGHT_IRON_BLOCK_SLAB.asItem(), 6)
                        .pattern("lll")
                        .define('l', ModBlocks.WROUGHT_IRON_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.WROUGHT_IRON_BLOCK), has(ModBlocks.WROUGHT_IRON_BLOCK))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WROUGHT_IRON_BLOCK_STAIR.asItem(), 4)
                        .pattern("l  ")
                        .pattern("ll ")
                        .pattern("lll")
                        .define('l', ModBlocks.WROUGHT_IRON_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.WROUGHT_IRON_BLOCK), has(ModBlocks.WROUGHT_IRON_BLOCK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMESTONE_WALL.asItem(), 6)
                        .pattern("lll")
                        .pattern("lll")
                        .define('l', ModBlocks.LIMESTONE)
                        .unlockedBy(getHasName(ModBlocks.LIMESTONE), has(ModBlocks.LIMESTONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMESTONE_SLAB.asItem(), 6)
                        .pattern("lll")
                        .define('l', ModBlocks.LIMESTONE)
                        .unlockedBy(getHasName(ModBlocks.LIMESTONE), has(ModBlocks.LIMESTONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMESTONE_STAIR.asItem(), 4)
                        .pattern("l  ")
                        .pattern("ll ")
                        .pattern("lll")
                        .define('l', ModBlocks.LIMESTONE)
                        .unlockedBy(getHasName(ModBlocks.LIMESTONE), has(ModBlocks.LIMESTONE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_LIMESTONE.asItem())
                        .pattern("ll")
                        .pattern("ll")
                        .define('l', ModBlocks.LIMESTONE)
                        .unlockedBy(getHasName(ModBlocks.LIMESTONE), has(ModBlocks.LIMESTONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_LIMESTONE_WALL.asItem(), 6)
                        .pattern("lll")
                        .pattern("lll")
                        .define('l', ModBlocks.POLISHED_LIMESTONE)
                        .unlockedBy(getHasName(ModBlocks.POLISHED_LIMESTONE), has(ModBlocks.POLISHED_LIMESTONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_LIMESTONE_SLAB.asItem(), 6)
                        .pattern("lll")
                        .define('l', ModBlocks.POLISHED_LIMESTONE)
                        .unlockedBy(getHasName(ModBlocks.POLISHED_LIMESTONE), has(ModBlocks.POLISHED_LIMESTONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_LIMESTONE_PILLAR.asItem(), 1)
                        .pattern("l")
                        .pattern("l")
                        .define('l', ModBlocks.POLISHED_LIMESTONE_SLAB)
                        .unlockedBy(getHasName(ModBlocks.POLISHED_LIMESTONE_SLAB), has(ModBlocks.POLISHED_LIMESTONE_SLAB))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_LIMESTONE_STAIR.asItem(), 4)
                        .pattern("l  ")
                        .pattern("ll ")
                        .pattern("lll")
                        .define('l', ModBlocks.POLISHED_LIMESTONE)
                        .unlockedBy(getHasName(ModBlocks.POLISHED_LIMESTONE), has(ModBlocks.POLISHED_LIMESTONE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMESTONE_BRICKS.asItem())
                        .pattern("ll")
                        .pattern("ll")
                        .define('l', ModBlocks.POLISHED_LIMESTONE)
                        .unlockedBy(getHasName(ModBlocks.POLISHED_LIMESTONE), has(ModBlocks.POLISHED_LIMESTONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMESTONE_BRICKS_WALL.asItem(), 6)
                        .pattern("lll")
                        .pattern("lll")
                        .define('l', ModBlocks.LIMESTONE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIMESTONE_BRICKS), has(ModBlocks.LIMESTONE_BRICKS))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMESTONE_BRICKS_SLAB.asItem(), 6)
                        .pattern("lll")
                        .define('l', ModBlocks.LIMESTONE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIMESTONE_BRICKS), has(ModBlocks.LIMESTONE_BRICKS))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMESTONE_BRICKS_STAIR.asItem(), 4)
                        .pattern("l  ")
                        .pattern("ll ")
                        .pattern("lll")
                        .define('l', ModBlocks.LIMESTONE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIMESTONE_BRICKS), has(ModBlocks.LIMESTONE_BRICKS))
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.WROUGHT_IRON_INGOT, 4)
                        .requires(ModBlocks.WROUGHT_IRON_BLOCK.asItem())
                        .unlockedBy(getHasName(ModItems.WROUGHT_IRON_INGOT), has(ModItems.WROUGHT_IRON_INGOT))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.WROUGHT_IRON_NUGGET, 4)
                        .requires(ModItems.WROUGHT_IRON_INGOT)
                        .unlockedBy(getHasName(ModItems.WROUGHT_IRON_INGOT), has(ModItems.WROUGHT_IRON_INGOT))
                        .save(output);

                generateStonecutterRecipe(ModFamilies.LIMESTONE, BlockFamily.Variant.SLAB, ModBlocks.LIMESTONE);
                generateStonecutterRecipe(ModFamilies.LIMESTONE, BlockFamily.Variant.STAIRS, ModBlocks.LIMESTONE);
                generateStonecutterRecipe(ModFamilies.LIMESTONE, BlockFamily.Variant.WALL, ModBlocks.LIMESTONE);
                generateStonecutterRecipe(ModFamilies.LIMESTONE_STONECUTTER, BlockFamily.Variant.BRICKS, ModBlocks.LIMESTONE);
                generateStonecutterRecipe(ModFamilies.LIMESTONE_STONECUTTER, BlockFamily.Variant.POLISHED, ModBlocks.LIMESTONE);

                // generateStonecutterRecipe(ModFamilies.LIMESTONE_BRICKS_FAMILY, BlockFamily.Variant.BRICKS, ModBlocks.LIMESTONE_BRICKS);
                generateStonecutterRecipe(ModFamilies.LIMESTONE_BRICKS, BlockFamily.Variant.SLAB, ModBlocks.LIMESTONE_BRICKS);
                generateStonecutterRecipe(ModFamilies.LIMESTONE_BRICKS, BlockFamily.Variant.STAIRS, ModBlocks.LIMESTONE_BRICKS);
                generateStonecutterRecipe(ModFamilies.LIMESTONE_BRICKS, BlockFamily.Variant.WALL, ModBlocks.LIMESTONE_BRICKS);

                // generateStonecutterRecipe(ModFamilies.POLISHED_LIMESTONE_FAMILY, BlockFamily.Variant.BRICKS, ModBlocks.POLISHED_LIMESTONE);
                generateStonecutterRecipe(ModFamilies.POLISHED_LIMESTONE, BlockFamily.Variant.SLAB, ModBlocks.POLISHED_LIMESTONE);
                generateStonecutterRecipe(ModFamilies.POLISHED_LIMESTONE, BlockFamily.Variant.STAIRS, ModBlocks.POLISHED_LIMESTONE);
                generateStonecutterRecipe(ModFamilies.POLISHED_LIMESTONE, BlockFamily.Variant.WALL, ModBlocks.POLISHED_LIMESTONE);
                generateStonecutterRecipe(ModFamilies.POLISHED_LIMESTONE, BlockFamily.Variant.PILLAR, ModBlocks.POLISHED_LIMESTONE);
                // generateStonecutterRecipe(ModFamilies.LIMESTONE_BRICKS_FAMILY, BlockFamily.Variant.BRICKS, ModBlocks.LIMESTONE);
                // generateStonecutterRecipe(ModFamilies.POLISHED_LIMESTONE_FAMILY, BlockFamily.Variant.POLISHED, ModBlocks.LIMESTONE);
                oreSmelting(
                        List.of(Items.IRON_INGOT), // Inputs
                        RecipeCategory.DECORATIONS, // Category
                        CookingBookCategory.MISC, // Category
                        ModItems.WROUGHT_IRON_INGOT, // Output
                        0.2f, // Experience
                        150, // Cooking time
                        "iron_to_wrought_iron" // group
                );
            }
        };
    }

    @Override
    public String getName() {
        return "DormixSBlocksRecipeProvider";
    }
}