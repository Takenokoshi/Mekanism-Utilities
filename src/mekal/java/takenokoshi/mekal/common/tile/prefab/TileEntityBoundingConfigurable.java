package takenokoshi.mekal.common.tile.prefab;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.common.capabilities.Capabilities;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.interfaces.IBoundingBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapability;
import takenokoshi.mekal.common.tile.component.BoundingTileComponentConfig;
import takenokoshi.mekal.common.tile.component.config.BoundingIOInfo;

public abstract class TileEntityBoundingConfigurable extends TileEntityMekanism implements IBoundingBlock {

    protected final BoundingTileComponentConfig configComponent;

    public TileEntityBoundingConfigurable(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        this.configComponent = createConfigComponent();
        addComponent(configComponent);
    }

    @NotNull
    protected abstract BoundingTileComponentConfig createConfigComponent();

    public BoundingTileComponentConfig getConfigComponent() {
        return configComponent;
    }

    @Override
    public boolean isOffsetCapabilityDisabled(@NotNull BlockCapability<?, @Nullable Direction> capability,
            Direction side, @NotNull Vec3i offset) {
        String portName = configComponent.getPortNameIfPresent(side, offset);
        if (portName == null) {
            return true;
        }
        BoundingIOInfo<?> info = configComponent.getInfoByCapability(capability, portName);
        if (info == null) {
            return true;
        }
        return !info.canInput() && !info.canOutput();
    }

    @Override
    public <T> @Nullable T getOffsetCapabilityIfEnabled(@NotNull BlockCapability<T, @Nullable Direction> capability,
            Direction side, @NotNull Vec3i offset) {
        String portName = configComponent.getPortNameIfPresent(side, offset);
        if (portName == null) {
            return null;
        }
        // 以下、作成途中
        if (capability == Capabilities.ENERGY.block()) {

        }
        return IBoundingBlock.super.getOffsetCapabilityIfEnabled(capability, side, offset);
    }

}
