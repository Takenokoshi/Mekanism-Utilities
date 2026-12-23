package takenokoshi.mekut.common;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import mekanism.common.lib.Version;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import takenokoshi.mekal.common.RecipeTypeReloadListener;
import takenokoshi.mekut.common.capabilities.MekUtCapabilities;
import takenokoshi.mekut.common.network.MekUtPacketHandler;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.registries.MekUtBlocks;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtCreativeTabs;
import takenokoshi.mekut.common.registries.MekUtCustomIngredientTypes;
import takenokoshi.mekut.common.registries.MekUtFluids;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.common.registries.MekUtParticleTypes;
import takenokoshi.mekut.common.registries.MekUtRecipeSerializersInternal;

@SuppressWarnings("unused")
@Mod(value = MekUt.MODID)
public class MekUt {
    public static final String MODID = "mekut";
    private static MekUt instance;

    public static final Logger LOGGER = LogUtils.getLogger();

    private RecipeTypeReloadListener recipeCacheManager;
    public final Version versionNumber;
    private final MekUtPacketHandler packetHandler;

    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    public MekUt(IEventBus modEventBus, ModContainer modContainer) {
        versionNumber = new Version(modContainer);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, this::addReloadListenersLowest);
        modEventBus.addListener(EventPriority.HIGH, MekUtCapabilities::registerProxyableCapabilities);
        modEventBus.addListener(MekUtCapabilities::registerCapabilities);
        modEventBus.addListener(this::commonSetup);
        addRegistrationListeners(modEventBus);
        this.packetHandler = new MekUtPacketHandler(modEventBus, versionNumber);

        instance = this;
    }

    private void addRegistrationListeners(IEventBus modEventBus) {
        MekUtChemicals.CHEMICALS.register(modEventBus);
        MekUtFluids.FLUIDS.register(modEventBus);
        MekUtMachines.MACHINES.register(modEventBus);
        MekUtBlocks.BLOCKS.register(modEventBus);
        MekUtItems.ITEMS.register(modEventBus);
        MekUtCustomIngredientTypes.INGREDIENT_TYPES.register(modEventBus);
        MekUtRecipeType.RECIPE_TYPES.register(modEventBus);
        MekUtRecipeSerializersInternal.RECIPE_SERIALIZERS.register(modEventBus);
        MekUtCreativeTabs.CREATIVE_TABS.register(modEventBus);
        MekUtParticleTypes.PARTICLE_TYPES.register(modEventBus);
    }

    public void setRecipeCacheManager(RecipeTypeReloadListener recipeCacheManager) {
        if (this.recipeCacheManager != null) {
            return;
        }
        this.recipeCacheManager = recipeCacheManager;
    }

    public RecipeTypeReloadListener getRecipeCacheManager() {
        return recipeCacheManager;
    }

    private void addReloadListenersLowest(AddReloadListenerEvent event) {
        event.addListener(getRecipeCacheManager());
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        setRecipeCacheManager(new RecipeTypeReloadListener(MekUtRecipeType.RECIPE_TYPES));
    }

    public static MekUtPacketHandler packetHandler() {
        return instance.packetHandler;
    }
}
