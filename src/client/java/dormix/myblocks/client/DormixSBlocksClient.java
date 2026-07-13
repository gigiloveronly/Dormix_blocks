package dormix.myblocks.client;

import dormix.myblocks.blocks.ModBlocks;
import dormix.myblocks.blocks.ModEntities;
import dormix.myblocks.blocks.ModModelLayers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.MeshTransformer;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.block.state.BlockState;

import java.util.*;

public class DormixSBlocksClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		// EntityRenderers.register(ModEntities.MAHOGANY_BOAT, (context) -> {return new BoatRenderer(context, ModModelLayers.MAHOGANY_BOAT_LAYER );});
		BlockColorRegistry.register(
				List.of(new BlockTintSource() {
					@Override
					public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
						BlockState stateBelow = level.getBlockState(pos.below());
						return ARGB.opaque(BiomeColors.getAverageFoliageColor(level, pos));
					}

					@Override
					public int color(BlockState state) {
						return ARGB.opaque(0x52b04c); // Color code in hex format
					}
				}),
				ModBlocks.MAHOGANY_LEAVES
		);
	}
}