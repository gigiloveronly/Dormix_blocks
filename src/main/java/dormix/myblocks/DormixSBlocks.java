package dormix.myblocks;

import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModEntities;
import dormix.myblocks.blocks.ModItems;
import dormix.myblocks.worldgen.gen.WorldGenMaker;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShelfBlockEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DormixSBlocks implements ModInitializer {
	public static final String MOD_ID = "dormix-blocks";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ModBlocks.initialize();
		ModItems.initialize();
		ModEntities.Initalize();
		WorldGenMaker.ModWorldGeneration.generateModWorldGen();

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
