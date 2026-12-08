package takenokoshi.mekut.datagen.model;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import takenokoshi.mekal.common.registration.MachineRegistryObject;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtMachines;

public class MekUtBlockModelProvider extends BlockStateProvider {

    public MekUtBlockModelProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MekUt.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        basicMachine(MekUtMachines.FREEZING_MACHINE, "block/machine/freezing_machine");
        basicMachine(MekUtMachines.LIFE_SYNTHESIZER, "block/machine/life_synthesizer");
        basicMachine(MekUtMachines.MINERAL_EXTRACTOR, "block/machine/mineral_extractor");
        basicMachine(MekUtMachines.SQUEEZER, "block/machine/squeezer");
        basicMachine(MekUtMachines.SUBMATERIAL_CONVERTER, "block/machine/submaterial_converter");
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

}
