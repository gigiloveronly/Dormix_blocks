package dormix.myblocks.blocks;

import dormix.myblocks.DormixSBlocks;
import dormix.myblocks.blocks.classes.entities.ModBoat;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public class ModEntities {
    /*

    public static final EntityType<Boat> MAHOGANY_BOAT = register(
            "mahogany_boat",
            EntityType.Builder.<Boat>of((entityType, level) -> {
                Identifier id = Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, "mahogany_boat" + "_item");
                ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
                Supplier<Item> itemSupplier = () -> BuiltInRegistries.ITEM.getValue(id);
                return new Boat(entityType, level, itemSupplier);
                            }
                            , MobCategory.MISC).noLootTable()
                        .sized(1.375F, 0.5625F)
                        .eyeHeight(0.5625f)
                        .clientTrackingRange(10)
                        .updateInterval(1)
    );

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerModEntityTypes() {
        DormixSBlocks.LOGGER.info("Registering EntityTypes for " + DormixSBlocks.MOD_ID);
    }

    public static void registerAttributes() {
        // FabricDefaultAttributeRegistry.register(MINI_GOLEM, MiniGolemEntity.createCubeAttributes());
    }

     */
}
