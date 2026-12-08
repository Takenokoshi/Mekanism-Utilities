package takenokoshi.mekal.common;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import mekanism.api.chemical.IChemicalTank;
import mekanism.common.lib.Version;
import mekanism.common.tile.component.config.DataType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import takenokoshi.mekal.common.network.MekALPacketHandler;
import takenokoshi.mekal.common.registries.MekALRecipeSerializersInternal;
import takenokoshi.mekal.common.util.MekALFluidUtils;
import takenokoshi.mekal.common.util.MekALUpgradeUtils;

@Mod(value = MekAL.MODID)
public class MekAL {
    public static final String MODID = "mekal";
    private static MekAL instance;

    public static final Logger LOGGER = LogUtils.getLogger();

    public final Version versionNumber;
    private final MekALPacketHandler packetHandler;

    public MekAL(IEventBus modEventBus, ModContainer modContainer) {
        versionNumber = new Version(modContainer);
        MekALRecipeSerializersInternal.RECIPE_SERIALIZERS.register(modEventBus);
        this.packetHandler = new MekALPacketHandler(modEventBus, versionNumber);
        instance = this;

        MekALFluidUtils.registerCompats();
        MekALUpgradeUtils.registerCompats();
    }

    public static MekALPacketHandler packetHandler() {
        return instance.packetHandler;
    }

    /**
     * Ejector用
     */
    public static BiPredicate<DataType, IChemicalTank> convertPredicate(
            Predicate<IChemicalTank> predicate) {
        return predicate == null ? null : (dataType, tank) -> predicate.test(tank);
    }
}
