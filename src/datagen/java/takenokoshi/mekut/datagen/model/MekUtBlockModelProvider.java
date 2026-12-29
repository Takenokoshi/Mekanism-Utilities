package takenokoshi.mekut.datagen.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import takenokoshi.mekal.common.registration.MachineRegistryObject;
import takenokoshi.mekal.datagen.model.CompositeModelAdvancedBuilder;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.block.attribute.MekUtBoundingHelper;
import takenokoshi.mekut.common.registries.MekUtBlocks;
import takenokoshi.mekut.common.registries.MekUtFactoryType;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.common.tier.MekUtTier;

public class MekUtBlockModelProvider extends BlockStateProvider {

    public static final ExistingFileHelper.ResourceType TEXTURE = new ExistingFileHelper.ResourceType(
            PackType.CLIENT_RESOURCES, ".png", "textures");
    protected static final ExistingFileHelper.ResourceType MODEL = new ExistingFileHelper.ResourceType(
            PackType.CLIENT_RESOURCES, ".json", "models");
    private static final String PARTICLE = "particle";

    protected final ExistingFileHelper exFileHelper;

    public MekUtBlockModelProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MekUt.MODID, exFileHelper);
        this.exFileHelper = exFileHelper;
    }

    @Override
    protected void registerStatesAndModels() {
        basicMachine(MekUtMachines.BREEDING_CHAMBER, "block/machine/breeding_chamber");
        basicMachine(MekUtMachines.BUTCHERING_MACHINE, "block/machine/butchering_machine");
        basicMachine(MekUtMachines.CHARGING_MACHINE, "block/machine/charging_machine");
        basicMachine(MekUtMachines.CHEMICAL_EXTRACTOR, "block/machine/chemical_extractor");
        basicMachine(MekUtMachines.FABRICATION_MACHINE, "block/machine/fabrication_machine");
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
        basicMachine(MekUtMachines.SYNTHESIZING_CHAMBER, "block/machine/synthesizing_chamber");

        for (MekUtFactoryType<?, ?> factoryType : MekUtFactoryType.values()) {
            factory(MekUtMachines.FACTORIES.getMap(factoryType), factoryType.name + "_factory");
        }

        basicMachine(MekUtMachines.RATIO_DISTRIBUTION_DEVICE, "block/misc/ratio_distribution_device");

        simpleBlockWithItem(MekUtBlocks.GLOWING_OBSIDIAN.value(),
                models().cubeAll("block/misc/glowing_obsidian", modLoc("block/misc/glowing_obsidian")));
        simpleBlockWithItem(MekUtBlocks.OBSIDIAN_CASING.value(),
                models().cubeAll("block/misc/obsidian_casing", modLoc("block/misc/obsidian_casing")));
        simpleBlockWithItem(MekUtBlocks.BEAM_INTERFACE.value(),
                models().cubeAll("block/misc/beam_interface", modLoc("block/misc/beam_interface")));

        protonAcclerator();
        basicSizeBeamReceptor(
                "block/machine/spallation_machine",
                MekUt.rl("block/machine/spallation_machine_front"),
                MekUtMachines.SPALLATION_MACHINE);
        basicSizeBeamReceptor(
                "block/machine/neutron_irradiator",
                MekUt.rl("block/machine/neutron_irradiator_front"),
                MekUtMachines.NEUTRON_IRRADIATOR);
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

    private void basicSizeBeamReceptor(String modelLoc, ResourceLocation frontModel,
            MachineRegistryObject<?, ?, ?, ?, ?> targetMachine) {

        var builder = models().getBuilder(modelLoc)
                .texture(PARTICLE, MekUt.rl("block/misc/obsidian_casing"))
                .customLoader(CompositeModelAdvancedBuilder::begin);
        List<String> renderOrder = new ArrayList<>();

        renderOrder.add("front");
        builder.modifiedExistingChildStart("front", frontModel)
                .rootTransforms()
                .translation(0, 1, -1)
                .backToModifiedChildBuilder()
                .backToCompositeBuilder();

        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                for (int y = 2; y >= 0; y--) {
                    if (x * (y - 1) * z != 0 || (x == 0 && y == 1 && z != 1)) {
                        continue;
                    } else if (x * (y - 1) != 0 || (y - 1) * z != 0 || z * x != 0) {
                        renderOrder.add("pos_" + x + "_" + y + "_" + z);
                        builder.modifiedExistingChildStart("pos_" + x + "_" + y + "_" + z,
                                MekUt.rl("block/misc/obsidian_casing"))
                                .rootTransforms()
                                .translation(x, y, z)
                                .backToModifiedChildBuilder()
                                .backToCompositeBuilder();
                    } else {
                        renderOrder.add("pos_" + x + "_" + y + "_" + z);
                        builder.modifiedExistingChildStart("pos_" + x + "_" + y + "_" + z,
                                MekUt.rl("block/misc/beam_interface"))
                                .rootTransforms()
                                .translation(x, y, z)
                                .backToModifiedChildBuilder()
                                .backToCompositeBuilder();
                    }
                }
            }
        }

        var model = builder
                .block()
                .itemRenderOrder(renderOrder.toArray(String[]::new))
                .end();

        getVariantBuilder(targetMachine.getBlock().value()).forAllStates(state -> {
            Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
            return ConfiguredModel.builder()
                    .modelFile(model)
                    .rotationY(((int) facing.toYRot() + 180) % 360)
                    .build();
        });

        largeStructureItemModel(targetMachine, model.getUncheckedLocation(), 0.20f, 0, -2F, 0);
    }

    private void protonAcclerator() {
        var builder = models().getBuilder("block/machine/proton_acclerator")
                .texture(PARTICLE, MekUt.rl("block/misc/obsidian_casing"))
                .customLoader(CompositeModelAdvancedBuilder::begin);

        List<String> renderOrder = new ArrayList<>();
        renderOrder.add("base");
        builder.modifiedExistingChildStart("base", MekUt.rl("block/machine/proton_acclerator_base"))
                .rootTransforms()
                .translation(0, 1, 0)
                .backToModifiedChildBuilder()
                .backToCompositeBuilder();
        for (int x = -7; x <= 7; x++) {
            for (int z = -1; z <= 13; z++) {
                for (int y = 0; y <= 2; y++) {
                    if (!MekUtBoundingHelper.protonAcceleratorBound(-z, x, y)) {
                        continue;
                    }
                    if (-1 <= x && x <= 1 && -1 <= z && z <= 1) {
                        continue;
                    }
                    String posName = "pos_" + x + "_" + y + "_" + z;
                    renderOrder.add(posName);
                    boolean isPort = false;
                    if (x == 0) {
                        if (z == 0 && y != 1) {
                            isPort = true;
                        }
                        if (y == 1 && (z == 1 || z == -1)) {
                            isPort = true;
                        }
                    }
                    if ((x == -7 || x == 7) && y == 1 && z == 0) {
                        isPort = true;
                    }
                    builder.modifiedExistingChildStart(posName, isPort
                            ? MekUt.rl("block/misc/beam_interface")
                            : MekUt.rl("block/misc/obsidian_casing"))
                            .rootTransforms()
                            .translation(x, y, z)
                            .backToModifiedChildBuilder()
                            .backToCompositeBuilder();
                }
            }
        }

        var model = builder
                .block()
                .itemRenderOrder(renderOrder.toArray(String[]::new))
                .end();

        getVariantBuilder(MekUtMachines.PROTON_ACCLERATOR.getBlock().value()).forAllStates(state -> {
            Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
            return ConfiguredModel.builder()
                    .modelFile(model)
                    .rotationY(((int) facing.toYRot() + 180) % 360)
                    .build();
        });

        largeStructureItemModel(MekUtMachines.PROTON_ACCLERATOR, model.getUncheckedLocation(), 0.05f, 3.5F, -1, -7);

    }

    private void largeStructureItemModel(
            MachineRegistryObject<?, ?, ?, ?, ?> targetMachine,
            ResourceLocation blockModel,
            float scale,
            float tlanslationx,
            float translationy,
            float translationz) {
        var builder = itemModels()
                .withExistingParent(
                        targetMachine.getId().getPath(),
                        blockModel);

        builder.transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                .translation(tlanslationx, translationy, translationz)
                .rotation(75, 45, 0)
                .scale(scale, scale, scale);
        builder.transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND)
                .translation(tlanslationx, translationy, translationz)
                .rotation(75, 45, 0)
                .scale(scale, scale, scale);
        builder.transforms()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                .rotation(0, 45, 0)
                .scale(scale, scale, scale);
        builder.transforms()
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND)
                .rotation(0, 225, 0)
                .scale(scale, scale, scale);
        builder.transforms()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                .rotation(0, 45, 0)
                .scale(scale, scale, scale);
        builder.transforms()
                .transform(ItemDisplayContext.GROUND)
                .translation(tlanslationx, translationy, translationz)
                .scale(scale);
        builder.transforms()
                .transform(ItemDisplayContext.GUI)
                .translation(tlanslationx, translationy, translationz)
                .rotation(30, 225, 0)
                .scale(scale);
        builder.transforms()
                .transform(ItemDisplayContext.HEAD)
                .translation(tlanslationx, translationy, translationz);
        builder.transforms()
                .transform(ItemDisplayContext.FIXED)
                .translation(tlanslationx, translationy, translationz)
                .scale(scale);
    }

}
