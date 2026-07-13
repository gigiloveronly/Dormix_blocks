package dormix.myblocks.blocks;

import dormix.myblocks.DormixSBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.*;

public class ModBlockEntities {
    public static final BlockEntityType<ShelfBlockEntity> MAHOGANY_PLANKS_SHELF_ENTITY = registerblockentity(
            "mahogany_planks_shelf",
            ShelfBlockEntity::new,
            ModBlocks.MAHOGANY_PLANK_SHELF
    );
    public static final BlockEntityType<SignBlockEntity> MAHOGANY_PLANKS_SIGN_ENTITY = registerblockentity(
            "mahogany_planks_sign",
            SignBlockEntity::new,
            ModBlocks.MAHOGANY_PLANK_SIGN
    );

    public static final BlockEntityType<HangingSignBlockEntity> MAHOGANY_PLANKS_HANGING_SIGN_ENTITY = registerblockentity(
            "mahogany_planks_hanging_sign",
            HangingSignBlockEntity::new,
            ModBlocks.MAHOGANY_PLANK_SIGN
    );

    private static  <T extends BlockEntity> BlockEntityType<T> registerblockentity(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, name);
        return Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE, id,
                FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }

    public static void Initalize() {
        BlockEntityTypes.SHELF.addValidBlock(ModBlocks.MAHOGANY_PLANK_SHELF);
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.MAHOGANY_PLANK_SIGN);
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.MAHOGANY_PLANK_WALL_SIGN);
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.MAHOGANY_PLANK_HANGING_SIGN);
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.MAHOGANY_PLANK_WALL_HANGING_SIGN);
    }
}
