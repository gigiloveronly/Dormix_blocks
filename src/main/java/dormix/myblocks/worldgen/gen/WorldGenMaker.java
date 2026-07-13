package dormix.myblocks.worldgen.gen;

public class WorldGenMaker {
    public static class ModWorldGeneration {
        public static void generateModWorldGen() {
            WorldTreeGen.genTree();
            WorldOreMaker.generateOres();

        }
    }
}
