package takenokoshi.mekut.client.recipe_viewer.type;

import mekanism.api.recipes.ItemStackToChemicalRecipe;
import mekanism.api.recipes.ItemStackToFluidRecipe;
import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.client.recipe_viewer.type.RVRecipeTypeWrapper;
import takenokoshi.mekal.api.recipes.FluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackFluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackToDoubleItemStackRecipe;
import takenokoshi.mekut.common.recipe.MekUtRecipeType;
import takenokoshi.mekut.common.registries.MekUtMachines;

public class MekUtRVRecipeType {

    public static final RVRecipeTypeWrapper<?, ItemStackItemStackToItemStackRecipe, ?> BREEDING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.BREEDING, ItemStackItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.BREEDING_CHAMBER);

    public static final RVRecipeTypeWrapper<?, ItemStackToDoubleItemStackRecipe, ?> BUTCHERING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.BUTCHERING, ItemStackToDoubleItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.BUTCHERING_MACHINE);

    public static final RVRecipeTypeWrapper<?, ItemStackToItemStackRecipe, ?> CHARGING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.CHARGING, ItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.CHARGING_MACHINE);

    public static final RVRecipeTypeWrapper<?, ItemStackItemStackToItemStackRecipe, ?> FEEDING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.FEEDING, ItemStackItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.FEEDING_CHAMBER);

    public static final RVRecipeTypeWrapper<?, FluidToItemStackRecipe, ?> FREEZING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.FREEZING, FluidToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.FREEZING_MACHINE);

    public static final RVRecipeTypeWrapper<?, ItemStackFluidToItemStackRecipe, ?> HYDRAULIC_EXTRACTING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.HYDRAULIC_EXTRACTING, ItemStackFluidToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.HYDRAULIC_EXTRACTOR);

    public static final RVRecipeTypeWrapper<?, ItemStackItemStackToItemStackRecipe, ?> LIFE_SYNTHESIZING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.LIFE_SYNTHESIZING, ItemStackItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.LIFE_SYNTHESIZER);

    public static final RVRecipeTypeWrapper<?, ItemStackToItemStackRecipe, ?> MINERAL_EXTRACTING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.MINERAL_EXTRACTING, ItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.MINERAL_EXTRACTOR);

    public static final RVRecipeTypeWrapper<?, ItemStackToChemicalRecipe, ?> SCULK_EXTRACTING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SCULK_EXTRACTING, ItemStackToChemicalRecipe.class,
            -20, -12, 132, 62,
            MekUtMachines.SCULK_EXTRACTOR);

    public static final RVRecipeTypeWrapper<?, ItemStackToDoubleItemStackRecipe, ?> SHEARING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SHEARING, ItemStackToDoubleItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.SHEARING_MACHINE);

    public static final RVRecipeTypeWrapper<?, ItemStackItemStackToItemStackRecipe, ?> SPAWNING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SPAWNING, ItemStackItemStackToItemStackRecipe.class,
            -28, -16, 144, 54,
            MekUtMachines.SPAWNING_CHAMBER);

    public static final RVRecipeTypeWrapper<?, ItemStackToFluidRecipe, ?> SQUEEZING = new RVRecipeTypeWrapper<>(
            MekUtRecipeType.SQUEEZING, ItemStackToFluidRecipe.class,
            -20, -12, 132, 62,
            MekUtMachines.SQUEEZER);
}
