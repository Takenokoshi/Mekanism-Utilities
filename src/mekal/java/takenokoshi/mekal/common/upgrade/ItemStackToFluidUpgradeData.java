package takenokoshi.mekal.common.upgrade;

import java.util.List;

import mekanism.api.energy.IEnergyContainer;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.interfaces.IRedstoneControl.RedstoneControl;
import net.minecraft.core.HolderLookup.Provider;

public class ItemStackToFluidUpgradeData extends BaseUpgradeData {

    public final IEnergyContainer energyContainer;
    public final EnergyInventorySlot energySlot;
    public final IInventorySlot[] inputSlots;
    public final IExtendedFluidTank[] outputTanks;
    public final IInventorySlot fluidSlot;
    public final IInventorySlot outputSlot;

    public ItemStackToFluidUpgradeData(Provider provider, boolean redstone, RedstoneControl controlType,
            IEnergyContainer energyContainer, int operatingTicks, EnergyInventorySlot energySlot,
            IInventorySlot inputSlot, IExtendedFluidTank outputTank, IInventorySlot fluidSlot,
            IInventorySlot outputSlot,
            List<ITileComponent> components) {
        this(provider, redstone, controlType, energyContainer, new int[] { operatingTicks }, energySlot,
                new IInventorySlot[] { inputSlot }, new IExtendedFluidTank[] { outputTank }, fluidSlot, outputSlot,
                false,
                components);
    }

    public ItemStackToFluidUpgradeData(Provider provider, boolean redstone, RedstoneControl controlType,
            IEnergyContainer energyContainer, int[] progress, EnergyInventorySlot energySlot,
            IInventorySlot[] inputSlots, IExtendedFluidTank[] outputTanks, IInventorySlot fluidSlot,
            IInventorySlot outputSlot,
            boolean sorting, List<ITileComponent> components) {
        super(provider, redstone, controlType, progress, sorting, components);
        this.energyContainer = energyContainer;
        this.energySlot = energySlot;
        this.inputSlots = inputSlots;
        this.outputTanks = outputTanks;
        this.fluidSlot = fluidSlot;
        this.outputSlot = outputSlot;
    }
}
