package takenokoshi.mekut.common.recipe;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import mekanism.common.recipe.MekanismRecipeType;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeManager;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModFileInfo;
import net.neoforged.neoforgespi.locating.IModFile;
import takenokoshi.mekut.api.recipes.CompositeInputToUniversalOutputRecipe;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.recipe.lookup.cache.CompositeInputRecipeCache;

public class QuantumForgeingRecipeType extends
        MekanismRecipeType<RecipeInput, CompositeInputToUniversalOutputRecipe, CompositeInputRecipeCache<CompositeInputToUniversalOutputRecipe>> {
    
    private final List<IAdditionalRuntimeQuantumForgingRecipePlugin> plugins;

    public QuantumForgeingRecipeType(ResourceLocation name) {
        super(name, CompositeInputRecipeCache::new);
        this.plugins = getPlugins();
    }

    private static List<IAdditionalRuntimeQuantumForgingRecipePlugin> getPlugins() {
        List<IAdditionalRuntimeQuantumForgingRecipePlugin> result = new ArrayList<>();
        ModList.get().getModFiles().stream()
                .map(IModFileInfo::getFile)
                .map(IModFile::getScanResult)
                .flatMap(scanData -> scanData.getAnnotatedBy(
                        AdditionalRuntimeQuantumForgingRecipePlugin.class,
                        ElementType.TYPE))
                .map(data -> {
                    try {
                        return Class.forName(data.clazz().getClassName());
                    } catch (Exception e) {
                        MekUt.LOGGER.warn("Failed to get Class : " + data.clazz().getClassName());
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .filter(IAdditionalRuntimeQuantumForgingRecipePlugin.class::isAssignableFrom)
                .map(pluginClass -> {
                    try {
                        return (IAdditionalRuntimeQuantumForgingRecipePlugin) pluginClass.getDeclaredConstructor()
                                .newInstance();
                    } catch (Exception e) {
                        MekUt.LOGGER.warn("Failed to load AdditionalRuntimeSynthesizingRecipePlugin : "
                                + pluginClass.getName());
                        return (IAdditionalRuntimeQuantumForgingRecipePlugin) null;
                    }
                })
                .filter(Objects::nonNull)
                .forEach(result::add);
        return result;
    }

    @Override
    protected @NotNull List<RecipeHolder<CompositeInputToUniversalOutputRecipe>> getRecipesUncached(
            @NotNull RecipeManager recipeManager, @Nullable RegistryAccess registryAccess) {
        List<RecipeHolder<CompositeInputToUniversalOutputRecipe>> result = new ArrayList<>(
                super.getRecipesUncached(recipeManager, registryAccess));
        for (IAdditionalRuntimeQuantumForgingRecipePlugin plugin : plugins) {
            result.addAll(plugin.additionalRecipes());
        }
        return Collections.unmodifiableList(result);
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    public static @interface AdditionalRuntimeQuantumForgingRecipePlugin {
    }

    public static interface IAdditionalRuntimeQuantumForgingRecipePlugin {
        List<RecipeHolder<CompositeInputToUniversalOutputRecipe>> additionalRecipes();
    }

}
