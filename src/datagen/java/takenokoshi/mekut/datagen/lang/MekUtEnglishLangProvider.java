package takenokoshi.mekut.datagen.lang;

import java.util.List;

import mekanism.common.registration.impl.DeferredChemical;
import net.minecraft.data.PackOutput;
import takenokoshi.mekal.datagen.lang.EnglishProvider;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.MekUtLang;
import takenokoshi.mekut.common.registries.MekUtBlocks;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtFluids;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;

public class MekUtEnglishLangProvider extends EnglishProvider {

    public MekUtEnglishLangProvider(PackOutput output) {
        super(output, MekUt.MODID);
    }

    @Override
    protected void addTranslations() {
        MekUtMachines.MACHINES.getMachines().forEach(this::addMachine);
        MekUtBlocks.BLOCKS.getPrimaryEntries().forEach(this::addBlock);
        MekUtFluids.FLUIDS.getBlockEntries().forEach(this::addBlock);
        MekUtItems.ITEMS.getEntries().forEach(this::addItem);
        List.of(new DeferredChemical[] {
                MekUtChemicals.GLOWSTONE,
                MekUtChemicals.EMERALD,
                MekUtChemicals.SCULK,
                MekUtChemicals.GLOWSTONE_SOLVENT,
                MekUtChemicals.SPENT_GLOWSTONE_SOLVENT,
                MekUtChemicals.ACETYLENE,
                MekUtChemicals.BENZENE,
                MekUtChemicals.CYCLOHEXANE,
                MekUtChemicals.ADIPIC_ACID,
                MekUtChemicals.ADIPAMIDE,
                MekUtChemicals.ADIPONITRILE,
                MekUtChemicals.HEXAMETHYLENE_DIAMINE,
                MekUtChemicals.POLYAMIDE_FIBER,
                MekUtChemicals.CHLOROETHYLENE,
                MekUtChemicals.POLYVINYL_CHLORIDE,
                MekUtChemicals.PROPYLENE,
                MekUtChemicals.POLYPROPYLENE,
                MekUtChemicals.CARBON_MONOXIDE,
                MekUtChemicals.METHANOL,
        }).forEach(this::addChemical);

        MekUtChemicals.METAL_DIRTY_SLURRIES.values().forEach(this::addChemical);
        MekUtChemicals.METAL_CLEAN_SLURRIES.values().forEach(this::addChemical);
        add(MekUtChemicals.KA_OIL.getTranslationKey(), "KA Oil");
        add(MekUtChemicals.I_II_DICHLOROETHANE.getTranslationKey(), "1,2-Dichloroethane");
        add(MekUtChemicals.HYDROGEN_CHLORIDE_OXIGEN_MIXED_GAS.getTranslationKey(),
                "Hydrogen Chloride-Oxigen Mixed Gas");

        addLang(MekUtLang.MEKUT, "Mekanism: Utlities");
    }

}
