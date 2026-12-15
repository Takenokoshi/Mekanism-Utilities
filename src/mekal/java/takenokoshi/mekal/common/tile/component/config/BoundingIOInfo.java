package takenokoshi.mekal.common.tile.component.config;

import java.util.List;

import mekanism.api.chemical.IChemicalTank;
import mekanism.api.energy.IEnergyContainer;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.api.heat.IHeatCapacitor;
import mekanism.api.inventory.IInventorySlot;

// Capabilityで公開する際、inputとoutputを個別に公開する手段がない為コンテナは単一のリストで管理する。
// 実際にはタンク側が mekanism.api.AutomationTypeに基づく判定で弾いてくれるため問題は無い
// 自動搬入出においては個別にチェックをかける予定
public record BoundingIOInfo<CONTAINER>(boolean canInput, boolean canOutput,
        List<CONTAINER> containers) {

    public static <CONTAINER> BoundingIOInfo<CONTAINER> input(
            List<CONTAINER> inputContainers) {
        return new BoundingIOInfo<>(true, false, inputContainers);
    }

    public static <CONTAINER> BoundingIOInfo<CONTAINER> output(
            List<CONTAINER> outputContainers) {
        return new BoundingIOInfo<>(false, true, outputContainers);
    }

    public static <CONTAINER> BoundingIOInfo<CONTAINER> inputOutput(
            List<CONTAINER> containers) {
        return new BoundingIOInfo<>(true, true, containers);
    }

    public static final BoundingIOInfo<IEnergyContainer> ENERGY_NONE = new BoundingIOInfo<>(false, false, List.of());
    public static final BoundingIOInfo<IExtendedFluidTank> FLUID_NONE = new BoundingIOInfo<>(false, false, List.of());
    public static final BoundingIOInfo<IChemicalTank> CHEMICAL_NONE = new BoundingIOInfo<>(false, false, List.of());
    public static final BoundingIOInfo<IInventorySlot> ITEM_NONE = new BoundingIOInfo<>(false, false, List.of());
    public static final BoundingIOInfo<IHeatCapacitor> HEAT_NONE = new BoundingIOInfo<>(false, false, List.of());
}
