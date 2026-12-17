package takenokoshi.mekal.mixin.mekanism;

import java.util.function.Supplier;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import mekanism.api.RelativeSide;
import mekanism.api.text.EnumColor;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.button.SideDataButton;
import mekanism.client.gui.element.button.SideDataButton.SideDataPacketCreator;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.component.config.DataType;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;

@Mixin(value = { SideDataButton.class }, remap = false)
public abstract class SideDataButtonMixin {

    @Shadow
    @Final
    private TileEntityMekanism tile;
    @Shadow
    @Final
    @Mutable
    private ItemStack otherBlockItem;

    @Inject(method = { "<init>" }, at = { @At("RETURN") })
    private void mekal$modifyOtherBlockItem(IGuiWrapper gui, int x, int y, RelativeSide slotPos,
            Supplier<DataType> dataTypeSupplier, Supplier<EnumColor> colorSupplier,
            TileEntityMekanism tile, SideDataPacketCreator packetCreator, boolean displayDataType, CallbackInfo ci) {
        if (this.tile instanceof IBoundingSideConfig boundingSideConfig) {
            Level tileWorld = boundingSideConfig.getLevel();
            if (tileWorld != null) {
                Direction tileFacing = tile.getDirection();
                Direction globalSide = slotPos.getDirection(tileFacing);
                BlockPos otherBlockPos = boundingSideConfig
                        .getRelativeOffset(slotPos)
                        .getPos(tile.getBlockPos(), tileFacing)
                        .relative(slotPos.getDirection(tileFacing));
                BlockState blockOnSide = tileWorld.getBlockState(otherBlockPos);
                if (!blockOnSide.isAir()) {
                    otherBlockItem = blockOnSide.getCloneItemStack(
                            new BlockHitResult(otherBlockPos.getCenter().relative(globalSide.getOpposite(), 0.5),
                                    globalSide.getOpposite(), otherBlockPos, false),
                            tileWorld, otherBlockPos, Minecraft.getInstance().player);
                } else {
                    otherBlockItem = ItemStack.EMPTY;
                }
            }
        }
    }
}
