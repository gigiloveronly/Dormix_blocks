package dormix.myblocks.worldgen;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.worldgen.gen.MahoganyTrunkPlacer;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.FeatureSize;
import net.minecraft.world.level.levelgen.feature.featuresize.FeatureSizeType;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;
import java.util.Optional;

public class DormixSBlocksConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> LIMESTONE_CONFIG_KEY = registerKey("limestone_gen_config_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAHOGANY_TREE_CONFIG_KEY = registerKey("mahogany_tree_config_key");

    static HolderGetter<Biome> LookUpTree =  VanillaRegistries.createLookup().lookupOrThrow(Registries.BIOME);

    public static void configure(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest StoneReplaceables = new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD);

        List<OreConfiguration.TargetBlockState> limestoneConfig =
                List.of(
                        OreConfiguration.target(StoneReplaceables, ModBlocks.LIMESTONE.defaultBlockState())
                );
        register(context, LIMESTONE_CONFIG_KEY, Feature.ORE, new OreConfiguration(StoneReplaceables, ModBlocks.LIMESTONE.defaultBlockState(), 33));
        TreeConfiguration mahogany_tree = new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAHOGANY_LOG),
                new ForkingTrunkPlacer(5, 3, 2),

                BlockStateProvider.simple(ModBlocks.MAHOGANY_LEAVES),
                new CherryFoliagePlacer(
                        ConstantInt.of(3),
                        ConstantInt.of(2),
                        ConstantInt.of(4),
                        0.05f,
                        0.05f,
                        0.5f,
                        0.95f
                        ),
                new TwoLayersFeatureSize(1, 0, 5),
                TreeConfiguration.defaultPlaceBelowTreeTrunkProvider(LookUpTree)).ignoreVines().build();
        context.register(MAHOGANY_TREE_CONFIG_KEY, new ConfiguredFeature<>(Feature.TREE, mahogany_tree));
    }
    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(
                Registries.CONFIGURED_FEATURE,
                Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, name)
        );
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
