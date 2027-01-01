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
                MekUtChemicals.DECAYED_NUCLEAR_WASTE,
                MekUtChemicals.RARE_EARTHS,
                MekUtChemicals.DEPLETED_URANIUM,
                MekUtChemicals.THORIUM,
                MekUtChemicals.URANIUM_233,
                MekUtChemicals.RADIUM_226,
                MekUtChemicals.LEAD_210,
                MekUtChemicals.BORON,
                MekUtChemicals.BERYLLIUM,
                MekUtChemicals.HELIUM,
                MekUtChemicals.HELIUM_3,
                MekUtChemicals.SODIUM_HYDROXIDE,
                MekUtChemicals.NITRIC_ACID,
                MekUtChemicals.AQUA_REGIA,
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
                MekUtChemicals.NETHERITE_SLURRY,
        }).forEach(this::addChemical);

        MekUtChemicals.METAL_DIRTY_SLURRIES.values().forEach(this::addChemical);
        MekUtChemicals.METAL_CLEAN_SLURRIES.values().forEach(this::addChemical);
        add(MekUtChemicals.KA_OIL.getTranslationKey(), "KA Oil");
        add(MekUtChemicals.I_II_DICHLOROETHANE.getTranslationKey(), "1,2-Dichloroethane");
        add(MekUtChemicals.HYDROGEN_CHLORIDE_OXIGEN_MIXED_GAS.getTranslationKey(),
                "Hydrogen Chloride-Oxygen Mixed Gas");

        addLang(MekUtMachines.BREEDING_CHAMBER.descriptionEntry,
                "A machine that feeds mobs to make them breed.");
        addLang(MekUtMachines.BUTCHERING_MACHINE.descriptionEntry,
                "A machine that obtains drops from mobs.");
        addLang(MekUtMachines.CHARGING_MACHINE.descriptionEntry,
                "A machine that electrifies items.");
        addLang(MekUtMachines.CHEMICAL_EXTRACTOR.descriptionEntry,
                "A machine that extracts chemicals efficiency.");
        addLang(MekUtMachines.FABRICATION_MACHINE.descriptionEntry,
                "A machine that fabricates machines and parts.");
        addLang(MekUtMachines.FEEDING_CHAMBER.descriptionEntry,
                "A machine that feeds mobs to promote their growth and recovery.");
        addLang(MekUtMachines.FREEZING_MACHINE.descriptionEntry,
                "A machine that freezes fluids into items.");
        addLang(MekUtMachines.HYDRAULIC_EXTRACTOR.descriptionEntry,
                "A machine that uses water to extract more materials from ores.");
        addLang(MekUtMachines.LIFE_SYNTHESIZER.descriptionEntry,
                "A machine that creates mobs.");
        addLang(MekUtMachines.MINERAL_EXTRACTOR.descriptionEntry,
                "A machine that extracts more minerals from ores.");
        addLang(MekUtMachines.NEUTRON_IRRADIATOR.descriptionEntry,
                "A specialized variant of the Solar Neutron Activator that uses neutron beams instead of solar neutrons to induce nuclear reactions.");
        addLang(MekUtMachines.PROTON_ACCLERATOR.descriptionEntry,
                "Consumes energy and hydrogen to fire proton beams.");
        addLang(MekUtMachines.SCULK_EXTRACTOR.descriptionEntry,
                "A machine that produces sculk using mobs as raw materials.");
        addLang(MekUtMachines.SHEARING_MACHINE.descriptionEntry,
                "A machine that shears mobs.");
        addLang(MekUtMachines.SPALLATION_MACHINE.descriptionEntry,
                "Bombards atomic nuclei with proton beams to induce spallation reactions, producing neutron beams and multiple nuclides.");
        addLang(MekUtMachines.SPAWNING_CHAMBER.descriptionEntry,
                "A machine that summons mobs.");
        addLang(MekUtMachines.SQUEEZER.descriptionEntry,
                "A machine that squeezes fluids out of items.");
        addLang(MekUtMachines.SUBMATERIAL_CONVERTER.descriptionEntry,
                "A machine that independently converts secondary materials for use in Metallurgic Infusers and Osmium Compressors.");
        addLang(MekUtMachines.SYNTHESIZING_CHAMBER.descriptionEntry,
                "A machine that makes material.");
        addLang(MekUtMachines.PROTON_BEAM_GENERATOR.descriptionEntry,
                "Consumes energy and hydrogen to fire proton beams.");

        addLang(MekUtMachines.RATIO_DISTRIBUTION_DEVICE.descriptionEntry,
                "Distribute items, fluids, and chemicals in the specified ratios.");

        addLang(MekUtLang.BEAMDIR_LEFT, "Beam Direction: Left");
        addLang(MekUtLang.BEAMDIR_RIGHT, "Beam Direction: Right");
        addLang(MekUtLang.BEAMDIR_TOGGLE, "Toggle Beam Direction.");
        addLang(MekUtLang.BEAM_PROTON, "Proton Beam");
        addLang(MekUtLang.BEAM_NEUTRON, "Neutron Beam");
        addLang(MekUtLang.BEAM_POWER, "Power of Beam:%1$s");
        addLang(MekUtLang.MEKUT, "Mekanism: Utlities");
        addLang(MekUtLang.SIDE_DATA_INPUT_OUTPUT1, "Input・Output(1)");
        addLang(MekUtLang.SIDE_DATA_INPUT_OUTPUT2, "Input・Output(2)");
        addLang(MekUtLang.UPGRADE_PRECISION, "Precision");
        addLang(MekUtLang.UPGRADE_PRECISION_DESCRIPTION, "Stabilizing the consumption of chemical.");
    }

}
