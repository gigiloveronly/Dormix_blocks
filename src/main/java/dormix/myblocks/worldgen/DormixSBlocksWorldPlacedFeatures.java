package dormix.myblocks.worldgen;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.ModBlocks;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.VegetationFeatures;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.WeightedListInt;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.heightproviders.BiasedToBottomHeight;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;
import java.util.function.Predicate;

import net.minecraft.core.Holder;

public class DormixSBlocksWorldPlacedFeatures {
    public static final ResourceKey<PlacedFeature> LIMESTONE_PLACED_KEY = registerKey("limestone_gen_placed_key");
    public static final ResourceKey<PlacedFeature> UPPER_LIMESTONE_PLACED_KEY = registerKey("upper_limestone_gen_placed_key");
    public static final ResourceKey<PlacedFeature> MAHOGANY_TREE_PLACED_KEY = registerKey("mahogany-tree_placed_key");

     public static List<PlacementModifier> make(CountPlacement countModifier, BiomeFilter biomeFilter, HeightRangePlacement heightRangePlacement) {
        return List.of(countModifier, biomeFilter, InSquarePlacement.spread(), heightRangePlacement);
    }
    public static void configure(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(
                context,
                LIMESTONE_PLACED_KEY,
                configuredFeatures.getOrThrow(dormix.myblocks.worldgen.DormixSBlocksConfiguredFeatures.LIMESTONE_CONFIG_KEY),
                commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(60))
        ));

        register(
                context,
                UPPER_LIMESTONE_PLACED_KEY,
                configuredFeatures.getOrThrow(dormix.myblocks.worldgen.DormixSBlocksConfiguredFeatures.LIMESTONE_CONFIG_KEY),
                rareOrePlacement(6, HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(128))
                ));

        register(
                context,
                MAHOGANY_TREE_PLACED_KEY,
                configuredFeatures.getOrThrow(DormixSBlocksConfiguredFeatures.MAHOGANY_TREE_CONFIG_KEY),
                VegetationPlacements.treePlacement(countExtra(1, 0.005f, 1), ModBlocks.MAHOGANY_SAPLING));
    }

    public static PlacementModifier countExtra(final int count, final float chance, final int extra) {
        float weight = 1.0F / chance;
        if (Math.abs(weight - (int)weight) > 1.0E-5F) {
            throw new IllegalStateException("Chance data cannot be represented as list weight");
        } else {
            WeightedList<IntProvider> distribution = WeightedList.<IntProvider>builder()
                    .add(ConstantInt.of(count), (int)weight - 1)
                    .add(ConstantInt.of(count + extra), 1)
                    .build();
            return CountPlacement.of(new WeightedListInt(distribution));
        }
    }

    private static List<PlacementModifier> orePlacement(final PlacementModifier frequencyModifier, final PlacementModifier heightRange) {
        return List.of(frequencyModifier, InSquarePlacement.spread(), heightRange, BiomeFilter.biome());
    }
    private static List<PlacementModifier> commonOrePlacement(final int count, final PlacementModifier heightRange) {
        return orePlacement(CountPlacement.of(count), heightRange);
    }

    private static List<PlacementModifier> rareOrePlacement(final int rarity, final PlacementModifier heightRange) {
        return orePlacement(RarityFilter.onAverageOnceEvery(rarity), heightRange);
    }

    public static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE,
                Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                                                                          Holder<ConfiguredFeature<?, ?>> configuration,
                                                                                          PlacementModifier... modifiers) {
        register(context, key, configuration, List.of(modifiers));
    }
}
