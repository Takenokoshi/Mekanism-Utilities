package takenokoshi.mekal.common.upgrade;

import java.util.List;

import mekanism.api.chemical.IChemicalTank;
import mekanism.api.energy.IEnergyContainer;
import mekanism.api.inventory.IInventorySlot;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.interfaces.IRedstoneControl.RedstoneControl;
import net.minecraft.core.HolderLookup.Provider;

public class ItemStackToChemicalUpgradeData extends BaseUpgradeData {
    public final IEnergyContainer energyContainer;
    public final EnergyInventorySlot energySlot;
    public final IInventorySlot[] inputSlots;
    public final IChemicalTank[] outputTanks;
    public final IInventorySlot chemicalSlot;

    public ItemStackToChemicalUpgradeData(Provider provider, boolean redstone, RedstoneControl controlType,
            IEnergyContainer energyContainer, int operatingTicks, EnergyInventorySlot energySlot,
            IInventorySlot inputSlot, IChemicalTank outputTank, IInventorySlot chemicalSlot,
            List<ITileComponent> components) {
        this(provider, redstone, controlType, energyContainer, new int[] { operatingTicks }, energySlot,
                new IInventorySlot[] { inputSlot }, new IChemicalTank[] { outputTank }, chemicalSlot, false,
                components);
    }

    public ItemStackToChemicalUpgradeData(Provider provider, boolean redstone, RedstoneControl controlType,
            IEnergyContainer energyContainer, int[] progress, EnergyInventorySlot energySlot,
            IInventorySlot[] inputSlots, IChemicalTank[] outputTanks, IInventorySlot chemicalSlot,
            boolean sorting, List<ITileComponent> components) {
        super(provider, redstone, controlType, progress, sorting, components);
        this.energyContainer = energyContainer;
        this.energySlot = energySlot;
        this.inputSlots = inputSlots;
        this.outputTanks = outputTanks;
        this.chemicalSlot = chemicalSlot;
    }

}
