package dormix.myblocks.blocks;

import dormix.myblocks.DormixSBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShelfBlockEntity;

public class ModEntities {
    public static final BlockEntityType<ShelfBlockEntity> MAHOGANY_PLANKS_SHELF_ENTITY = registerblockentity(
            "mahogany_planks_shelf",
            ShelfBlockEntity::new,
            ModBlocks.MAHOGANY_PLANK_SHELF
    );

    private static  <T extends BlockEntity> BlockEntityType<T> registerblockentity(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, name);
        return Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE, id,
                FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).addBlocks(blocks).build());
    }

    public static void Initalize() {
        MAHOGANY_PLANKS_SHELF_ENTITY.addValidBlock(ModBlocks.MAHOGANY_PLANK_SHELF);
    }
}
