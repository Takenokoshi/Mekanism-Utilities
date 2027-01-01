package takenokoshi.mekut.client;

import java.util.ArrayList;
import java.util.List;

import mekanism.client.ClientRegistrationUtil;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import takenokoshi.mekal.client.gui.factory.GuiFluidToItemStackFactory;
import takenokoshi.mekal.client.gui.factory.GuiItemStackFluidToItemStackFactory;
import takenokoshi.mekal.client.gui.factory.GuiItemStackToChemicalFactory;
import takenokoshi.mekal.client.gui.factory.GuiItemStackToFluidFactory;
import takenokoshi.mekal.client.gui.factory.GuiMekALFactory;
import takenokoshi.mekal.client.gui.machine.GuiFluidChemicalToDoubleChemicalMachine;
import takenokoshi.mekal.client.gui.machine.GuiFluidToItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackFluidToItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackItemStackToItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackToChemicalMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackToDoubleItemStackMachine;
import takenokoshi.mekal.client.gui.machine.GuiItemStackToFluidMachine;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekut.client.gui.beam.GuiProtonAccelerator;
import takenokoshi.mekut.client.gui.beam.GuiProtonBeamGenerator;
import takenokoshi.mekut.client.gui.factory.GuiRefiningFactory;
import takenokoshi.mekut.client.gui.machine.GuiCompositeInputToItemStackMachine;
import takenokoshi.mekut.client.gui.machine.GuiCompositeInputToUniversalOutputMachine;
import takenokoshi.mekut.client.gui.machine.GuiNeutronIrradiator;
import takenokoshi.mekut.client.gui.machine.GuiRefiner;
import takenokoshi.mekut.client.gui.machine.GuiSpallationMachine;
import takenokoshi.mekut.client.gui.machine.GuiSubMaterialConverter;
import takenokoshi.mekut.client.gui.misc.GuiRatioDistributionDevice;
import takenokoshi.mekut.client.particle.BeamParticle;
import takenokoshi.mekut.client.renderer.MobItemClientExtensions;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtFactoryType;
import takenokoshi.mekut.common.registries.MekUtFluids;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.common.registries.MekUtParticleTypes;
import takenokoshi.mekut.common.tier.MekUtTier;
import takenokoshi.mekut.common.tile.factory.*;
import takenokoshi.mekut.common.tile.machine.*;

@EventBusSubscriber(modid = MekUt.MODID, value = { Dist.CLIENT })
public class MekUtClientRegistration {

    @SubscribeEvent
    public static void init(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (Holder<Fluid> fluid : MekUtFluids.FLUIDS.getFluidEntries()) {
                ItemBlockRenderTypes.setRenderLayer(fluid.value(), RenderType.translucent());
            }
        });
    }

    @SubscribeEvent
    public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(MekUtParticleTypes.BEAM.get(), BeamParticle.Factory::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.BREEDING_CHAMBER.getContainer(),
                GuiItemStackItemStackToItemStackMachine<TileEntityBreedingChamber, MekanismTileContainer<TileEntityBreedingChamber>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.BUTCHERING_MACHINE.getContainer(),
                GuiItemStackToDoubleItemStackMachine<TileEntityButcheringMachine, MekanismTileContainer<TileEntityButcheringMachine>>::new);
        ClientRegistrationUtil.registerElectricScreen(event, MekUtMachines.CHARGING_MACHINE.getContainer());
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.CHEMICAL_EXTRACTOR.getContainer(),
                GuiFluidChemicalToDoubleChemicalMachine<TileEntityChemicalExtractor, MekanismTileContainer<TileEntityChemicalExtractor>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.FABRICATION_MACHINE.getContainer(),
                GuiCompositeInputToItemStackMachine<TileEntityFabricationMachine, MekALDynamicSizedContainer<TileEntityFabricationMachine>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.FEEDING_CHAMBER.getContainer(),
                GuiItemStackItemStackToItemStackMachine<TileEntityFeedingChamber, MekanismTileContainer<TileEntityFeedingChamber>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.FREEZING_MACHINE.getContainer(),
                GuiFluidToItemStackMachine<TileEntityFreezingMachine, MekanismTileContainer<TileEntityFreezingMachine>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.HYDRAULIC_EXTRACTOR.getContainer(),
                GuiItemStackFluidToItemStackMachine<TileEntityHydraulicExtractor, MekanismTileContainer<TileEntityHydraulicExtractor>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.LIFE_SYNTHESIZER.getContainer(),
                GuiItemStackItemStackToItemStackMachine<TileEntityLifeSynthesizer, MekanismTileContainer<TileEntityLifeSynthesizer>>::new);
        ClientRegistrationUtil.registerElectricScreen(event, MekUtMachines.MINERAL_EXTRACTOR.getContainer());
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.NEUTRON_IRRADIATOR.getContainer(),
                GuiNeutronIrradiator::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.PROTON_ACCLERATOR.getContainer(),
                GuiProtonAccelerator::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.QUANTUM_FORGING_REACTOR.getContainer(),
                GuiCompositeInputToUniversalOutputMachine<TileEntityQFR, MekALDynamicSizedContainer<TileEntityQFR>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.REFINER.getContainer(),
                GuiRefiner::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SCULK_EXTRACTOR.getContainer(),
                GuiItemStackToChemicalMachine<TileEntitySculkExtractor, MekanismTileContainer<TileEntitySculkExtractor>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SHEARING_MACHINE.getContainer(),
                GuiItemStackToDoubleItemStackMachine<TileEntityShearingMachine, MekanismTileContainer<TileEntityShearingMachine>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SPAWNING_CHAMBER.getContainer(),
                GuiItemStackItemStackToItemStackMachine<TileEntitySpawningChamber, MekanismTileContainer<TileEntitySpawningChamber>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SPALLATION_MACHINE.getContainer(),
                GuiSpallationMachine::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SQUEEZER.getContainer(),
                GuiItemStackToFluidMachine<TileEntitySqueezer, MekanismTileContainer<TileEntitySqueezer>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SUBMATERIAL_CONVERTER.getContainer(),
                GuiSubMaterialConverter::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.SYNTHESIZING_CHAMBER.getContainer(),
                GuiCompositeInputToUniversalOutputMachine<TileEntitySynthesizingChamber, MekALDynamicSizedContainer<TileEntitySynthesizingChamber>>::new);
        ClientRegistrationUtil.registerScreen(event, MekUtMachines.PROTON_BEAM_GENERATOR.getContainer(),
                GuiProtonBeamGenerator::new);

        for (MekUtTier tier : MekUtTier.values()) {
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.BREEDING, tier).getContainer(),
                    GuiMekALFactory<TileEntityBreedingFactory, MekALDynamicSizedContainer<TileEntityBreedingFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.BUTCHERING, tier).getContainer(),
                    GuiMekALFactory<TileEntityButcheringFactory, MekALDynamicSizedContainer<TileEntityButcheringFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.CHARGING, tier).getContainer(),
                    GuiMekALFactory<TileEntityChargingFactory, MekALDynamicSizedContainer<TileEntityChargingFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.FEEDING, tier).getContainer(),
                    GuiMekALFactory<TileEntityFeedingFactory, MekALDynamicSizedContainer<TileEntityFeedingFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.FREEZING, tier).getContainer(),
                    GuiFluidToItemStackFactory<TileEntityFreezingFactory, MekALDynamicSizedContainer<TileEntityFreezingFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.LIFE_SYNTHESIS, tier).getContainer(),
                    GuiMekALFactory<TileEntityLifeSynthesisFactory, MekALDynamicSizedContainer<TileEntityLifeSynthesisFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.HYDRAULIC_EXTRACTION, tier).getContainer(),
                    GuiItemStackFluidToItemStackFactory<TileEntityHydraulicExtractionFactory, MekALDynamicSizedContainer<TileEntityHydraulicExtractionFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.MINERAL_EXTRACTION, tier).getContainer(),
                    GuiMekALFactory<TileEntityMineralExtractionFactory, MekALDynamicSizedContainer<TileEntityMineralExtractionFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.REFINING, tier).getContainer(),
                   GuiRefiningFactory::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.SCULK_EXTRACTION, tier).getContainer(),
                    GuiItemStackToChemicalFactory<TileEntitySculkExtractionFactory, MekALDynamicSizedContainer<TileEntitySculkExtractionFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.SHEARING, tier).getContainer(),
                    GuiMekALFactory<TileEntityShearingFactory, MekALDynamicSizedContainer<TileEntityShearingFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.SPAWNING, tier).getContainer(),
                    GuiMekALFactory<TileEntitySpawningFactory, MekALDynamicSizedContainer<TileEntitySpawningFactory>>::new);
            ClientRegistrationUtil.registerScreen(event,
                    MekUtMachines.FACTORIES.get(MekUtFactoryType.SQUEEZING, tier).getContainer(),
                    GuiItemStackToFluidFactory<TileEntitySqueezingFactory, MekALDynamicSizedContainer<TileEntitySqueezingFactory>>::new);
        }

        ClientRegistrationUtil.registerScreen(event, MekUtMachines.RATIO_DISTRIBUTION_DEVICE.getContainer(),
                GuiRatioDistributionDevice::new);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new MobItemClientExtensions(), getMobItems());
        ClientRegistrationUtil.registerFluidExtensions(event, MekUtFluids.FLUIDS);
    }

    private static Item[] getMobItems() {
        List<Item> items = new ArrayList<>();
        items.add(MekUtItems.CHICKEN.value());
        items.add(MekUtItems.BABY_CHICKEN.value());
        items.add(MekUtItems.PIG.value());
        items.add(MekUtItems.BABY_PIG.value());
        items.add(MekUtItems.COW.value());
        items.add(MekUtItems.BABY_COW.value());
        items.add(MekUtItems.RABBIT.value());
        items.add(MekUtItems.BABY_RABBIT.value());
        items.add(MekUtItems.HOGLIN.value());
        items.add(MekUtItems.BABY_HOGLIN.value());
        items.add(MekUtItems.MOOSHROOM.value());
        items.add(MekUtItems.BABY_MOOSHROOM.value());
        items.add(MekUtItems.BROWN_MOOSHROOM.value());
        items.add(MekUtItems.BABY_BROWN_MOOSHROOM.value());
        items.addAll(MekUtItems.SHEEPS.values().stream().map(Holder::value).toList());
        items.addAll(MekUtItems.BABY_SHEEPS.values().stream().map(Holder::value).toList());
        items.addAll(MekUtItems.SHEARED_SHEEPS.values().stream().map(Holder::value).toList());
        items.add(MekUtItems.SNOW_GOLEM.value());
        items.add(MekUtItems.CREEPER.value());
        items.add(MekUtItems.BABY_CREEPER.value());
        items.add(MekUtItems.CHARGED_CREEPER.value());
        items.add(MekUtItems.CHARGED_BABY_CREEPER.value());
        items.add(MekUtItems.ENDERMAN.value());
        items.add(MekUtItems.BABY_ENDERMAN.value());
        items.add(MekUtItems.SHULKER.value());
        items.add(MekUtItems.ZOMBIFIED_PIGLIN.value());
        items.add(MekUtItems.BABY_ZOMBIFIED_PIGLIN.value());
        items.add(MekUtItems.ELDER_GUARDIAN.value());
        items.add(MekUtItems.GUARDIAN.value());
        items.add(MekUtItems.ZOMBIE.value());
        items.add(MekUtItems.BABY_ZOMBIE.value());
        items.add(MekUtItems.SKELETON.value());
        items.add(MekUtItems.BABY_SKELETON.value());
        items.add(MekUtItems.WITHER_SKELETON.value());
        items.add(MekUtItems.BABY_WITHER_SKELETON.value());
        items.add(MekUtItems.BLAZE.value());
        items.add(MekUtItems.WITHER.value());
        return items.toArray(Item[]::new);
    }
}
