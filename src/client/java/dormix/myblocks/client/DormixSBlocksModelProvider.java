package dormix.myblocks.client;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModFamilies;
import dormix.myblocks.blocks.ModItems;
import net.fabricmc.fabric.api.block.v1.FabricBlockState;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.model.Model;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.block.BuiltInBlockModels;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.WeightedVariants;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.effects.SpawnParticlesEffect;
import net.minecraft.world.level.block.Block;

import java.rmi.registry.Registry;
import java.util.Optional;

public class DormixSBlocksModelProvider extends FabricModelProvider {
    public DormixSBlocksModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.MOSSY_POLISHED_LIMESTONE_PILLAR, TexturedModel.COLUMN_ALT);
        blockModelGenerators.createTrivialCube(ModBlocks.LIMESTONE_TILES);
        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_POLISHED_LIMESTONE);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.STRIPPED_MAHOGANY_LOG, TexturedModel.COLUMN_ALT);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.MAHOGANY_LOG, TexturedModel.COLUMN_ALT);
        blockModelGenerators.createTintedLeaves(ModBlocks.MAHOGANY_LEAVES, TexturedModel.LEAVES, 0x37bf2e);
        blockModelGenerators.createTrivialCube(ModBlocks.MAHOGANY_WOOD);
        blockModelGenerators.createTrivialCube(ModBlocks.STRIPPED_MAHOGANY_WOOD);
        blockModelGenerators.createBarsAndItem(ModBlocks.WROUGHT_IRON_BAR);
        blockModelGenerators.createTrivialCube(ModBlocks.WROUGHT_IRON_GRATE);
        blockModelGenerators.createPlantWithDefaultItem(ModBlocks.MAHOGANY_SAPLING, ModBlocks.MAHOGANY_SAPLING_POTTED, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createShelf(ModBlocks.MAHOGANY_PLANK_SHELF, ModBlocks.MAHOGANY_PLANKS);
        blockModelGenerators.family(ModBlocks.MAHOGANY_PLANKS).generateFor(ModFamilies.MAHOGANY_WOOD);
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
