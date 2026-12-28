package takenokoshi.mekal.mixin.mekanism_empowered;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import dev.lapis256.mekanism_empowered.client.gui.element.button.SideInserterButton;
import mekanism.api.RelativeSide;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import takenokoshi.mekal.common.tile.interfaces.IBoundingSideConfig;

@Mixin(value = { SideInserterButton.class }, remap = false)
public abstract class SideInserterButtonMixin {

    @Shadow
    @Final
    private TileEntityMekanism tile;

    @Shadow
    @Final
    private RelativeSide slotPos;

    @Inject(method = "getOtherBlockItem", at = @At("HEAD"), cancellable = true, remap = false)
    private void mekut$replaceOtherBlockItem(CallbackInfoReturnable<ItemStack> cir) {
        if (!(tile instanceof IBoundingSideConfig boundingSideConfig)) {
            return;
        }

        Level level = boundingSideConfig.getLevel();
        if (level == null) {
            return;
        }

        Direction facing = tile.getDirection();
        Direction globalSide = slotPos.getDirection(facing);

        BlockPos otherBlockPos = boundingSideConfig
                .getRelativeOffset(slotPos)
                .getPos(tile.getBlockPos(), facing)
                .relative(globalSide);

        BlockState blockState = level.getBlockState(otherBlockPos);

        if (blockState.isAir()) {
            cir.setReturnValue(ItemStack.EMPTY);
            return;
        }

        BlockHitResult hitResult = new BlockHitResult(
                otherBlockPos.getCenter().relative(globalSide.getOpposite(), 0.5),
                globalSide.getOpposite(),
                otherBlockPos,
                false);

        cir.setReturnValue(blockState.getCloneItemStack(
                hitResult,
                level,
                otherBlockPos,
                Minecraft.getInstance().player));
    }
}