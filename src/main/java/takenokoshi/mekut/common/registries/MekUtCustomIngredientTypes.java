package takenokoshi.mekut.common.registries;

import net.neoforged.neoforge.common.crafting.IngredientType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.recipe.ingredient.SpawnerCardbordBoxIngredient;

public class MekUtCustomIngredientTypes {
    public static final DeferredRegister<IngredientType<?>> INGREDIENT_TYPES = DeferredRegister
            .create(NeoForgeRegistries.INGREDIENT_TYPES, MekUt.MODID);

    public static final DeferredHolder<IngredientType<?>, IngredientType<SpawnerCardbordBoxIngredient>> SPAWNER_CARDBORD_BOX = INGREDIENT_TYPES
            .register("spawner_cardbord_box", () -> new IngredientType<>(SpawnerCardbordBoxIngredient.MAP_CODEC,
                    SpawnerCardbordBoxIngredient.STREAM_CODEC));
}
