package takenokoshi.mekal.coremod;

import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import cpw.mods.modlauncher.api.ITransformer;
import mekanism.api.chemical.IChemicalTank;
import mekanism.common.tile.component.config.DataType;
import net.neoforged.neoforgespi.coremod.ICoreMod;

public class MekALCoreMod implements ICoreMod {

    private static final Logger LOGGER = LogUtils.getLogger();

    public MekALCoreMod() {
        LOGGER.info("[MekAL Coremod] Initialized!");
    }

    @Override
    public Iterable<? extends ITransformer<?>> getTransformers() {
        LOGGER.info("[MekAL Coremod] getTransformers() called!");
        return List.of(new ITransformer<?>[] {
                new MekanismRecipeTypeTransformer(),
                new TileComponentEjectorTransformer(),
        });
    }

    /**
     * Ejector用
     */
    public static BiPredicate<DataType, IChemicalTank> convertPredicate(
            Predicate<IChemicalTank> predicate) {
        return predicate == null ? null : (dataType, tank) -> predicate.test(tank);
    }

}
