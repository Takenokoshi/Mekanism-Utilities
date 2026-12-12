package takenokoshi.mekal.common.upgrade;

import java.util.List;

import mekanism.api.energy.IEnergyContainer;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.interfaces.IRedstoneControl.RedstoneControl;
import net.minecraft.core.HolderLookup.Provider;

public class FluidToItemStackMachineUpgradeData extends BaseUpgradeData {
    public final IEnergyContainer energyContainer;
    public final EnergyInventorySlot energySlot;
    public final IExtendedFluidTank[] inputTanks;
    public final IInventorySlot[] outputSlots;

    public FluidToItemStackMachineUpgradeData(Provider provider, boolean redstone, RedstoneControl controlType,
            IEnergyContainer energyContainer, int[] progress, EnergyInventorySlot energySlot,
            IExtendedFluidTank[] inputTanks, IInventorySlot[] outputSlots, boolean sorting,
            List<ITileComponent> components) {
        super(provider, redstone, controlType, progress, sorting, components);
        this.energyContainer = energyContainer;
        this.energySlot = energySlot;
        this.inputTanks = inputTanks;
        this.outputSlots = outputSlots;
    }

    public FluidToItemStackMachineUpgradeData(Provider provider, boolean redstone, RedstoneControl controlType,
            IEnergyContainer energyContainer, int operatingTicks, EnergyInventorySlot energySlot,
            IExtendedFluidTank inputTank, IInventorySlot outputSlot,
            List<ITileComponent> components) {
        super(provider, redstone, controlType, operatingTicks, components);
        this.energyContainer = energyContainer;
        this.energySlot = energySlot;
        this.inputTanks = new IExtendedFluidTank[] { inputTank };
        this.outputSlots = new IInventorySlot[] { outputSlot };
    }

}
