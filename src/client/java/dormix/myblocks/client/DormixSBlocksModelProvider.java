package dormix.myblocks.client;

import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModFamilies;
import dormix.myblocks.blocks.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;

public class DormixSBlocksModelProvider extends FabricModelProvider {

    public DormixSBlocksModelProvider(FabricPackOutput output) {
        super(output);
    }



    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.MOSSY_POLISHED_LIMESTONE_PILLAR, TexturedModel.COLUMN_ALT);
        blockModelGenerators.family(ModBlocks.WROUGHT_IRON_BLOCK).generateFor(ModFamilies.WROUGHT_IRON);
        blockModelGenerators.family(ModBlocks.LIMESTONE).generateFor(ModFamilies.LIMESTONE);
        blockModelGenerators.family(ModBlocks.POLISHED_LIMESTONE).generateFor(ModFamilies.POLISHED_LIMESTONE);
        blockModelGenerators.family(ModBlocks.LIMESTONE_BRICKS).generateFor(ModFamilies.LIMESTONE_BRICKS);
        blockModelGenerators.family(ModBlocks.MOSSY_LIMESTONE_BRICKS).generateFor(ModFamilies.MOSSY_LIMESTONE_BRICKS);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.WROUGHT_IRON_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WROUGHT_IRON_NUGGET, ModelTemplates.FLAT_ITEM);
    }

    public String getName() {
        return "DormixSBlocksModelProvider";
    }
}
