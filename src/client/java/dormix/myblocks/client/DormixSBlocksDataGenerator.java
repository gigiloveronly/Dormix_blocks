package dormix.myblocks.client;

import dormix.myblocks.DormixSBlocks;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class DormixSBlocksDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(DormixSBlocksModelProvider::new);
		pack.addProvider(DormixSBlocksTranslatorProvider::new);
		pack.addProvider(DormixSBlocksLootTableProvider::new);
		pack.addProvider(DormixSBlocksRecipeProvider::new);
		pack.addProvider(DormixSBlocksTagProvider::new);
		pack.addProvider(DormixSBlocksFeatureGenerator::new);
		pack.addProvider(DormixSItemTagProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		DataGeneratorEntrypoint.super.buildRegistry(registryBuilder);
		registryBuilder.add(Registries.CONFIGURED_FEATURE, dormix.myblocks.worldgen.DormixSBlocksConfiguredFeatures::configure);
		registryBuilder.add(Registries.PLACED_FEATURE, dormix.myblocks.worldgen.DormixSBlocksWorldPlacedFeatures::configure);
	}
}
