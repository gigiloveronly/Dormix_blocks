package dormix.myblocks.worldgen.gen;

import dormix.myblocks.worldgen.DormixSBlocksWorldPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.level.levelgen.GenerationStep;

public class WorldOreMaker {
        public static void generateOres() {
            BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES,
                    DormixSBlocksWorldPlacedFeatures.LIMESTONE_PLACED_KEY);
            BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES,
                    DormixSBlocksWorldPlacedFeatures.UPPER_LIMESTONE_PLACED_KEY);
        }
}
