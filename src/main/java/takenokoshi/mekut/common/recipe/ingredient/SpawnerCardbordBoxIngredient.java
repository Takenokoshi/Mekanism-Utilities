package takenokoshi.mekut.common.recipe.ingredient;

import java.util.stream.Stream;

import com.mojang.serialization.MapCodec;

import mekanism.common.attachments.BlockData;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismDataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;
import takenokoshi.mekut.common.registries.MekUtCustomIngredientTypes;

public class SpawnerCardbordBoxIngredient implements ICustomIngredient {

    public static final SpawnerCardbordBoxIngredient INSTANCE = new SpawnerCardbordBoxIngredient();

    public static final MapCodec<SpawnerCardbordBoxIngredient> MAP_CODEC = MapCodec.unit(() -> INSTANCE);

    public static final StreamCodec<RegistryFriendlyByteBuf, SpawnerCardbordBoxIngredient> STREAM_CODEC = StreamCodec
            .unit(INSTANCE);

    private SpawnerCardbordBoxIngredient() {
    }

    @Override
    public Stream<ItemStack> getItems() {
        BlockData blockData = new BlockData(Blocks.SPAWNER.defaultBlockState(), null);
        ItemStack itemStack = new ItemStack(MekanismBlocks.CARDBOARD_BOX, 1);
        itemStack.set(MekanismDataComponents.BLOCK_DATA, blockData);
        return Stream.of(itemStack);
    }

    @Override
    public IngredientType<?> getType() {
        return MekUtCustomIngredientTypes.SPAWNER_CARDBORD_BOX.value();
    }

    @Override
    public boolean isSimple() {
        return false;
    }

    @Override
    public boolean test(ItemStack stack) {
        if (!stack.is(MekanismBlocks.CARDBOARD_BOX.getItemHolder())) {
            return false;
        }
        BlockData blockData = stack.get(MekanismDataComponents.BLOCK_DATA.value());
        if (blockData == null) {
            return false;
        }
        if (blockData.blockState().getBlock() != Blocks.SPAWNER) {
            return false;
        }
        return true;
    }

}
