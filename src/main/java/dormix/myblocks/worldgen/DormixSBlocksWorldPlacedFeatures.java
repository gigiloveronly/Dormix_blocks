package dormix.myblocks.worldgen;

import dormix.myblocks.DormixSBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.heightproviders.BiasedToBottomHeight;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

import net.minecraft.core.Holder;

public class DormixSBlocksWorldPlacedFeatures {
    public static final ResourceKey<PlacedFeature> LIMESTONE_PLACED_KEY = registerKey("limestone_gen_placed_key");

     public static List<PlacementModifier> make(CountPlacement countModifier, BiomeFilter biomeFilter, HeightRangePlacement heightRangePlacement) {
        return List.of(countModifier, biomeFilter, InSquarePlacement.spread(), heightRangePlacement);
    }
    public static void configure(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(
                context,
                LIMESTONE_PLACED_KEY,
                configuredFeatures.getOrThrow(dormix.myblocks.worldgen.DormixSBlocksConfiguredFeatures.LIMESTONE_CONFIG_KEY),
                make(
                        CountPlacement.of(10),
                        BiomeFilter.biome(),
                        HeightRangePlacement.of(BiasedToBottomHeight.of(VerticalAnchor.absolute(0), VerticalAnchor.TOP, 3))
                )
        );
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
