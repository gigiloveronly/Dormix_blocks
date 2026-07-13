package dormix.myblocks.worldgen.trees;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.worldgen.DormixSBlocksConfiguredFeatures;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ModSaplingGen {
    public static final TreeGrower MAHOGANY = new TreeGrower(DormixSBlocks.MOD_ID + "mahogany",
            Optional.empty(), Optional.of(DormixSBlocksConfiguredFeatures.MAHOGANY_TREE_CONFIG_KEY), Optional.empty());
}
