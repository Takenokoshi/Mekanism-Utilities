package takenokoshi.mekut.common.registries;

import mekanism.common.block.prefab.BlockBase;
import mekanism.common.content.blocktype.BlockType;
import mekanism.common.item.block.ItemBlockTooltip;
import mekanism.common.registration.impl.BlockDeferredRegister;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.common.resource.BlockResourceInfo;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import takenokoshi.mekut.common.MekUt;

public class MekUtBlocks {
    public static final BlockDeferredRegister BLOCKS = new BlockDeferredRegister(MekUt.MODID);

    public static final BlockRegistryObject<Block, BlockItem> GLOWING_OBSIDIAN = BLOCKS.register(
            "glowing_obsidian",
            BlockBehaviour.Properties.of().lightLevel(v -> 7).strength(3.5F, 9)
                    .mapColor(BlockResourceInfo.STEEL.getMapColor()));

    public static final BlockRegistryObject<BlockBase<BlockType>, ItemBlockTooltip<BlockBase<BlockType>>> OBSIDIAN_CASING = BLOCKS
            .register("obsidian_casing",
                    () -> new BlockBase<>(
                            MekUtBlockTypes.OBSIDIAN_CASING,
                            props -> props.strength(3.5F, 9).mapColor(BlockResourceInfo.STEEL.getMapColor())),
                    ItemBlockTooltip::new);
}
