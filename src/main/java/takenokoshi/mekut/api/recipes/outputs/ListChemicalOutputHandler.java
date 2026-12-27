package takenokoshi.mekut.api.recipes.outputs;

import java.util.List;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.outputs.IOutputHandler;
import takenokoshi.mekal.api.recipes.outputs.MekALOutputHelper;

public class ListChemicalOutputHandler implements IOutputHandler<List<ChemicalStack>> {

    private final List<IChemicalTank> tanks;
    private final RecipeError notEnoughSpaceError;

    public ListChemicalOutputHandler(List<IChemicalTank> tanks, RecipeError notEnoughSpaceError) {
        this.tanks = tanks;
        this.notEnoughSpaceError = notEnoughSpaceError;
    }

    @Override
    public void calculateOperationsCanSupport(OperationTracker tracker, List<ChemicalStack> toOutput) {
        if (toOutput.size() > tanks.size()) {
            tracker.addError(notEnoughSpaceError);
            tracker.updateOperations(0);
        }
        for (int i = 0; i < toOutput.size(); i++) {
            MekALOutputHelper.calculateOperationsCanSupport(tracker, notEnoughSpaceError, tanks.get(i),
                    toOutput.get(i));
        }
    }

    @Override
    public void handleOutput(List<ChemicalStack> toOutput, int operations) {
        for (int i = 0; i < Math.min(toOutput.size(), tanks.size()); i++) {
            MekALOutputHelper.handleOutput(tanks.get(i), toOutput.get(i), operations);
        }
    }
}
