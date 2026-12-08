package takenokoshi.mekal.coremod;

import java.util.List;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import cpw.mods.modlauncher.api.ITransformer;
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

}
