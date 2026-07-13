package dormix.myblocks.blocks;

import dormix.myblocks.DormixSBlocks;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;

import java.util.function.Function;

public class ModItems {
    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(DormixSBlocks.MOD_ID, name));

        // Create the item instance.
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Item WROUGHT_IRON_INGOT = register(
            "wrought_iron_ingot",
                Item::new,
                new Item.Properties()
            );

    public static final Item WROUGHT_IRON_NUGGET = register(
            "wrought_iron_nugget",
            Item::new,
            new Item.Properties()
    );

    public static final Item MAHOGANY_SIGN = register(
            "mahogany_sign_item",
            properties -> {
                return new SignItem(ModBlocks.MAHOGANY_PLANK_SIGN, ModBlocks.MAHOGANY_PLANK_WALL_SIGN, properties);
            },
            new Item.Properties()
    );

    public static final Item MAHOGANY_HANGING_SIGN = register(
            "mahogany_hanging_sign_item",
            properties -> {
                return new HangingSignItem(ModBlocks.MAHOGANY_PLANK_HANGING_SIGN, ModBlocks.MAHOGANY_PLANK_WALL_HANGING_SIGN, properties);
            },
            new Item.Properties()
    );

    /*
    public static final Item MAHOGANY_BOAT = register(
            "mahogany_boat_item",
            properties -> {
                return new BoatItem(ModEntities.MAHOGANY_BOAT, properties);
            },
            new Item.Properties()
    );
    */

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> creativeTab
                        .accept(ModItems.WROUGHT_IRON_INGOT)
                );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> creativeTab
                        .accept(ModItems.WROUGHT_IRON_NUGGET)
                );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
                .register((creativeTab) -> creativeTab
                        .accept(ModItems.MAHOGANY_SIGN)
                );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
                .register((creativeTab) -> creativeTab
                        .accept(ModItems.MAHOGANY_HANGING_SIGN)
                );
        /* CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register((creativeTab) -> creativeTab
                        .accept(ModItems.MAHOGANY_BOAT)
                );
        */
    }
}
