package takenokoshi.mekal.common.upgrade;

import java.util.List;

import mekanism.common.tile.component.ITileComponent;
import mekanism.common.tile.interfaces.IRedstoneControl;
import mekanism.common.upgrade.IUpgradeData;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;

public class BaseUpgradeData implements IUpgradeData {
    public final boolean redstone;
    public final IRedstoneControl.RedstoneControl controlType;
    public final int[] progress;
    public final boolean sorting;
    public final CompoundTag components;

    public BaseUpgradeData(HolderLookup.Provider provider, boolean redstone,
            IRedstoneControl.RedstoneControl controlType, int operatingTicks, List<ITileComponent> components) {
        this(provider, redstone, controlType, new int[] { operatingTicks }, false, components);
    }

    public BaseUpgradeData(HolderLookup.Provider provider, boolean redstone,
            IRedstoneControl.RedstoneControl controlType, int[] progress,
            boolean sorting, List<ITileComponent> components) {
        this.redstone = redstone;
        this.controlType = controlType;
        this.progress = progress;
        this.sorting = sorting;
        this.components = new CompoundTag();
        for (ITileComponent component : components) {
            component.write(this.components, provider);
        }
    }
}
