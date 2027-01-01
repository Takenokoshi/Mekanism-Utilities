package takenokoshi.mekut.common.registries;

import mekanism.api.Upgrade;
import mekanism.common.MekanismLang;
import mekanism.common.attachments.component.AttachedSideConfig;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.attribute.AttributeSideConfig;
import mekanism.common.block.attribute.AttributeStateFacing;
import mekanism.common.block.attribute.AttributeUpgradeSupport;
import mekanism.common.block.attribute.AttributeStateFacing.FacePlacementType;
import mekanism.common.config.MekanismConfig;
import mekanism.common.content.blocktype.BlockShapes;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.registries.MekanismSounds;
import mekanism.common.tier.InductionCellTier;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import takenokoshi.mekal.common.attachments.component.MekALAttachedSideConfig;
import takenokoshi.mekal.common.block.attribute.CuboidBoundingBlockHandler;
import takenokoshi.mekal.common.block.attribute.CustomBoundingBlockHandler;
import takenokoshi.mekal.common.registration.GuiSizedMachineRegistryObject;
import takenokoshi.mekal.common.registration.MachineDeferredRegister;
import takenokoshi.mekal.common.registration.MachineRegistryHelper;
import takenokoshi.mekal.common.registration.SimpleMachineRegistryObject;
import takenokoshi.mekal.common.util.MekALMathUtils;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.attachments.component.MekUtAttachedSideConfig;
import takenokoshi.mekut.common.block.MekUtBlockShapes;
import takenokoshi.mekut.common.block.attribute.MekUtBoundingHelper;
import takenokoshi.mekut.common.capabilities.MekUtCapabilities;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.registries.MekUtFactoryType.MekUtFactoryRegistryTable;
import takenokoshi.mekut.common.tier.MekUtTier;
import takenokoshi.mekut.common.tile.beam.TileEntityProtonAccelerator;
import takenokoshi.mekut.common.tile.beam.TileEntityProtonBeamGenerator;
import takenokoshi.mekut.common.tile.factory.*;
import takenokoshi.mekut.common.tile.machine.*;
import takenokoshi.mekut.common.tile.misc.TileEntityRatioDistributionDevice;

public class MekUtMachines {
    public static final MachineDeferredRegister MACHINES = new MachineDeferredRegister(MekUt.MODID);

    public static final SimpleMachineRegistryObject<TileEntityBreedingChamber> BREEDING_CHAMBER = MACHINES
            .registerSimple("breeding_chamber",
                    AttachedSideConfig.EXTRA_MACHINE,
                    TileEntityBreedingChamber::new,
                    TileEntityBreedingChamber.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemItemToItemMachine(
                    holder, MekUtRecipeType.BREEDING))
            .withSound(MekanismSounds.COMBINER)
            .withEnergyConfig(MekanismConfig.usage.combiner, MekanismConfig.storage.combiner)
            .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, });

    public static final SimpleMachineRegistryObject<TileEntityButcheringMachine> BUTCHERING_MACHINE = MACHINES
            .registerSimple("butchering_machine",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    TileEntityButcheringMachine::new,
                    TileEntityButcheringMachine.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemToDoubleItemMachine(holder,
                    MekUtRecipeType.BUTCHERING))
            .withSound(MekanismSounds.PRECISION_SAWMILL)
            .withEnergyConfig(MekanismConfig.usage.precisionSawmill, MekanismConfig.storage.precisionSawmill)
            .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, });

    public static final SimpleMachineRegistryObject<TileEntityChargingMachine> CHARGING_MACHINE = MACHINES
            .registerSimple("charging_machine",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    TileEntityChargingMachine::new,
                    TileEntityChargingMachine.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersElectricMachine(
                    holder, MekUtRecipeType.CHARGING))
            .withSound(MekanismSounds.SPS)
            .withEnergyConfig(MekanismConfig.usage.chemicalInjectionChamber,
                    MekanismConfig.storage.chemicalInjectionChamber)
            .with(AttributeSideConfig.ELECTRIC_MACHINE);

    public static final SimpleMachineRegistryObject<TileEntityChemicalExtractor> CHEMICAL_EXTRACTOR = MACHINES
            .registerSimple("chemical_extractor",
                    MekALAttachedSideConfig.FLUID_CHEMICAL_TO_DOUBLE_CHEMICAL_MACHINE,
                    TileEntityChemicalExtractor::new,
                    TileEntityChemicalExtractor.class)
            .withSound(MekanismSounds.CHEMICAL_WASHER)
            .withEnergyConfig(MekanismConfig.usage.isotopicCentrifuge, MekanismConfig.storage.isotopicCentrifuge)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.ENERGY,
            });

    public static final GuiSizedMachineRegistryObject<TileEntityFabricationMachine> FABRICATION_MACHINE = MACHINES
            .registerGuiSized("fabrication_machine",
                    MekUtAttachedSideConfig.COMPOSITE_INPUT_TO_ITEM_MACHINE,
                    TileEntityFabricationMachine::new,
                    TileEntityFabricationMachine.class)
            .forItemHolder(MekUtMachineRegistryHelper::forFabricationMachineItem)
            .withSound(MekanismSounds.LOGISTICAL_SORTER)
            .withEnergyConfig(MekanismConfig.usage.formulaicAssemblicator,
                    MekanismConfig.storage.formulaicAssemblicator)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.ENERGY,
            });

    public static final SimpleMachineRegistryObject<TileEntityFeedingChamber> FEEDING_CHAMBER = MACHINES
            .registerSimple("feeding_chamber",
                    AttachedSideConfig.EXTRA_MACHINE,
                    TileEntityFeedingChamber::new,
                    TileEntityFeedingChamber.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemItemToItemMachine(
                    holder, MekUtRecipeType.FEEDING))
            .withSound(MekanismSounds.COMBINER)
            .withEnergyConfig(MekanismConfig.usage.combiner, MekanismConfig.storage.combiner)
            .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, });

    public static final SimpleMachineRegistryObject<TileEntityFreezingMachine> FREEZING_MACHINE = MACHINES
            .registerSimple("freezing_machine",
                    MekALAttachedSideConfig.FLUID_TO_ITEM_MACHINE,
                    TileEntityFreezingMachine::new,
                    TileEntityFreezingMachine.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersFluidToItemMachine(
                    holder, MekUtRecipeType.FREEZING))
            .withSound(MekanismSounds.ROTARY_CONDENSENTRATOR)
            .withEnergyConfig(MekanismConfig.usage.chemicalOxidizer,
                    MekanismConfig.storage.chemicalOxidizer)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY,
            });

    public static final SimpleMachineRegistryObject<TileEntityHydraulicExtractor> HYDRAULIC_EXTRACTOR = MACHINES
            .registerSimple("hydraulic_extractor",
                    MekALAttachedSideConfig.ITEM_FLUID_TO_ITEM_MACHINE,
                    TileEntityHydraulicExtractor::new,
                    TileEntityHydraulicExtractor.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemFluidToItemMachine(
                    holder, MekUtRecipeType.HYDRAULIC_EXTRACTING))
            .withSound(MekanismSounds.PURIFICATION_CHAMBER)
            .withEnergyConfig(MekanismConfig.usage.purificationChamber,
                    MekanismConfig.storage.purificationChamber)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY,
            });

    public static final SimpleMachineRegistryObject<TileEntityLifeSynthesizer> LIFE_SYNTHESIZER = MACHINES
            .registerSimple("life_synthesizer",
                    AttachedSideConfig.EXTRA_MACHINE,
                    TileEntityLifeSynthesizer::new,
                    TileEntityLifeSynthesizer.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemItemToItemMachine(
                    holder, MekUtRecipeType.LIFE_SYNTHESIZING))
            .withSound(MekanismSounds.COMBINER)
            .withEnergyConfig(MekanismConfig.usage.combiner, MekanismConfig.storage.combiner)
            .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, });

    public static final SimpleMachineRegistryObject<TileEntityMineralExtractor> MINERAL_EXTRACTOR = MACHINES
            .registerSimple("mineral_extractor",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    TileEntityMineralExtractor::new,
                    TileEntityMineralExtractor.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersElectricMachine(
                    holder, MekUtRecipeType.MINERAL_EXTRACTING))
            .withSound(MekanismSounds.ENRICHMENT_CHAMBER)
            .withEnergyConfig(MekanismConfig.usage.enrichmentChamber,
                    MekanismConfig.storage.enrichmentChamber)
            .with(AttributeSideConfig.ELECTRIC_MACHINE);

    public static final SimpleMachineRegistryObject<TileEntityNeutronIrradiator> NEUTRON_IRRADIATOR = MACHINES
            .registerSimple("neutron_irradiator",
                    AttachedSideConfig.CENTRIFUGE,
                    TileEntityNeutronIrradiator::new,
                    builder -> builder
                            .with(MekUtCapabilities.BEAM_RECEPTOR, (tile, dir) -> tile),
                    TileEntityNeutronIrradiator.class)
            .forItemHolder(MekUtMachineRegistryHelper::forNeutronIrradiatorItem)
            .withSound(MekanismSounds.ISOTOPIC_CENTRIFUGE)
            .without(AttributeUpgradeSupport.class)
            .addSupportedUprades(new Upgrade[] { Upgrade.ENERGY })
            .withEnergyConfig(MekanismConfig.usage.isotopicCentrifuge, MekanismConfig.storage.isotopicCentrifuge)
            .withCustomShape(MekUtBlockShapes.SPALLATION_MACHINE)
            .withBounding(new CustomBoundingBlockHandler(
                    MekUtBoundingHelper::spalltionMachineBound,
                    1, 1,
                    1, 1,
                    2, 0))
            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ITEM, TransmissionType.ENERGY);

    public static final SimpleMachineRegistryObject<TileEntityProtonAccelerator> PROTON_ACCLERATOR = MACHINES
            .registerSimple("proton_acclerator",
                    MekUtAttachedSideConfig.PROTON_BEAM_GENERATOR,
                    TileEntityProtonAccelerator::new,
                    TileEntityProtonAccelerator.class)
            .forItemHolder(MekUtMachineRegistryHelper::forProtonAcceleratorItem)
            .without(AttributeUpgradeSupport.class)
            .addSupportedUprades(new Upgrade[] { Upgrade.SPEED })
            .addSupportedUprades("STACK")
            .withSound(MekanismSounds.ANTIPROTONIC_NUCLEOSYNTHESIZER)
            .withCustomShape(MekUtBlockShapes.PROTON_ACCLERATOR)
            .withBounding(new CustomBoundingBlockHandler(
                    MekUtBoundingHelper::protonAcceleratorBound,
                    1, 13,
                    7, 7,
                    2, 0))
            .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ENERGY);

    public static final GuiSizedMachineRegistryObject<TileEntityQFR> QUANTUM_FORGING_REACTOR = MACHINES
            .registerGuiSized("quantum_forging_reactor",
                    MekUtAttachedSideConfig.COMPOSITE_INPUT_TO_UNIVERSAL_OUTPUT_MACHINE,
                    TileEntityQFR::new,
                    TileEntityQFR.class)
            .forItemHolder(MekUtMachineRegistryHelper::forQFRItem)
            .withSound(MekanismSounds.SPS)
            .withBounding(new CuboidBoundingBlockHandler(1, 1, 2, 2, 2, 0))
            .withCustomShape(MekUtBlockShapes.QUANTUM_FORGING_REACTOR)
            .withEnergyConfig(MekanismConfig.general.spsEnergyPerInput, InductionCellTier.ULTIMATE::getBaseMaxEnergy)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.FLUID, TransmissionType.ENERGY,
            });

    public static final SimpleMachineRegistryObject<TileEntityRefiner> REFINER = MACHINES
            .registerSimple("refiner",
                    MekUtAttachedSideConfig.REFINER,
                    TileEntityRefiner::new,
                    TileEntityRefiner.class)
            .forItemHolder(MekUtMachineRegistryHelper::forRefinerItem)
            .withSound(MekanismSounds.CHEMICAL_INJECTION_CHAMBER)
            .withBounding(new CuboidBoundingBlockHandler(0, 0, 2, 2, 0, 0))
            .withCustomShape(MekUtBlockShapes.REFINER)
            .withEnergyConfig(
                    MekALMathUtils.createMultiplied(MekanismConfig.usage.chemicalInjectionChamber, 2L),
                    MekALMathUtils.createMultiplied(MekanismConfig.storage.chemicalInjectionChamber, 2L))
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY,
            });

    public static final SimpleMachineRegistryObject<TileEntitySculkExtractor> SCULK_EXTRACTOR = MACHINES
            .registerSimple("sculk_extractor",
                    AttachedSideConfig.CHEMICAL_OUT_MACHINE,
                    TileEntitySculkExtractor::new,
                    TileEntitySculkExtractor.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemToChemicalMachine(holder,
                    MekUtRecipeType.SCULK_EXTRACTING))
            .withSound(MekanismSounds.ENRICHMENT_CHAMBER)
            .withEnergyConfig(MekanismConfig.usage.enrichmentChamber,
                    MekanismConfig.storage.enrichmentChamber)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY,
            });

    public static final SimpleMachineRegistryObject<TileEntityShearingMachine> SHEARING_MACHINE = MACHINES
            .registerSimple("shearing_machine",
                    AttachedSideConfig.ELECTRIC_MACHINE,
                    TileEntityShearingMachine::new,
                    TileEntityShearingMachine.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemToDoubleItemMachine(holder,
                    MekUtRecipeType.SHEARING))
            .withSound(MekanismSounds.PRECISION_SAWMILL)
            .withEnergyConfig(MekanismConfig.usage.precisionSawmill, MekanismConfig.storage.precisionSawmill)
            .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, });

    public static final SimpleMachineRegistryObject<TileEntitySpawningChamber> SPAWNING_CHAMBER = MACHINES
            .registerSimple("spawning_chamber",
                    AttachedSideConfig.EXTRA_MACHINE,
                    TileEntitySpawningChamber::new,
                    TileEntitySpawningChamber.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemItemToItemMachine(
                    holder, MekUtRecipeType.SPAWNING))
            .withSound(MekanismSounds.COMBINER)
            .withEnergyConfig(MekanismConfig.usage.antiprotonicNucleosynthesizer,
                    MekanismConfig.storage.antiprotonicNucleosynthesizer)
            .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, });

    public static final GuiSizedMachineRegistryObject<TileEntitySpallationMachine> SPALLATION_MACHINE = MACHINES
            .registerGuiSized("spallation_machine",
                    MekUtAttachedSideConfig.SPALLATION_MACHINE,
                    TileEntitySpallationMachine::new,
                    builder -> builder
                            .with(MekUtCapabilities.BEAM_RECEPTOR, (tile, dir) -> tile),
                    TileEntitySpallationMachine.class)
            .forItemHolder(MekUtMachineRegistryHelper::forSpallationMachineItem)
            .without(AttributeUpgradeSupport.class)
            .addSupportedUprades(new Upgrade[] { Upgrade.ENERGY })
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.CHEMICAL, TransmissionType.ENERGY,
            })
            .withEnergyConfig(MekanismConfig.usage.laser, MekanismConfig.storage.laser)
            .withCustomShape(MekUtBlockShapes.SPALLATION_MACHINE)
            .withBounding(new CustomBoundingBlockHandler(
                    MekUtBoundingHelper::spalltionMachineBound,
                    1, 1,
                    1, 1,
                    2, 0));

    public static final SimpleMachineRegistryObject<TileEntitySqueezer> SQUEEZER = MACHINES
            .registerSimple("squeezer",
                    MekALAttachedSideConfig.ITEM_TO_FLUID_MACHINE,
                    TileEntitySqueezer::new,
                    TileEntitySqueezer.class)
            .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemToFluidMachine(holder,
                    MekUtRecipeType.SQUEEZING))
            .withSound(MekanismSounds.CHEMICAL_OXIDIZER)
            .withEnergyConfig(MekanismConfig.usage.chemicalOxidizer,
                    MekanismConfig.storage.chemicalOxidizer)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY,
            });

    public static final SimpleMachineRegistryObject<TileEntitySubMaterialConverter> SUBMATERIAL_CONVERTER = MACHINES
            .registerSimple("submaterial_converter",
                    MekUtAttachedSideConfig.SUBMATERIAL_CONVERTER,
                    TileEntitySubMaterialConverter::new,
                    TileEntitySubMaterialConverter.class)
            .forItemHolder(MekUtMachineRegistryHelper::forSubMaterialConverterItem)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.CHEMICAL,
            });

    public static final GuiSizedMachineRegistryObject<TileEntitySynthesizingChamber> SYNTHESIZING_CHAMBER = MACHINES
            .registerGuiSized("synthesizing_chamber",
                    MekUtAttachedSideConfig.COMPOSITE_INPUT_TO_UNIVERSAL_OUTPUT_MACHINE,
                    TileEntitySynthesizingChamber::new,
                    TileEntitySynthesizingChamber.class)
            .forItemHolder(MekUtMachineRegistryHelper::forSynthesizingChamberItem)
            .withSound(MekanismSounds.METALLURGIC_INFUSER)
            .withEnergyConfig(MekanismConfig.usage.pressurizedReactionBase,
                    MekanismConfig.storage.pressurizedReactionBase)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL, TransmissionType.ENERGY
            });

    public static final SimpleMachineRegistryObject<TileEntityProtonBeamGenerator> PROTON_BEAM_GENERATOR = MACHINES
            .registerSimple("proton_beam_generator",
                    MekUtAttachedSideConfig.PROTON_BEAM_GENERATOR,
                    TileEntityProtonBeamGenerator::new,
                    TileEntityProtonBeamGenerator.class)
            .withEnergyConfig(MekanismConfig.usage.laser, MekanismConfig.storage.laser)
            .without(AttributeStateFacing.class)
            .with(new AttributeStateFacing(BlockStateProperties.FACING, FacePlacementType.SELECTED_FACE))
            .withCustomShape(BlockShapes.LASER)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.CHEMICAL, TransmissionType.ENERGY,
            });

    public static final MekUtFactoryRegistryTable<MekUtTier> FACTORIES = new MekUtFactoryRegistryTable<>(
            MekUtTier.class);

    static {
        for (final MekUtTier tier : MekUtTier.values()) {
            FACTORIES.put(MekUtFactoryType.BREEDING, tier, MACHINES
                    .registerGuiSized(tier.name + "_breeding_factory",
                            AttachedSideConfig.EXTRA_MACHINE,
                            TileEntityBreedingFactory::new,
                            TileEntityBreedingFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemItemToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.COMBINER)
                    .withEnergyConfig(MekanismConfig.usage.combiner,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.combiner, tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.BUTCHERING, tier, MACHINES
                    .registerGuiSized(tier.name + "_butchering_factory",
                            AttachedSideConfig.ELECTRIC_MACHINE,
                            TileEntityButcheringFactory::new,
                            TileEntityButcheringFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemItemToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.PRECISION_SAWMILL)
                    .withEnergyConfig(MekanismConfig.usage.precisionSawmill,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.precisionSawmill,
                                    tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.CHARGING, tier, MACHINES
                    .registerGuiSized(tier.name + "_charging_factory",
                            AttachedSideConfig.ELECTRIC_MACHINE,
                            TileEntityChargingFactory::new,
                            TileEntityChargingFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.SPS)
                    .withEnergyConfig(MekanismConfig.usage.chemicalInjectionChamber,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.chemicalInjectionChamber,
                                    tier.factoryProcesses))
                    .with(new Attribute[] { AttributeSideConfig.ELECTRIC_MACHINE, tier.attribute(), }));
            FACTORIES.put(MekUtFactoryType.FEEDING, tier, MACHINES
                    .registerGuiSized(tier.name + "_feeding_factory",
                            AttachedSideConfig.EXTRA_MACHINE,
                            TileEntityFeedingFactory::new,
                            TileEntityFeedingFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemItemToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.COMBINER)
                    .withEnergyConfig(MekanismConfig.usage.combiner,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.combiner, tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.FREEZING, tier, MACHINES
                    .registerGuiSized(tier.name + "_freezing_factory",
                            MekALAttachedSideConfig.FLUID_TO_ITEM_MACHINE,
                            TileEntityFreezingFactory::new,
                            TileEntityFreezingFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersFluidToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.ROTARY_CONDENSENTRATOR)
                    .withEnergyConfig(MekanismConfig.usage.chemicalOxidizer,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.chemicalOxidizer,
                                    tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] {
                            TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY,
                    })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.HYDRAULIC_EXTRACTION, tier, MACHINES
                    .registerGuiSized(tier.name + "_hydraulic_extraction_factory",
                            MekALAttachedSideConfig.ITEM_FLUID_TO_ITEM_MACHINE,
                            TileEntityHydraulicExtractionFactory::new,
                            TileEntityHydraulicExtractionFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemFluidToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.PURIFICATION_CHAMBER)
                    .withEnergyConfig(MekanismConfig.usage.purificationChamber,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.purificationChamber,
                                    tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] {
                            TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY,
                    })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.LIFE_SYNTHESIS, tier, MACHINES
                    .registerGuiSized(tier.name + "_life_synthesis_factory",
                            AttachedSideConfig.EXTRA_MACHINE,
                            TileEntityLifeSynthesisFactory::new,
                            TileEntityLifeSynthesisFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemItemToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.COMBINER)
                    .withEnergyConfig(MekanismConfig.usage.combiner,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.combiner, tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.MINERAL_EXTRACTION, tier, MACHINES
                    .registerGuiSized(tier.name + "_mineral_extraction_factory",
                            AttachedSideConfig.ELECTRIC_MACHINE,
                            TileEntityMineralExtractionFactory::new,
                            TileEntityMineralExtractionFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.SPS)
                    .withEnergyConfig(MekanismConfig.usage.chemicalInjectionChamber,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.chemicalInjectionChamber,
                                    tier.factoryProcesses))
                    .with(new Attribute[] { AttributeSideConfig.ELECTRIC_MACHINE, tier.attribute(), }));
            FACTORIES.put(MekUtFactoryType.REFINING, tier, MACHINES
                    .registerGuiSized(tier.name + "_refining_factory",
                            MekUtAttachedSideConfig.REFINER,
                            TileEntityRefiningFactory::new,
                            TileEntityRefiningFactory.class)
                    .forItemHolder(
                            holder -> MekUtMachineRegistryHelper.forRefiningFactoryItem(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.CHEMICAL_INJECTION_CHAMBER)
                    .withBounding(new CuboidBoundingBlockHandler(0, 0, 2, 2, 0, 0))
                    .withCustomShape(MekUtBlockShapes.REFINING_FACTORY)
                    .withEnergyConfig(
                            MekALMathUtils.createMultiplied(MekanismConfig.usage.chemicalInjectionChamber, 2L),
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.chemicalInjectionChamber,
                                    tier.factoryProcesses * 2L))
                    .withSideConfig(new TransmissionType[] {
                            TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY,
                    })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.SCULK_EXTRACTION, tier, MACHINES
                    .registerGuiSized(tier.name + "_sculk_extraction_factory",
                            AttachedSideConfig.CHEMICAL_OUT_MACHINE,
                            TileEntitySculkExtractionFactory::new,
                            TileEntitySculkExtractionFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemToChemicalFactory(
                            holder, () -> 10_000L, tier.factoryProcesses))
                    .withSound(MekanismSounds.ENRICHMENT_CHAMBER)
                    .withEnergyConfig(MekanismConfig.usage.enrichmentChamber,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.enrichmentChamber,
                                    tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] {
                            TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY,
                    })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.SHEARING, tier, MACHINES
                    .registerGuiSized(tier.name + "_shaering_factory",
                            AttachedSideConfig.ELECTRIC_MACHINE,
                            TileEntityShearingFactory::new,
                            TileEntityShearingFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemItemToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.PRECISION_SAWMILL)
                    .withEnergyConfig(MekanismConfig.usage.precisionSawmill,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.precisionSawmill,
                                    tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.SPAWNING, tier, MACHINES
                    .registerGuiSized(tier.name + "_spawning_factory",
                            AttachedSideConfig.EXTRA_MACHINE,
                            TileEntitySpawningFactory::new,
                            TileEntitySpawningFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper
                            .addAttachmentOnlyContainersItemItemToItemFactory(holder, tier.factoryProcesses))
                    .withSound(MekanismSounds.COMBINER)
                    .withEnergyConfig(MekanismConfig.usage.antiprotonicNucleosynthesizer,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.antiprotonicNucleosynthesizer,
                                    tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, })
                    .with(tier.attribute()));
            FACTORIES.put(MekUtFactoryType.SQUEEZING, tier, MACHINES
                    .registerGuiSized(tier.name + "_squeezing_factory",
                            MekALAttachedSideConfig.ITEM_TO_FLUID_MACHINE,
                            TileEntitySqueezingFactory::new,
                            TileEntitySqueezingFactory.class,
                            MekanismLang.DESCRIPTION_FACTORY)
                    .forItemHolder(holder -> MachineRegistryHelper.addAttachmentOnlyContainersItemToFluidFactory(holder,
                            () -> 10_000, tier.factoryProcesses))
                    .withSound(MekanismSounds.CHEMICAL_OXIDIZER)
                    .withEnergyConfig(MekanismConfig.usage.chemicalOxidizer,
                            MekALMathUtils.createMultiplied(MekanismConfig.storage.chemicalOxidizer,
                                    tier.factoryProcesses))
                    .withSideConfig(new TransmissionType[] {
                            TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY,
                    })
                    .with(tier.attribute()));
            if (tier != MekUtTier.ULTIMATE_MULTILAYER) {
                for (MekUtFactoryType<?, ?> type : MekUtFactoryType.values()) {
                    FACTORIES.get(type, tier).with(MekUtTier.createAttributeUpgradeable(tier, FACTORIES.getMap(type)));
                }
            }
        }
        BREEDING_CHAMBER.with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.BREEDING)));
        BUTCHERING_MACHINE
                .with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.BUTCHERING)));
        CHARGING_MACHINE.with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.CHARGING)));
        FEEDING_CHAMBER.with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.FEEDING)));
        FREEZING_MACHINE.with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.FREEZING)));
        HYDRAULIC_EXTRACTOR.with(
                MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.HYDRAULIC_EXTRACTION)));
        LIFE_SYNTHESIZER
                .with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.LIFE_SYNTHESIS)));
        MINERAL_EXTRACTOR.with(
                MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.MINERAL_EXTRACTION)));
        SCULK_EXTRACTOR
                .with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.SCULK_EXTRACTION)));
        SHEARING_MACHINE.with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.SHEARING)));
        SPAWNING_CHAMBER.with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.SPAWNING)));
        SQUEEZER.with(MekUtTier.createAttributeUpgradeable(null, FACTORIES.getMap(MekUtFactoryType.SQUEEZING)));
    }

    public static final GuiSizedMachineRegistryObject<TileEntityRatioDistributionDevice> RATIO_DISTRIBUTION_DEVICE = MACHINES
            .registerGuiSized("ratio_distribution_device",
                    MekUtAttachedSideConfig.RATIO_DESTRIBUTION_DEVICE,
                    TileEntityRatioDistributionDevice::new,
                    TileEntityRatioDistributionDevice.class)
            .forItemHolder(MekUtMachineRegistryHelper::forRatioDistributionDeviceItem)
            .withSideConfig(new TransmissionType[] {
                    TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL,
            });
}
