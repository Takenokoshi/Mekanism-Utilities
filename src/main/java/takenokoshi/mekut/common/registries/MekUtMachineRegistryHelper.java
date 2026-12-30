package takenokoshi.mekut.common.registries;

import mekanism.common.attachments.containers.ContainerType;
import mekanism.common.attachments.containers.chemical.ChemicalTanksBuilder;
import mekanism.common.attachments.containers.fluid.FluidTanksBuilder;
import mekanism.common.attachments.containers.item.ItemSlotsBuilder;
import mekanism.common.block.prefab.BlockTile.BlockTileModel;
import mekanism.common.content.blocktype.Machine;
import mekanism.common.item.block.ItemBlockTooltip;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.SingleInputRecipeCache;
import mekanism.common.registration.impl.ItemRegistryObject;
import takenokoshi.mekut.common.tile.beam.TileEntityProtonAccelerator;
import takenokoshi.mekut.common.tile.machine.TileEntityFabricationMachine;
import takenokoshi.mekut.common.tile.machine.TileEntityNeutronIrradiator;
import takenokoshi.mekut.common.tile.machine.TileEntitySpallationMachine;
import takenokoshi.mekut.common.tile.machine.TileEntitySubMaterialConverter;
import takenokoshi.mekut.common.tile.misc.TileEntityRatioDistributionDevice;

class MekUtMachineRegistryHelper {

    static void forFabricationMachineItem(
            ItemRegistryObject<ItemBlockTooltip<BlockTileModel<TileEntityFabricationMachine, Machine<TileEntityFabricationMachine>>>> itemHolder) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(11)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.FLUID, () -> FluidTanksBuilder.builder()
                        .addBasic(64_000)
                        .build())
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                        .addBasic(64_000L)
                        .build());
    }

    static void forNeutronIrradiatorItem(
            ItemRegistryObject<ItemBlockTooltip<BlockTileModel<TileEntityNeutronIrradiator, Machine<TileEntityNeutronIrradiator>>>> itemHolder) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(2)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .build());
    }

    static void forProtonAcceleratorItem(
            ItemRegistryObject<ItemBlockTooltip<BlockTileModel<TileEntityProtonAccelerator, Machine<TileEntityProtonAccelerator>>>> itemHolder) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                        .addBasic(100_000L)
                        .build());
    }

    static void forSpallationMachineItem(
            ItemRegistryObject<ItemBlockTooltip<BlockTileModel<TileEntitySpallationMachine, Machine<TileEntitySpallationMachine>>>> itemHolder) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .addBasic(640_000L)
                        .build());
    }

    static void forSubMaterialConverterItem(
            ItemRegistryObject<ItemBlockTooltip<BlockTileModel<TileEntitySubMaterialConverter, Machine<TileEntitySubMaterialConverter>>>> itemHolder) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addInput(MekanismRecipeType.CHEMICAL_CONVERSION, SingleInputRecipeCache::containsInput)
                        .addChemicalDrainSlot(0)
                        .build())
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                        .addBasic(TileEntitySubMaterialConverter.MAX_CHEMICAL)
                        .build());
    }

    static void forRatioDistributionDeviceItem(
            ItemRegistryObject<ItemBlockTooltip<BlockTileModel<TileEntityRatioDistributionDevice, Machine<TileEntityRatioDistributionDevice>>>> itemHolder) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(3)
                        .build())
                .addAttachmentOnlyContainers(ContainerType.FLUID, () -> FluidTanksBuilder.builder()
                        .addBasic(10_000)
                        .addBasic(10_000)
                        .addBasic(10_000)
                        .build())
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                        .addBasic(10_000L)
                        .addBasic(10_000L)
                        .addBasic(10_000L)
                        .build());
    }
}
