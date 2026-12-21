package takenokoshi.mekut.common.tile.multiblock;

import org.jetbrains.annotations.NotNull;

import mekanism.api.Action;
import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.fluid.IExtendedFluidTank;
import mekanism.common.attachments.containers.ContainerType;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.capabilities.heat.CachedAmbientTemperature;
import mekanism.common.capabilities.holder.fluid.IFluidTankHolder;
import mekanism.common.capabilities.holder.heat.IHeatCapacitorHolder;
import mekanism.common.tile.multiblock.TileEntityThermalEvaporationBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

/**
 * Some methods & field were copied from
 * https://github.com/mekanism/Mekanism/blob/1.21.x/src/main/java/mekanism/common/tile/multiblock/TileEntityThermalEvaporationValve.java
 * 
 * 
 * TileEntityThermalEvaporationEjectingValve
 * 
 * Indev
 */
public class TileEntityThermalEvaporationEjectingValve extends TileEntityThermalEvaporationBlock {

    private BlockCapabilityCache<IFluidHandler, Direction> capabilityCache;

    public TileEntityThermalEvaporationEjectingValve(Holder<Block> provider, BlockPos pos, BlockState state) {
        super(provider, pos, state);
    }

    @Override
    protected boolean onUpdateServer() {
        boolean sendUpdatePacket = super.onUpdateServer();
        if (capabilityCache == null) {
            if (getLevel() instanceof ServerLevel serverLevel) {
                Direction dir = getDirection();
                capabilityCache = BlockCapabilityCache.create(Capabilities.FLUID.block(), serverLevel,
                        getBlockPos().relative(dir), dir.getOpposite());
            } else {
                return sendUpdatePacket;
            }
        }
        IFluidHandler fluidHandler = capabilityCache.getCapability();
        if (fluidHandler == null) {
            return sendUpdatePacket;
        }
        IExtendedFluidTank outputTank = getMultiblock().outputTank;
        FluidStack stack = outputTank.extract(Integer.MAX_VALUE, Action.SIMULATE, AutomationType.INTERNAL);
        if (stack.isEmpty()) {
            return sendUpdatePacket;
        }
        int toFill = fluidHandler.fill(stack, FluidAction.SIMULATE);

        stack = outputTank.extract(toFill, Action.EXECUTE, AutomationType.INTERNAL);
        fluidHandler.fill(stack, FluidAction.EXECUTE);
        return sendUpdatePacket;
    }

    @NotNull
    @Override
    protected IFluidTankHolder getInitialFluidTanks(IContentsListener listener) {
        return side -> getMultiblock().getFluidTanks(side);
    }

    @NotNull
    @Override
    protected IHeatCapacitorHolder getInitialHeatCapacitors(IContentsListener listener,
            CachedAmbientTemperature ambientTemperature) {
        return side -> getMultiblock().getHeatCapacitors(side);
    }

    @Override
    public boolean persists(ContainerType<?, ?, ?> type) {
        if (type == ContainerType.FLUID || type == ContainerType.HEAT) {
            return false;
        }
        return super.persists(type);
    }

    @NotNull
    @Override
    public FluidStack insertFluid(int tank, @NotNull FluidStack stack, Direction side, @NotNull Action action) {
        return handleValves(stack, action, super.insertFluid(tank, stack, side, action));
    }

    @NotNull
    @Override
    public FluidStack insertFluid(@NotNull FluidStack stack, Direction side, @NotNull Action action) {
        return handleValves(stack, action, super.insertFluid(stack, side, action));
    }

    private FluidStack handleValves(@NotNull FluidStack stack, @NotNull Action action, @NotNull FluidStack remainder) {
        if (action.execute() && remainder.getAmount() < stack.getAmount()) {
            getMultiblock().triggerValveTransfer(this);
        }
        return remainder;
    }

    @Override
    public int getRedstoneLevel() {
        return getMultiblock().getCurrentRedstoneLevel();
    }

}
