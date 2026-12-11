package takenokoshi.mekut.datagen.model;

import java.util.Map;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import takenokoshi.mekal.common.registration.MachineRegistryObject;
import takenokoshi.mekal.datagen.model.CompositeModelAdvancedBuilder;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtFactoryType;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.common.tier.MekUtTier;

public class MekUtBlockModelProvider extends BlockStateProvider {

    private static final String PARTICLE = "particle";

    public MekUtBlockModelProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MekUt.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        basicMachine(MekUtMachines.BREEDING_CHAMBER, "block/machine/breeding_chamber");
        basicMachine(MekUtMachines.BUTCHERING_MACHINE, "block/machine/butchering_machine");
        basicMachine(MekUtMachines.CHARGING_MACHINE, "block/machine/charging_machine");
        basicMachine(MekUtMachines.FEEDING_CHAMBER, "block/machine/feeding_chamber");
        basicMachine(MekUtMachines.FREEZING_MACHINE, "block/machine/freezing_machine");
        basicMachine(MekUtMachines.HYDRAULIC_EXTRACTOR, "block/machine/hydraulic_extractor");
        basicMachine(MekUtMachines.LIFE_SYNTHESIZER, "block/machine/life_synthesizer");
        basicMachine(MekUtMachines.MINERAL_EXTRACTOR, "block/machine/mineral_extractor");
        basicMachine(MekUtMachines.SCULK_EXTRACTOR, "block/machine/sculk_extractor");
        basicMachine(MekUtMachines.SHEARING_MACHINE, "block/machine/shearing_machine");
        basicMachine(MekUtMachines.SPAWNING_CHAMBER, "block/machine/spawning_chamber");
        basicMachine(MekUtMachines.SQUEEZER, "block/machine/squeezer");
        basicMachine(MekUtMachines.SUBMATERIAL_CONVERTER, "block/machine/submaterial_converter");

        for (MekUtFactoryType<?, ?> factoryType : MekUtFactoryType.values()) {
            factory(MekUtMachines.FACTORIES.getMap(factoryType), factoryType.name + "_factory");
        }
    }

    private void basicMachine(MachineRegistryObject<?, ?, ?, ?, ?> machineRegistryObject, String path) {
        getVariantBuilder(machineRegistryObject.getBlock().value()).forAllStates(
                state -> {
                    Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);

                    return ConfiguredModel.builder()
                            .modelFile(models().getExistingFile(MekUt.rl(path)))
                            .rotationY(((int) facing.toYRot() + 180) % 360)
                            .build();
                });
        simpleBlockItem(machineRegistryObject.getBlock().value(),
                models().getExistingFile(MekUt.rl(path)));
    }

    private void factory(Map<MekUtTier, ? extends MachineRegistryObject<?, ?, ?, ?, ?>> factoryMap, String name) {
        factoryMap.forEach((tier, machineRegistryObject) -> {
            var model = models().getBuilder("block/factory/" + name + "/" + tier.name)
                    .texture(PARTICLE, modLoc("block/factory/" + name + "/bottom"))
                    .customLoader(CompositeModelAdvancedBuilder::begin)
                    .existingChild("base", modLoc("block/factory/" + name + "/base"))
                    .existingChild("led", modLoc("block/factory/led/" + tier.name))
                    .itemRenderOrder("base", "led")
                    .block()
                    .end();
            getVariantBuilder(machineRegistryObject.getBlock().value()).forAllStates(state -> {
                Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
                return ConfiguredModel.builder()
                        .modelFile(model)
                        .rotationY(((int) facing.toYRot() + 180) % 360)
                        .build();
            });
            simpleBlockItem(machineRegistryObject.getBlock().value(), model);
        });
    }

}
