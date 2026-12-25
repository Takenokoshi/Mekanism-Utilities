package takenokoshi.mekut.common.tile.misc;

import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.Action;
import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.functions.ConstantPredicates;
import mekanism.api.inventory.IInventorySlot;
import mekanism.common.capabilities.fluid.BasicFluidTank;
import mekanism.common.capabilities.holder.chemical.ChemicalTankHelper;
import mekanism.common.capabilities.holder.chemical.IChemicalTankHolder;
import mekanism.common.capabilities.holder.fluid.FluidTankHelper;
import mekanism.common.capabilities.holder.fluid.IFluidTankHolder;
import mekanism.common.capabilities.holder.slot.IInventorySlotHolder;
import mekanism.common.capabilities.holder.slot.InventorySlotHelper;
import mekanism.common.inventory.container.MekanismContainer;
import mekanism.common.inventory.container.sync.SyncableInt;
import mekanism.common.inventory.slot.BasicInventorySlot;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.ChemicalSlotInfo;
import mekanism.common.tile.component.config.slot.FluidSlotInfo;
import mekanism.common.tile.component.config.slot.InventorySlotInfo;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import mekanism.common.util.NBTUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import takenokoshi.mekal.common.tile.interfaces.IHasGuiSizeOffset;
import takenokoshi.mekal.common.util.MekALChemicalTankUtils;
import takenokoshi.mekut.common.tile.component.config.MekUtDataType;

public class TileEntityRatioDistributionDevice extends TileEntityConfigurableMachine implements IHasGuiSizeOffset {

    private int itemRateA, itemRateB, fluidRateA, fluidRateB, chemicalRateA, chemicalRateB;

    private IInventorySlot inputSlot, outputSlotA, outputSlotB;
    private IExtendedFluidTank inputFluidTank, outputFluidTankA, outputFluidTankB;
    private IChemicalTank inputChemicalTank, outputChemicalTankA, outputChemicalTankB;

    public TileEntityRatioDistributionDevice(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        ConfigInfo itemConfig = configComponent.getConfig(TransmissionType.ITEM);
        itemConfig.addSlotInfo(DataType.INPUT, new InventorySlotInfo(true, false, List.of(inputSlot)));
        itemConfig.addSlotInfo(DataType.OUTPUT_1, new InventorySlotInfo(false, true, List.of(outputSlotA)));
        itemConfig.addSlotInfo(DataType.OUTPUT_2, new InventorySlotInfo(false, true, List.of(outputSlotB)));
        itemConfig.addSlotInfo(MekUtDataType.INPUT_OUTPUT1.getValue(),
                new InventorySlotInfo(true, false, List.of(inputSlot, outputSlotA)));
        itemConfig.addSlotInfo(MekUtDataType.INPUT_OUTPUT2.getValue(),
                new InventorySlotInfo(true, false, List.of(inputSlot, outputSlotB)));
        for (RelativeSide side : RelativeSide.values()) {
            if (side == RelativeSide.RIGHT) {
                itemConfig.setDataType(DataType.OUTPUT_1, side);
            } else if (side == RelativeSide.BOTTOM) {
                itemConfig.setDataType(DataType.OUTPUT_2, side);
            } else {
                itemConfig.setDataType(DataType.INPUT, side);
            }
        }
        itemConfig.setCanEject(true);
        itemConfig.setEjecting(false);

        ConfigInfo fluidConfig = configComponent.getConfig(TransmissionType.FLUID);
        fluidConfig.addSlotInfo(DataType.INPUT, new FluidSlotInfo(true, false, List.of(inputFluidTank)));
        fluidConfig.addSlotInfo(DataType.OUTPUT_1, new FluidSlotInfo(false, true, List.of(outputFluidTankA)));
        fluidConfig.addSlotInfo(DataType.OUTPUT_2, new FluidSlotInfo(false, true, List.of(outputFluidTankB)));
        fluidConfig.addSlotInfo(MekUtDataType.INPUT_OUTPUT1.getValue(),
                new FluidSlotInfo(true, true, List.of(inputFluidTank, outputFluidTankA)));
        fluidConfig.addSlotInfo(MekUtDataType.INPUT_OUTPUT2.getValue(),
                new FluidSlotInfo(true, true, List.of(inputFluidTank, outputFluidTankB)));
        for (RelativeSide side : RelativeSide.values()) {
            if (side == RelativeSide.RIGHT) {
                fluidConfig.setDataType(DataType.OUTPUT_1, side);
            } else if (side == RelativeSide.BOTTOM) {
                fluidConfig.setDataType(DataType.OUTPUT_2, side);
            } else {
                fluidConfig.setDataType(DataType.INPUT, side);
            }
        }
        fluidConfig.setCanEject(true);
        fluidConfig.setEjecting(true);

        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        chemicalConfig.addSlotInfo(DataType.INPUT, new ChemicalSlotInfo(true, false, List.of(inputChemicalTank)));
        chemicalConfig.addSlotInfo(DataType.OUTPUT_1, new ChemicalSlotInfo(false, true, List.of(outputChemicalTankA)));
        chemicalConfig.addSlotInfo(DataType.OUTPUT_2, new ChemicalSlotInfo(false, true, List.of(outputChemicalTankB)));
        chemicalConfig.addSlotInfo(MekUtDataType.INPUT_OUTPUT1.getValue(),
                new ChemicalSlotInfo(true, true, List.of(inputChemicalTank, outputChemicalTankA)));
        chemicalConfig.addSlotInfo(MekUtDataType.INPUT_OUTPUT2.getValue(),
                new ChemicalSlotInfo(true, true, List.of(inputChemicalTank, outputChemicalTankB)));
        for (RelativeSide side : RelativeSide.values()) {
            if (side == RelativeSide.RIGHT) {
                chemicalConfig.setDataType(DataType.OUTPUT_1, side);
            } else if (side == RelativeSide.BOTTOM) {
                chemicalConfig.setDataType(DataType.OUTPUT_2, side);
            } else {
                chemicalConfig.setDataType(DataType.INPUT, side);
            }
        }
        chemicalConfig.setCanEject(true);
        chemicalConfig.setEjecting(true);

        ejectorComponent = new TileComponentEjector(this)
                .setOutputData(configComponent, new TransmissionType[] {
                        TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
                })
                .setCanChemicalTankEject((type, tank) -> tank != inputChemicalTank)
                .setCanFluidTankEject((type, tank) -> tank != inputFluidTank);
    }

    @Override
    public IChemicalTankHolder getInitialChemicalTanks(IContentsListener listener) {
        ChemicalTankHelper builder = ChemicalTankHelper.forSideWithConfig(this);
        builder.addTank(inputChemicalTank = MekALChemicalTankUtils.createInputTank(
                true,
                10_000L,
                ConstantPredicates.alwaysTrue(),
                listener));
        builder.addTank(outputChemicalTankA = BasicChemicalTank.output(10_000L, listener));
        builder.addTank(outputChemicalTankB = BasicChemicalTank.output(10_000L, listener));
        return builder.build();
    }

    @Override
    protected IFluidTankHolder getInitialFluidTanks(IContentsListener listener) {
        FluidTankHelper builder = FluidTankHelper.forSideWithConfig(this);
        builder.addTank(inputFluidTank = BasicFluidTank.input(10_000, ConstantPredicates.alwaysTrue(), listener));
        builder.addTank(outputFluidTankA = BasicFluidTank.output(10_000, listener));
        builder.addTank(outputFluidTankB = BasicFluidTank.output(10_000, listener));
        return builder.build();
    }

    @Override
    protected @Nullable IInventorySlotHolder getInitialInventory(IContentsListener listener) {
        InventorySlotHelper builder = InventorySlotHelper.forSideWithConfig(this);
        builder.addSlot(inputSlot = BasicSlot.input(listener, 26, 17));
        builder.addSlot(outputSlotA = BasicSlot.output(listener, 76, 17));
        builder.addSlot(outputSlotB = BasicSlot.output(listener, 94, 17));
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer() {
        distributeItem();
        distributeFluid();
        distributeChemical();
        return super.onUpdateServer();
    }

    private void distributeItem() {
        if (itemRateA == 0 && itemRateB == 0 || inputSlot.isEmpty()) {
            return;
        } else if (itemRateA == 0) {
            if (inputSlot.getCount() >= itemRateB) {
                ItemStack moving = inputSlot.getStack().copyWithCount(itemRateB);
                if (outputSlotB.insertItem(moving, Action.SIMULATE, AutomationType.INTERNAL).isEmpty()) {
                    outputSlotB.insertItem(moving, Action.EXECUTE, AutomationType.INTERNAL);
                    inputSlot.shrinkStack(itemRateB, Action.EXECUTE);
                }
            }
            return;
        } else if (itemRateB == 0) {
            if (inputSlot.getCount() >= itemRateA) {
                ItemStack moving = inputSlot.getStack().copyWithCount(itemRateA);
                if (outputSlotA.insertItem(moving, Action.SIMULATE, AutomationType.INTERNAL).isEmpty()) {
                    outputSlotA.insertItem(moving, Action.EXECUTE, AutomationType.INTERNAL);
                    inputSlot.shrinkStack(itemRateA, Action.EXECUTE);
                }
            }
            return;
        } else {
            int total = itemRateA + itemRateB;
            if (inputSlot.getCount() >= total) {
                ItemStack movingToA = inputSlot.getStack().copyWithCount(itemRateA);
                ItemStack movingToB = movingToA.copyWithCount(itemRateB);
                if (outputSlotA.insertItem(movingToA, Action.SIMULATE, AutomationType.INTERNAL).isEmpty()
                        && outputSlotB.insertItem(movingToB, Action.SIMULATE, AutomationType.INTERNAL).isEmpty()) {
                    outputSlotA.insertItem(movingToA, Action.EXECUTE, AutomationType.INTERNAL);
                    outputSlotB.insertItem(movingToB, Action.EXECUTE, AutomationType.INTERNAL);
                    inputSlot.shrinkStack(total, Action.EXECUTE);
                }
            }
        }
    }

    private void distributeFluid() {
        if (fluidRateA == 0 && fluidRateB == 0 || inputFluidTank.isEmpty()) {
            return;
        } else if (fluidRateA == 0) {
            if (inputFluidTank.getFluidAmount() >= fluidRateB
                    && outputFluidTankB.getNeeded() >= fluidRateB) {
                if (outputFluidTankB.isEmpty()) {
                    outputFluidTankB.setStack(inputFluidTank.getFluid().copyWithAmount(fluidRateB));
                    inputFluidTank.shrinkStack(fluidRateB, Action.EXECUTE);
                } else if (FluidStack.isSameFluidSameComponents(inputFluidTank.getFluid(),
                        outputFluidTankB.getFluid())) {
                    outputFluidTankB.growStack(fluidRateB, Action.EXECUTE);
                    inputFluidTank.shrinkStack(fluidRateB, Action.EXECUTE);
                }
                return;
            }
        } else if (fluidRateB == 0) {
            if (inputFluidTank.getFluidAmount() >= fluidRateA
                    && outputFluidTankA.getNeeded() >= fluidRateA) {
                if (outputFluidTankA.isEmpty()) {
                    outputFluidTankA.setStack(inputFluidTank.getFluid().copyWithAmount(fluidRateA));
                    inputFluidTank.shrinkStack(fluidRateA, Action.EXECUTE);
                } else if (FluidStack.isSameFluidSameComponents(inputFluidTank.getFluid(),
                        outputFluidTankA.getFluid())) {
                    outputFluidTankA.growStack(fluidRateA, Action.EXECUTE);
                    inputFluidTank.shrinkStack(fluidRateA, Action.EXECUTE);
                }
                return;
            }

        } else {
            int total = fluidRateA + fluidRateB;
            if (inputFluidTank.getFluidAmount() >= total) {
                FluidStack movingToA = inputFluidTank.getFluid().copyWithAmount(fluidRateA);
                FluidStack movingToB = movingToA.copyWithAmount(fluidRateB);
                if (outputFluidTankA.insert(movingToA, Action.SIMULATE, AutomationType.INTERNAL).isEmpty()
                        && outputFluidTankB.insert(movingToB, Action.SIMULATE, AutomationType.INTERNAL).isEmpty()) {
                    outputFluidTankA.insert(movingToA, Action.EXECUTE, AutomationType.INTERNAL);
                    outputFluidTankB.insert(movingToB, Action.EXECUTE, AutomationType.INTERNAL);
                    inputFluidTank.shrinkStack(total, Action.EXECUTE);
                }
            }
        }
    }

    private void distributeChemical() {
        if (chemicalRateA == 0 && chemicalRateB == 0 || inputChemicalTank.isEmpty()) {
            return;
        } else if (chemicalRateA == 0) {
            if (inputChemicalTank.getStored() >= chemicalRateB && outputChemicalTankB.getNeeded() >= chemicalRateB) {
                if (outputChemicalTankB.isEmpty()) {
                    outputChemicalTankB.setStack(inputChemicalTank.getStack().copyWithAmount(chemicalRateB));
                    inputChemicalTank.shrinkStack(chemicalRateB, Action.EXECUTE);
                } else if (ChemicalStack.isSameChemical(inputChemicalTank.getStack(), outputChemicalTankB.getStack())) {
                    outputChemicalTankB.growStack(chemicalRateB, Action.EXECUTE);
                    inputChemicalTank.shrinkStack(chemicalRateB, Action.EXECUTE);
                }
            }
            return;
        } else if (chemicalRateB == 0) {
            if (inputChemicalTank.getStored() >= chemicalRateA && outputChemicalTankA.getNeeded() >= chemicalRateA) {
                if (outputChemicalTankA.isEmpty()) {
                    outputChemicalTankA.setStack(inputChemicalTank.getStack().copyWithAmount(chemicalRateA));
                    inputChemicalTank.shrinkStack(chemicalRateA, Action.EXECUTE);
                } else if (ChemicalStack.isSameChemical(inputChemicalTank.getStack(), outputChemicalTankA.getStack())) {
                    outputChemicalTankA.growStack(chemicalRateA, Action.EXECUTE);
                    inputChemicalTank.shrinkStack(chemicalRateA, Action.EXECUTE);
                }
            }
            return;
        } else {
            int total = chemicalRateA + chemicalRateB;
            if (inputChemicalTank.getStored() >= total) {
                ChemicalStack movingToA = inputChemicalTank.getStack().copyWithAmount(chemicalRateA);
                ChemicalStack movingToB = movingToA.copyWithAmount(chemicalRateB);
                if (outputChemicalTankA.insert(movingToA, Action.SIMULATE, AutomationType.INTERNAL).isEmpty()
                        && outputChemicalTankB.insert(movingToB, Action.SIMULATE, AutomationType.INTERNAL).isEmpty()) {
                    outputChemicalTankA.insert(movingToA, Action.EXECUTE, AutomationType.INTERNAL);
                    outputChemicalTankB.insert(movingToB, Action.EXECUTE, AutomationType.INTERNAL);
                    inputChemicalTank.shrinkStack(total, Action.EXECUTE);
                }
            }
        }
    }

    public int getItemRateA() {
        return itemRateA;
    }

    public void setItemRateA(int itemRateA) {
        this.itemRateA = Math.clamp(itemRateA, 0, 4096 - itemRateB);
    }

    public int getItemRateB() {
        return itemRateB;
    }

    public void setItemRateB(int itemRateB) {
        this.itemRateB = Math.clamp(itemRateB, 0, 4096 - itemRateA);
    }

    public int getFluidRateA() {
        return fluidRateA;
    }

    public void setFluidRateA(int fluidRateA) {
        this.fluidRateA = Math.clamp(fluidRateA, 0, 10_000 - fluidRateB);
    }

    public int getFluidRateB() {
        return fluidRateB;
    }

    public void setFluidRateB(int fluidRateB) {
        this.fluidRateB = Math.clamp(fluidRateB, 0, 10_000 - fluidRateA);
    }

    public int getChemicalRateA() {
        return chemicalRateA;
    }

    public void setChemicalRateA(int chemicalRateA) {
        this.chemicalRateA = Math.clamp(chemicalRateA, 0, 10_000 - chemicalRateB);
    }

    public int getChemicalRateB() {
        return chemicalRateB;
    }

    public void setChemicalRateB(int chemicalRateB) {
        this.chemicalRateB = Math.clamp(chemicalRateB, 0, 10_000 - chemicalRateA);
    }

    public IExtendedFluidTank getInputFluidTank() {
        return inputFluidTank;
    }

    public IExtendedFluidTank getOutputFluidTankA() {
        return outputFluidTankA;
    }

    public IExtendedFluidTank getOutputFluidTankB() {
        return outputFluidTankB;
    }

    public IChemicalTank getInputChemicalTank() {
        return inputChemicalTank;
    }

    public IChemicalTank getOutputChemicalTankA() {
        return outputChemicalTankA;
    }

    public IChemicalTank getOutputChemicalTankB() {
        return outputChemicalTankB;
    }

    @Override
    public void addContainerTrackers(MekanismContainer container) {
        super.addContainerTrackers(container);
        container.track(SyncableInt.create(this::getItemRateA, this::setItemRateA));
        container.track(SyncableInt.create(this::getItemRateB, this::setItemRateB));
        container.track(SyncableInt.create(this::getFluidRateA, this::setFluidRateA));
        container.track(SyncableInt.create(this::getFluidRateB, this::setFluidRateB));
        container.track(SyncableInt.create(this::getChemicalRateA, this::setChemicalRateA));
        container.track(SyncableInt.create(this::getChemicalRateB, this::setChemicalRateB));
    }

    public void acceptPacket(int index, int value) {
        if (index == 0) {
            setItemRateA(value);
        } else if (index == 1) {
            setItemRateB(value);
        } else if (index == 2) {
            setFluidRateA(value);
        } else if (index == 3) {
            setFluidRateB(value);
        } else if (index == 4) {
            setChemicalRateA(value);
        } else if (index == 5) {
            setChemicalRateB(value);
        }
    }

    @Override
    public void saveAdditional(@NotNull CompoundTag nbtTags, @NotNull Provider provider) {
        super.saveAdditional(nbtTags, provider);
        nbtTags.putInt("item_rate_a", itemRateA);
        nbtTags.putInt("item_rate_b", itemRateB);
        nbtTags.putInt("fluid_rate_a", fluidRateA);
        nbtTags.putInt("fluid_rate_b", fluidRateB);
        nbtTags.putInt("chemical_rate_a", chemicalRateA);
        nbtTags.putInt("chemical_rate_b", chemicalRateB);
    }

    @Override
    public void loadAdditional(@NotNull CompoundTag nbt, @NotNull Provider provider) {
        super.loadAdditional(nbt, provider);
        NBTUtils.setIntIfPresent(nbt, "item_rate_a", this::setItemRateA);
        NBTUtils.setIntIfPresent(nbt, "item_rate_b", this::setItemRateB);
        NBTUtils.setIntIfPresent(nbt, "fluid_rate_a", this::setFluidRateA);
        NBTUtils.setIntIfPresent(nbt, "fluid_rate_b", this::setFluidRateB);
        NBTUtils.setIntIfPresent(nbt, "chemical_rate_a", this::setChemicalRateA);
        NBTUtils.setIntIfPresent(nbt, "chemical_rate_b", this::setChemicalRateB);
    }

    @Override
    public int getExtraWidth() {
        return 100;
    }

    private static class BasicSlot extends BasicInventorySlot {

        private BasicSlot(BiPredicate<@NotNull ItemStack, @NotNull AutomationType> canExtract,
                BiPredicate<@NotNull ItemStack, @NotNull AutomationType> canInsert,
                Predicate<@NotNull ItemStack> validator, @Nullable IContentsListener listener, int x, int y) {
            super(4096, canExtract, canInsert, validator, listener, x, y);
        }

        private static IInventorySlot input(IContentsListener listener, int x, int y) {
            return new BasicSlot(ConstantPredicates.notExternal(), ConstantPredicates.alwaysTrueBi(),
                    ConstantPredicates.alwaysTrue(), listener, x, y);
        }

        private static IInventorySlot output(IContentsListener listener, int x, int y) {
            return new BasicSlot(ConstantPredicates.alwaysTrueBi(),
                    ConstantPredicates.notExternal(), ConstantPredicates.alwaysTrue(), listener, x, y);
        }

    }

}
