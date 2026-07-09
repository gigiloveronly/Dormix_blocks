package dormix.myblocks.blocks;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShelfBlockEntity;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class ModTypes {

    public static final WoodType MAHOGANY = new WoodType(
            "mahogany",
            new BlockSetType("mahogany_planks"));

    public static final BlockSetType WROUGHT_IRON = new BlockSetType("wrought_iron");
}
