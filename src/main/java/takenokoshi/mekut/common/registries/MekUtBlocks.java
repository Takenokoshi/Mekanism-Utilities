package takenokoshi.mekut.common.registries;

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
            BlockBehaviour.Properties.of().lightLevel(v -> 12).strength(3.5F, 9)
                    .mapColor(BlockResourceInfo.STEEL.getMapColor()));
    public static final BlockRegistryObject<Block, BlockItem> OBSIDIAN_CASING = BLOCKS.register(
            "obsidian_casing",
            BlockBehaviour.Properties.of().strength(3.5F, 9)
                    .mapColor(BlockResourceInfo.STEEL.getMapColor()));
    public static final BlockRegistryObject<Block, BlockItem> BEAM_INTERFACE = BLOCKS.register(
            "beam_interface",
            BlockBehaviour.Properties.of().strength(3.5F, 9)
                    .mapColor(BlockResourceInfo.STEEL.getMapColor()));
    public static final BlockRegistryObject<Block, BlockItem> QUANTUM_CASING = BLOCKS.register(
            "quantum_casing",
            BlockBehaviour.Properties.of().strength(3.5F, 9)
                    .mapColor(BlockResourceInfo.STEEL.getMapColor()));
    public static final BlockRegistryObject<Block, BlockItem> QUANTUM_PORT = BLOCKS.register(
            "quantum_port",
            BlockBehaviour.Properties.of().strength(3.5F, 9)
                    .mapColor(BlockResourceInfo.STEEL.getMapColor()));
    public static final BlockRegistryObject<Block, BlockItem> NETHER_REACTOR_CORE = BLOCKS.register(
            "nether_reactor_core",
            BlockBehaviour.Properties.of().strength(3.5F, 9)
                    .mapColor(BlockResourceInfo.STEEL.getMapColor()));

}
