package takenokoshi.mekut.common.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.states.BlockStateHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public enum MekUtTier {
    BASIC_STANDARD(4, "basic_standard"),
    ADVANCED_EXTENDED(6, "advanced_extended"),
    ELITE_PRECISION(8, "elite_precision"),
    ULTIMATE_MULTILAYER(10, "ultimate_multilayer"),
    ;

    public final int factoryProcesses;
    public final String name;

    private MekUtTier(int factoryProcesses, String name) {
        this.factoryProcesses = factoryProcesses;
        this.name = name;
    }

    public AttributeMekUtTier attribute() {
        return new AttributeMekUtTier(this);
    }

    public static record AttributeMekUtTier(MekUtTier tier) implements Attribute {
    }

    public static class AttributeMekUtUpgradeable implements Attribute {

        public final Set<MekUtTier> toTiersSupported;
        @Nullable
        public final MekUtTier fromTier;
        public final Function<MekUtTier, Supplier<Block>> upgradeBlock;

        public AttributeMekUtUpgradeable(Set<MekUtTier> toTiersSupported, MekUtTier fromTier,
                Function<MekUtTier, Supplier<Block>> upgradeBlock) {
            this.toTiersSupported = toTiersSupported;
            this.fromTier = fromTier;
            this.upgradeBlock = upgradeBlock;
        }

        @NotNull
        public BlockState upgradeResult(@NotNull BlockState current, MekUtTier toTier) {
            return BlockStateHelper.copyStateData(current, upgradeBlock.apply(toTier).get().defaultBlockState());
        }

    }

    public static AttributeMekUtUpgradeable createAttributeUpgradeable(@Nullable MekUtTier fromTier,
            Map<MekUtTier, ? extends Supplier<Block>> factoryMap) {
        List<MekUtTier> toTiersSupported = new ArrayList<>();
        if (fromTier == ULTIMATE_MULTILAYER) {
            return null;
        } else if (fromTier == ELITE_PRECISION) {
            toTiersSupported.add(ULTIMATE_MULTILAYER);
        } else if (fromTier == ADVANCED_EXTENDED) {
            toTiersSupported.add(ELITE_PRECISION);
            toTiersSupported.add(ULTIMATE_MULTILAYER);
        } else if (fromTier == BASIC_STANDARD) {
            toTiersSupported.add(ADVANCED_EXTENDED);
            toTiersSupported.add(ELITE_PRECISION);
            toTiersSupported.add(ULTIMATE_MULTILAYER);
        } else if (fromTier == null) {
            toTiersSupported.add(BASIC_STANDARD);
            toTiersSupported.add(ADVANCED_EXTENDED);
            toTiersSupported.add(ELITE_PRECISION);
            toTiersSupported.add(ULTIMATE_MULTILAYER);
        }
        return new AttributeMekUtUpgradeable(Set.copyOf(toTiersSupported), fromTier, factoryMap::get);
    }
}
