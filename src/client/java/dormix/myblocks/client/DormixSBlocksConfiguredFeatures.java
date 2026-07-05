package dormix.myblocks.client;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class DormixSBlocksConfiguredFeatures {

    public static final RuleTest StoneReplaceableRule = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
    public static final RuleTest DEEPeReplaceableRule = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

    public static final ResourceKey<ConfiguredFeature<?, ?>> SPLOCH_LIMESTONE_CONFIGURATION_KEY =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, "sploches_of_limestone")
            );
    public static void configure(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        List<OreConfiguration.TargetBlockState> SplochLimestoneConfiguration =
                List.of(
                        OreConfiguration.target(StoneReplaceableRule, ModBlocks.LIMESTONE.defaultBlockState()),
                        OreConfiguration.target(DEEPeReplaceableRule, ModBlocks.LIMESTONE.defaultBlockState())
                );
        context.register(
                SPLOCH_LIMESTONE_CONFIGURATION_KEY,
                new ConfiguredFeature<>(
                        Feature.SCATTERED_ORE,
                        new OreConfiguration(SplochLimestoneConfiguration, 20) // 10 is the blocks per vein
                )
        );
    }
}
