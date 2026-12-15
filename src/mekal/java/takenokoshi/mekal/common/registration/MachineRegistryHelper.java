package takenokoshi.mekal.common.registration;

import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

import mekanism.api.recipes.ItemStackToChemicalRecipe;
import mekanism.api.recipes.ItemStackToFluidRecipe;
import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.api.recipes.vanilla_input.SingleFluidRecipeInput;
import mekanism.common.attachments.containers.ContainerType;
import mekanism.common.attachments.containers.chemical.ChemicalTanksBuilder;
import mekanism.common.attachments.containers.fluid.FluidTanksBuilder;
import mekanism.common.attachments.containers.item.ItemSlotsBuilder;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.cache.DoubleInputRecipeCache;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.DoubleItem;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleFluid;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleItem;
import mekanism.common.recipe.lookup.cache.SingleInputRecipeCache;
import mekanism.common.registration.impl.ItemRegistryObject;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import takenokoshi.mekal.api.recipes.FluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackFluidToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackItemStackToItemStackRecipe;
import takenokoshi.mekal.api.recipes.ItemStackToDoubleItemStackRecipe;
import takenokoshi.mekal.api.recipes.vanilla_input.SingleItemFluidRecipeInput;
import takenokoshi.mekal.common.recipe.lookup.cache.MekALInputRecipeCache.ItemFluid;
import takenokoshi.mekal.common.tile.machine.TileEntityFluidToItemStackMachine;
import takenokoshi.mekal.common.tile.machine.TileEntityItemStackFluidToItemStackMachine;
import takenokoshi.mekal.common.tile.machine.TileEntityItemStackToFluidMachine;

public class MachineRegistryHelper {
    public static <ITEM extends Item> void addAttachmentOnlyContainersElectricMachine(
            ItemRegistryObject<ITEM> itemHolder,
            IMekanismRecipeTypeProvider<SingleRecipeInput, ItemStackToItemStackRecipe, SingleItem<ItemStackToItemStackRecipe>> recipeType) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addInput(recipeType, SingleInputRecipeCache::containsInput)
                        .addOutput()
                        .addEnergy()
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemToItemFactory(
            ItemRegistryObject<ITEM> itemHolder, int processes) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(processes)
                        .addOutput(processes)
                        .addEnergy()
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemFluidToItemMachine(
            ItemRegistryObject<ITEM> itemHolder,
            IMekanismRecipeTypeProvider<SingleItemFluidRecipeInput, ItemStackFluidToItemStackRecipe, ItemFluid<ItemStackFluidToItemStackRecipe>> recipeType) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addInput(recipeType, DoubleInputRecipeCache::containsInputA)
                        .addBasic(1)
                        .addOutput(2)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.FLUID, () -> FluidTanksBuilder.builder()
                        .addBasic(TileEntityItemStackFluidToItemStackMachine.MAX_FLUID,
                                fluid -> recipeType.getInputCache().containsInputB(null, fluid))
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemFluidToItemFactory(
            ItemRegistryObject<ITEM> itemHolder,
            IntSupplier capacity,
            int processes) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(processes + 1)
                        .addOutput(processes + 1)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.FLUID, () -> FluidTanksBuilder.builder()
                        .addBasic(capacity)
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemFluidToItemFactory(
            ItemRegistryObject<ITEM> itemHolder,
            int processes) {
        addAttachmentOnlyContainersItemFluidToItemFactory(itemHolder,
                () -> TileEntityItemStackFluidToItemStackMachine.MAX_FLUID, processes);
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemToFluidMachine(
            ItemRegistryObject<ITEM> itemHolder,
            IMekanismRecipeTypeProvider<SingleRecipeInput, ItemStackToFluidRecipe, SingleItem<ItemStackToFluidRecipe>> recipeType) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addInput(recipeType, SingleInputRecipeCache::containsInput)
                        .addOutput()
                        .addFluidDrainSlot(0)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.FLUID, () -> FluidTanksBuilder.builder()
                        .addBasic(TileEntityItemStackToFluidMachine.MAX_FLUID)
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemToFluidFactory(
            ItemRegistryObject<ITEM> itemHolder, IntSupplier capacity, int processes) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(processes + 2)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.FLUID, () -> {
                    FluidTanksBuilder builder = FluidTanksBuilder.builder();
                    for (int i = 0; i < processes; i++) {
                        builder.addBasic(capacity);
                    }
                    return builder.build();
                });
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersFluidToItemMachine(
            ItemRegistryObject<ITEM> itemHolder,
            IMekanismRecipeTypeProvider<SingleFluidRecipeInput, FluidToItemStackRecipe, SingleFluid<FluidToItemStackRecipe>> recipeType) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addOutput(1)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.FLUID, () -> FluidTanksBuilder.builder()
                        .addBasic(TileEntityFluidToItemStackMachine.MAX_FLUID,
                                fluid -> recipeType.getInputCache().containsInput(null, fluid))
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersFluidToItemFactory(
            ItemRegistryObject<ITEM> itemHolder,
            IntSupplier capacity,
            int processes) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addOutput(processes)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.FLUID, () -> {
                    FluidTanksBuilder builder = FluidTanksBuilder.builder();
                    for (int i = 0; i < processes; i++) {
                        builder.addBasic(capacity);
                    }
                    return builder.build();
                });
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersFluidToItemFactory(
            ItemRegistryObject<ITEM> itemHolder,
            int processes) {
        addAttachmentOnlyContainersFluidToItemFactory(itemHolder, () -> TileEntityFluidToItemStackMachine.MAX_FLUID,
                processes);
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemItemToItemMachine(
            ItemRegistryObject<ITEM> itemHolder,
            IMekanismRecipeTypeProvider<RecipeInput, ItemStackItemStackToItemStackRecipe, DoubleItem<ItemStackItemStackToItemStackRecipe>> recipeType) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addInput(recipeType, DoubleInputRecipeCache::containsInputA)
                        .addInput(recipeType, DoubleInputRecipeCache::containsInputB)
                        .addOutput()
                        .addEnergy()
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemItemToItemFactory(
            ItemRegistryObject<ITEM> itemHolder, int processes) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(processes + 1)
                        .addOutput(processes)
                        .addEnergy()
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemToDoubleItemMachine(
            ItemRegistryObject<ITEM> itemHolder,
            IMekanismRecipeTypeProvider<SingleRecipeInput, ItemStackToDoubleItemStackRecipe, SingleItem<ItemStackToDoubleItemStackRecipe>> recipeType) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addInput(recipeType, SingleInputRecipeCache::containsInput)
                        .addOutput()
                        .addOutput()
                        .addEnergy()
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemToDoubleItemFactory(
            ItemRegistryObject<ITEM> itemHolder, int processes) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(processes)
                        .addOutput(processes * 2)
                        .addEnergy()
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemToChemicalMachine(
            ItemRegistryObject<ITEM> itemHolder,
            IMekanismRecipeTypeProvider<SingleRecipeInput, ItemStackToChemicalRecipe, SingleItem<ItemStackToChemicalRecipe>> recipeType) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addInput(recipeType, SingleInputRecipeCache::containsInput)
                        .addChemicalDrainSlot(0)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                        .addBasic(10_000L)
                        .build());
    }

    public static <ITEM extends Item> void addAttachmentOnlyContainersItemToChemicalFactory(
            ItemRegistryObject<ITEM> itemHolder,
            LongSupplier capacity,
            int processes) {
        itemHolder
                .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                        .addBasic(processes + 1)
                        .addEnergy()
                        .build())
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> {
                    ChemicalTanksBuilder builder = ChemicalTanksBuilder.builder();
                    for (int i = 0; i < processes; i++) {
                        builder.addBasic(capacity);
                    }
                    return builder.build();
                });
    }
}
