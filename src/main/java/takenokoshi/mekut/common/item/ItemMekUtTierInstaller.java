package takenokoshi.mekut.common.item;

import java.util.Optional;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.api.MekanismAPITags;
import mekanism.api.security.IBlockSecurityUtils;
import mekanism.common.block.BlockBounding;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.attribute.AttributeHasBounding;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.interfaces.ITierUpgradable;
import mekanism.common.tile.interfaces.ITileDirectional;
import mekanism.common.upgrade.IUpgradeData;
import mekanism.common.util.WorldUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.tier.MekUtTier;

public class ItemMekUtTierInstaller extends Item {

    @Nullable
    private final MekUtTier fromTier;

    @NotNull
    private final MekUtTier toTier;

    public ItemMekUtTierInstaller(Properties properties,
            MekUtTier fromTier, MekUtTier toTier) {
        super(properties);
        this.fromTier = fromTier;
        this.toTier = toTier;
    }

    public MekUtTier getFromTier() {
        return fromTier;
    }

    public MekUtTier getToTier() {
        return toTier;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        Level world = context.getLevel();
        if (player == null) {
            return InteractionResult.PASS;
        }
        BlockPos pos = context.getClickedPos();
        BlockState state = world.getBlockState(pos);
        if (state.is(MekanismBlocks.BOUNDING_BLOCK)) {
            BlockPos mainPos = BlockBounding.getMainBlockPos(world, pos);
            if (mainPos != null) {
                pos = mainPos;
                state = world.getBlockState(mainPos);
            }
        }
        if (!IBlockSecurityUtils.INSTANCE.canAccessOrDisplayError(player, world, pos)
                || state.is(MekanismAPITags.Blocks.BLACKLIST_INSTALLER_UPGRADEABLE)) {
            return InteractionResult.FAIL;
        } else if (world.isClientSide()) {
            return InteractionResult.PASS;
        }
        Holder<Block> block = state.getBlockHolder();
        MekUtTier.AttributeMekUtUpgradeable upgradeableBlock = Attribute.get(block,
                MekUtTier.AttributeMekUtUpgradeable.class);
        if (upgradeableBlock == null
                || upgradeableBlock.fromTier != this.fromTier
                || !upgradeableBlock.toTiersSupported.contains(this.toTier)) {
            return InteractionResult.PASS;
        }
        BlockState upgradeState = upgradeableBlock.upgradeResult(state, toTier);
        if (state == upgradeState) {
            return InteractionResult.PASS;
        }
        BlockEntity tile = WorldUtils.getTileEntity(world, pos);
        if (!(tile instanceof ITierUpgradable tierUpgradable)) {
            return InteractionResult.PASS;
        }
        if (tile instanceof TileEntityMekanism tileMek && !tileMek.playersUsing.isEmpty()) {
            return InteractionResult.FAIL;
        }
        IUpgradeData upgradeData = tierUpgradable.getUpgradeData(world.registryAccess());
        if (upgradeData == null) {
            if (tierUpgradable.canBeUpgraded()) {
                MekUt.LOGGER.warn(
                        "Got no upgrade data for block {} at position: {} in {} but it said it would be able to provide some.",
                        block, pos, world.dimension().location());
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        }
        AttributeHasBounding upgradeBounding = Attribute.get(upgradeState, AttributeHasBounding.class);
        if (upgradeBounding != null
                && !upgradeBounding.handle(world, pos, upgradeState, pos, (level, boundingPos, mainPos) -> {
                    Optional<BlockState> blockState = WorldUtils.getBlockState(level, boundingPos);
                    if (blockState.isPresent()) {
                        BlockState boundingCurrentState = blockState.get();
                        if (boundingCurrentState.canBeReplaced()) {
                            return true;
                        } else if (boundingCurrentState.is(MekanismBlocks.BOUNDING_BLOCK)) {
                            return mainPos.equals(BlockBounding.getMainBlockPos(level, boundingPos));
                        }
                    }
                    return false;
                })) {
            return InteractionResult.FAIL;
        }
        if (!world.setBlockAndUpdate(pos, upgradeState)) {
            MekUt.LOGGER.warn("Error upgrading block at position: {} in {}.", pos, world.dimension().location());
            return InteractionResult.FAIL;
        }
        if (upgradeBounding != null) {
            upgradeBounding.placeBoundingBlocks(world, pos, upgradeState);
        }
        TileEntityMekanism upgradedTile = WorldUtils.getTileEntity(TileEntityMekanism.class, world, pos);
        if (upgradedTile == null) {
            MekUt.LOGGER.warn(
                    "Error upgrading block at position: {} in {}. Expected a mekanism block as the result.",
                    pos, world.dimension().location());
            return InteractionResult.FAIL;
        }
        if (tile instanceof ITileDirectional directional && directional.isDirectional()) {
            upgradedTile.setFacing(directional.getDirection(), false);
        }
        upgradedTile.parseUpgradeData(world.registryAccess(), upgradeData);
        upgradedTile.resyncMasterToBounding();
        upgradedTile.sendUpdatePacket();
        upgradedTile.setChanged();
        upgradedTile.invalidateCapabilitiesFull();
        if (!player.isCreative()) {
            context.getItemInHand().shrink(1);
        }
        return InteractionResult.CONSUME;
    }

}
