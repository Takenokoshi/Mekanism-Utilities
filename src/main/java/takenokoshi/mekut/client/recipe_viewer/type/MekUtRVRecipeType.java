package takenokoshi.mekut.client.recipe_viewer.type;

import mekanism.api.recipes.ItemStackToChemicalRecipe;
import mekanism.api.recipes.ItemStackToFluidRecipe;
import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.client.recipe_viewer.type.RVRecipeTypeWrapper;
import takenokoshi.mekal.api.recipes.FluidChemicalToDoubleChemicalRecipe;
import takenokoshi.mekal.api.recipes.FluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackFluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackToDoubleItemStackRecipe;
import takenokoshi.mekut.api.recipes.CompositeInputToItemStackRecipe;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.api.recipes.NeutronIrradiationRecipe;
import takenokoshi.mekut.api.recipes.RefiningRecipe;
import takenokoshi.mekut.api.recipes.SpallationRecipe;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.registries.MekUtFactoryType;
import takenokoshi.mekut.common.registries.MekUtMachines;

public class MekUtRVRecipeType {

    public static final RVRecipeTypeWrapper<?, ItemStackItemStackToItemStackRecipe, ?> BREEDING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.BREEDING, ItemStackItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.BREEDING_CHAMBER,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.BREEDING));

    public static final RVRecipeTypeWrapper<?, ItemStackToDoubleItemStackRecipe, ?> BUTCHERING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.BUTCHERING, ItemStackToDoubleItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.BUTCHERING_MACHINE,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.BUTCHERING));

    public static final RVRecipeTypeWrapper<?, ItemStackToItemStackRecipe, ?> CHARGING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.CHARGING, ItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.CHARGING_MACHINE,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.CHARGING));

    public static final RVRecipeTypeWrapper<?, FluidChemicalToDoubleChemicalRecipe, ?> CHEMICAL_EXTRACTING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.CHEMICAL_EXTRACTING, FluidChemicalToDoubleChemicalRecipe.class,
            -7, -13, 162, 60,
            MekUtMachines.CHEMICAL_EXTRACTOR);

    public static final RVRecipeTypeWrapper<?, CompositeInputToItemStackRecipe, ?> FABRICATION = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.FABRICATION, CompositeInputToItemStackRecipe.class,
            -4, -13, 176, 62,
            MekUtMachines.FABRICATION_MACHINE);

    public static final RVRecipeTypeWrapper<?, ItemStackItemStackToItemStackRecipe, ?> FEEDING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.FEEDING, ItemStackItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.FEEDING_CHAMBER,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.FEEDING));

    public static final RVRecipeTypeWrapper<?, FluidToItemStackRecipe, ?> FREEZING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.FREEZING, FluidToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.FREEZING_MACHINE,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.FREEZING));

    public static final RVRecipeTypeWrapper<?, ItemStackFluidToItemStackRecipe, ?> HYDRAULIC_EXTRACTING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.HYDRAULIC_EXTRACTING, ItemStackFluidToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.HYDRAULIC_EXTRACTOR,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.HYDRAULIC_EXTRACTION));

    public static final RVRecipeTypeWrapper<?, ItemStackItemStackToItemStackRecipe, ?> LIFE_SYNTHESIZING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.LIFE_SYNTHESIZING, ItemStackItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.LIFE_SYNTHESIZER,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.LIFE_SYNTHESIS));

    public static final RVRecipeTypeWrapper<?, ItemStackToItemStackRecipe, ?> MINERAL_EXTRACTING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.MINERAL_EXTRACTING, ItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.MINERAL_EXTRACTOR,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.MINERAL_EXTRACTION));

    public static final RVRecipeTypeWrapper<?, NeutronIrradiationRecipe, ?> NEUTRON_IRRADIATION = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.NEUTRON_IRRADIATION, NeutronIrradiationRecipe.class,
            -4, -13, 168, 60,
            MekUtMachines.NEUTRON_IRRADIATOR);

    public static final RVRecipeTypeWrapper<?, CompositeInputToUniversalOutputRecipe, ?> QUANTUM_FORGING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.QUANTUM_FORGING, CompositeInputToUniversalOutputRecipe.class,
            -4, -13, 252, 62,
            MekUtMachines.QUANTUM_FORGING_REACTOR);

    public static final RVRecipeTypeWrapper<?, RefiningRecipe, ?> REFINING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.REFINING, RefiningRecipe.class,
            -5, -16, 166, 54,
            MekUtMachines.REFINER,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.REFINING));

    public static final RVRecipeTypeWrapper<?, ItemStackToChemicalRecipe, ?> SCULK_EXTRACTING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SCULK_EXTRACTING, ItemStackToChemicalRecipe.class,
            -20, -12, 132, 62,
            MekUtMachines.SCULK_EXTRACTOR,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.SCULK_EXTRACTION));

    public static final RVRecipeTypeWrapper<?, ItemStackToDoubleItemStackRecipe, ?> SHEARING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SHEARING, ItemStackToDoubleItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.SHEARING_MACHINE,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.SHEARING));

    public static final RVRecipeTypeWrapper<?, SpallationRecipe, ?> SPALLATION = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SPALLATION, SpallationRecipe.class,
            -4, -12, 248, 62,
            MekUtMachines.SPALLATION_MACHINE);

    public static final RVRecipeTypeWrapper<?, ItemStackItemStackToItemStackRecipe, ?> SPAWNING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SPAWNING, ItemStackItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.SPAWNING_CHAMBER,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.SPAWNING));

    public static final RVRecipeTypeWrapper<?, ItemStackToFluidRecipe, ?> SQUEEZING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SQUEEZING, ItemStackToFluidRecipe.class,
            -20, -12, 132, 62,
            MekUtMachines.SQUEEZER,
            MekUtMachines.FACTORIES.getItemArray(MekUtFactoryType.SQUEEZING));

    public static final RVRecipeTypeWrapper<?, CompositeInputToUniversalOutputRecipe, ?> SYNTHESIZING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SYNTHESIZING, CompositeInputToUniversalOutputRecipe.class,
            -4, -13, 216, 62,
            MekUtMachines.SYNTHESIZING_CHAMBER);
}
