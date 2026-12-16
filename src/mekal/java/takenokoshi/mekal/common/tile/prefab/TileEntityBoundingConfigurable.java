package takenokoshi.mekal.common.tile.prefab;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.common.capabilities.Capabilities;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapability;
import takenokoshi.mekal.common.tile.component.BoundingTileComponentConfig;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfiguration;

/** Indev not completed */
public abstract class TileEntityBoundingConfigurable extends TileEntityMekanism implements IBoundingSideConfiguration {

    protected final BoundingTileComponentConfig configComponent;

    public TileEntityBoundingConfigurable(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
        this.configComponent = createConfigComponent();
        addComponent(configComponent);
    }

    @NotNull
    protected abstract BoundingTileComponentConfig createConfigComponent();

    @Override
    public BoundingTileComponentConfig getConfigComponent() {
        return configComponent;
    }

    @Override
    public <T> @Nullable T getOffsetCapabilityIfEnabled(@NotNull BlockCapability<T, @Nullable Direction> capability,
            Direction side, @NotNull Vec3i offset) {
        String portName = configComponent.getPortNameIfPresent(side, offset);
        if (portName == null) {
            return null;
        }
        // 以下、作成途中
        if (capability == Capabilities.ENERGY.block() && energyHandlerManager != null) {
            return energyHandlerManager.resolve(capability, side);
        }
        return IBoundingSideConfiguration.super.getOffsetCapabilityIfEnabled(capability, side, offset);
    }

}
