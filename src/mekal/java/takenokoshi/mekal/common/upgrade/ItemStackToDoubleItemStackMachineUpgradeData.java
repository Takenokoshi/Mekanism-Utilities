package takenokoshi.mekal.common.upgrade;

import java.util.List;

import mekanism.api.energy.IEnergyContainer;
import mekanism.api.inventory.IInventorySlot;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.InputInventorySlot;
import mekanism.common.inventory.slot.OutputInventorySlot;
import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.interfaces.IRedstoneControl.RedstoneControl;
import mekanism.common.upgrade.MachineUpgradeData;
import net.minecraft.core.HolderLookup.Provider;

public class ItemStackToDoubleItemStackMachineUpgradeData extends MachineUpgradeData {

    public final IInventorySlot[] extraOutputSlots;

    public ItemStackToDoubleItemStackMachineUpgradeData(Provider provider, boolean redstone,
            RedstoneControl controlType,
            IEnergyContainer energyContainer, int operatingTicks, EnergyInventorySlot energySlot,
            InputInventorySlot inputSlot, OutputInventorySlot outputSlot, IInventorySlot extraOutputSlot,
            List<ITileComponent> components) {
        super(provider, redstone, controlType, energyContainer, operatingTicks, energySlot, inputSlot, outputSlot,
                components);
        this.extraOutputSlots = new IInventorySlot[] { extraOutputSlot };
    }

    public ItemStackToDoubleItemStackMachineUpgradeData(Provider provider, boolean redstone,
            RedstoneControl controlType,
            IEnergyContainer energyContainer, int[] progress, EnergyInventorySlot energySlot,
            List<IInventorySlot> inputSlots, List<IInventorySlot> outputSlots, IInventorySlot[] extraOutputSlots,
            boolean sorting, List<ITileComponent> components) {
        super(provider, redstone, controlType, energyContainer, progress, energySlot, inputSlots, outputSlots, sorting,
                components);
        this.extraOutputSlots = extraOutputSlots;
    }

}
