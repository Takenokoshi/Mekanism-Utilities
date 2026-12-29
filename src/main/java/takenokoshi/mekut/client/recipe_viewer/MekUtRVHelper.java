package takenokoshi.mekut.client.recipe_viewer;

import java.util.List;

import net.minecraft.network.chat.Component;
import takenokoshi.mekut.api.recipes.SpallationRecipe;
import takenokoshi.mekut.common.MekUtLang;

public class MekUtRVHelper {

    public static List<Component> getNeutronIrradiationScreenTexts() {
        return List.of(new Component[] {
                MekUtLang.BEAM_NEUTRON.translate(),
                MekUtLang.BEAM_POWER.translate(10.0D),
        });
    }

    public static List<Component> getSpallationScreenTexts(SpallationRecipe recipe){
        return List.of(new Component[] {
                MekUtLang.BEAM_PROTON.translate(),
                MekUtLang.BEAM_POWER.translate(recipe.getProtonRequired()),
                MekUtLang.BEAM_NEUTRON.translate(),
                MekUtLang.BEAM_POWER.translate(recipe.getNeutronProduction()),
        });
    }
}
