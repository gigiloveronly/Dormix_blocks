package dormix.myblocks.client;

import dormix.myblocks.DormixSBlocks;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.heightproviders.BiasedToBottomHeight;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class DormixSBlocksWorldPlacedFeatures {

    public static final ResourceKey<PlacedFeature> SPLOCHLIMESTONEKEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, "sploched_limestone_placed")
            );

    private static void addToBiome(String featureName, GenerationStep.Decoration step) {
        BiomeModifications.create(Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, featureName))
                .add(ModificationPhase.ADDITIONS,
                        (context) -> context.hasTag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, "has_structure/" + featureName))),
                        (context) -> context.getGenerationSettings().addFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, featureName))));
    }
    public static void configure(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        List<PlacementModifier> SPLOCHLIMESTONEMODIFIER = List.of(
                CountPlacement.of(3),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(5), VerticalAnchor.absolute(-5)))
        );

        context.register(
                SPLOCHLIMESTONEKEY,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(DormixSBlocksConfiguredFeatures.SPLOCH_LIMESTONE_CONFIGURATION_KEY),
                        SPLOCHLIMESTONEMODIFIER
                )
        );

        addToBiome("sploched_limestone_placed", GenerationStep.Decoration.RAW_GENERATION);
    }
}
