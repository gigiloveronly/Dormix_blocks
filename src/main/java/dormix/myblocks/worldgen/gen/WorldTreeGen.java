package dormix.myblocks.worldgen.gen;

import dormix.myblocks.worldgen.DormixSBlocksWorldPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;

public class WorldTreeGen {
    public static void genTree() {
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_SAVANNA),
                GenerationStep.Decoration.VEGETAL_DECORATION, DormixSBlocksWorldPlacedFeatures.MAHOGANY_TREE_PLACED_KEY);
    }

}
