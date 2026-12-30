package takenokoshi.mekal.common.registration;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import mekanism.api.Upgrade;
import mekanism.api.text.IHasTextComponent;
import mekanism.api.text.IHasTranslationKey;
import mekanism.api.text.ILangEntry;
import mekanism.api.tier.ITier;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.attribute.AttributeCustomShape;
import mekanism.common.block.attribute.AttributeEnergy;
import mekanism.common.block.attribute.AttributeHasBounding;
import mekanism.common.block.attribute.AttributeMultiblock;
import mekanism.common.block.attribute.AttributeSideConfig;
import mekanism.common.block.attribute.AttributeSound;
import mekanism.common.block.attribute.AttributeUpgradeSupport;
import mekanism.common.block.attribute.Attributes;
import mekanism.common.block.attribute.Attributes.AttributeCustomPathType;
import mekanism.common.block.attribute.Attributes.AttributeMobSpawn;
import mekanism.common.block.prefab.BlockTile.BlockTileModel;
import mekanism.common.content.blocktype.BlockTypeTile;
import mekanism.common.content.blocktype.Machine;
import mekanism.common.content.blocktype.Machine.MachineBuilder;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.registration.INamedEntry;
import mekanism.common.registration.impl.BlockDeferredRegister;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.common.registration.impl.ContainerTypeDeferredRegister;
import mekanism.common.registration.impl.ContainerTypeRegistryObject;
import mekanism.common.registration.impl.ItemRegistryObject;
import mekanism.common.registration.impl.SoundEventRegistryObject;
import mekanism.common.registration.impl.TileEntityTypeDeferredRegister;
import mekanism.common.registration.impl.TileEntityTypeDeferredRegister.BlockEntityTypeBuilder;
import mekanism.common.registration.impl.TileEntityTypeRegistryObject;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

/** レジストリ易化のためのラッパー */
public class MachineRegistryObject<BE extends TileEntityMekanism, BLOCK extends BlockTileModel<BE, Machine<BE>>, CONTAINER extends MekanismTileContainer<BE>, ITEM extends BlockItem, T extends MachineRegistryObject<BE, BLOCK, CONTAINER, ITEM, T>>
        implements INamedEntry, ItemLike, IHasTextComponent, IHasTranslationKey, Supplier<Block> {

    private final BlockRegistryObject<BLOCK, ITEM> blockRegistryObject;
    private final TileEntityTypeRegistryObject<BE> tileRegistryObject;
    private final ContainerTypeRegistryObject<CONTAINER> containerRegistryObject;
    private final Machine<BE> blockType;
    public final ILangEntry descriptionEntry;

    public MachineRegistryObject(
            String name,
            BlockDeferredRegister blockRegister,
            TileEntityTypeDeferredRegister tileRegister,
            ContainerTypeDeferredRegister containerRegister,
            Function<Machine<BE>, BLOCK> blockCreator,
            BiFunction<BLOCK, Item.Properties, ITEM> itemCreator,
            BlockEntityConstructor<BE, Machine<BE>, BLOCK> beConstructor,
            UnaryOperator<BlockEntityTypeBuilder<BE>> beOperator,
            Class<BE> beClass,
            ContainerConstructor<BE, CONTAINER> contConstructor,
            ILangEntry entry) {

        blockType = MachineBuilder.createMachine(this::getTile, entry)
                .withGui(this::getContainer)
                .build();
        blockRegistryObject = blockRegister.register(name, () -> blockCreator.apply(blockType), itemCreator);
        tileRegistryObject = beOperator.apply(tileRegister
                .mekBuilder(blockRegistryObject,
                        (p, s) -> beConstructor.create(blockRegistryObject, p, s))
                .clientTicker(BE::tickClient)
                .serverTicker(BE::tickServer))
                .build();
        containerRegistryObject = containerRegister.register(name, beClass,
                (id, inv, be) -> contConstructor.create(getContainer(), id, inv, be));
        this.descriptionEntry = entry;

    }

    public MachineRegistryObject(
            String name,
            BlockDeferredRegister blockRegister,
            TileEntityTypeDeferredRegister tileRegister,
            ContainerTypeDeferredRegister containerRegister,
            Function<Machine<BE>, BLOCK> blockCreator,
            BiFunction<BLOCK, Item.Properties, ITEM> itemCreator,
            BlockEntityConstructor<BE, Machine<BE>, BLOCK> beConstructor,
            Class<BE> beClass,
            ContainerConstructor<BE, CONTAINER> contConstructor,
            ILangEntry entry) {
        this(name, blockRegister, tileRegister, containerRegister, blockCreator, itemCreator, beConstructor,
                builder -> builder, beClass, contConstructor, entry);
    }

    public MachineRegistryObject(
            String modid,
            String name,
            BlockDeferredRegister blockRegister,
            TileEntityTypeDeferredRegister tileRegister,
            ContainerTypeDeferredRegister containerRegister,
            Function<Machine<BE>, BLOCK> blockCreator,
            BiFunction<BLOCK, Item.Properties, ITEM> itemCreator,
            BlockEntityConstructor<BE, Machine<BE>, BLOCK> beConstructor,
            UnaryOperator<BlockEntityTypeBuilder<BE>> beOperator,
            Class<BE> beClass,
            ContainerConstructor<BE, CONTAINER> contConstructor) {
        this(name, blockRegister, tileRegister, containerRegister, blockCreator, itemCreator, beConstructor,
                beOperator, beClass, contConstructor, new MachineDescription(modid, name));
    }

    public MachineRegistryObject(
            String modid,
            String name,
            BlockDeferredRegister blockRegister,
            TileEntityTypeDeferredRegister tileRegister,
            ContainerTypeDeferredRegister containerRegister,
            Function<Machine<BE>, BLOCK> blockCreator,
            BiFunction<BLOCK, Item.Properties, ITEM> itemCreator,
            BlockEntityConstructor<BE, Machine<BE>, BLOCK> beConstructor,
            Class<BE> beClass,
            ContainerConstructor<BE, CONTAINER> contConstructor) {
        this(name, blockRegister, tileRegister, containerRegister, blockCreator, itemCreator, beConstructor,
                beClass, contConstructor, new MachineDescription(modid, name));
    }

    public BlockRegistryObject<BLOCK, ITEM> getBlock() {
        return blockRegistryObject;
    }

    @Override
    public BLOCK get() {
        return blockRegistryObject.get();
    }

    public TileEntityTypeRegistryObject<BE> getTile() {
        return tileRegistryObject;
    }

    public ContainerTypeRegistryObject<CONTAINER> getContainer() {
        return containerRegistryObject;
    }

    public BlockTypeTile<BE> getBlockType() {
        return blockType;
    }

    @Override
    public ResourceLocation getId() {
        return blockRegistryObject.getId();
    }

    @Override
    public Item asItem() {
        return blockRegistryObject.asItem();
    }

    @Override
    public Component getTextComponent() {
        return blockRegistryObject.getTextComponent();
    }

    @Override
    public String getTranslationKey() {
        return blockRegistryObject.getTranslationKey();
    }

    @SuppressWarnings("unchecked")
    public T self() {
        return (T) this;
    }

    public T forItemHolder(
            Consumer<ItemRegistryObject<ITEM>> consumer) {
        this.blockRegistryObject.forItemHolder(consumer);
        return self();
    }

    public T withSound(SoundEventRegistryObject<SoundEvent> soundRegistrar) {
        this.blockType.add(new Attribute[] { new AttributeSound(soundRegistrar) });
        return self();
    }

    public T withEnergyConfig(LongSupplier energyUsage, LongSupplier energyStorage) {
        this.blockType.add(new Attribute[] { new AttributeEnergy(energyUsage, energyStorage) });
        return self();
    }

    public T addSupportedUprades(Upgrade... upgrades) {
        if (this.blockType.has(AttributeUpgradeSupport.class)) {
            AttributeUpgradeSupport upgradeSupport = this.blockType.get(AttributeUpgradeSupport.class);
            Set<Upgrade> supprotedUpgrades = EnumSet.noneOf(Upgrade.class);
            supprotedUpgrades.addAll(upgradeSupport.supportedUpgrades());
            for (int i = 0; i < upgrades.length; i++) {
                supprotedUpgrades.add(upgrades[i]);
            }
            upgradeSupport = new AttributeUpgradeSupport(supprotedUpgrades);
            this.blockType.remove(AttributeUpgradeSupport.class);
            this.blockType.add(new Attribute[] { upgradeSupport });
        } else {
            this.blockType.add(new Attribute[] { new AttributeUpgradeSupport(Set.of(upgrades)) });
        }
        return self();
    }

    public T addSupportedUprades(String... upgradeNames) {
        List<Upgrade> upgrades = new ArrayList<>();
        for (String name : upgradeNames) {
            try {
                Upgrade upgrade = Upgrade.valueOf(name);
                upgrades.add(upgrade);
            } catch (Exception e) {
            }
        }
        return addSupportedUprades(upgrades.toArray(Upgrade[]::new));
    }

    public final T withBounding(AttributeHasBounding.HandleBoundingBlock boundingPosHandlers) {
        this.blockType.add(new Attribute[] { new AttributeHasBounding(boundingPosHandlers) });
        return self();
    }

    public final T withSideConfig(TransmissionType... types) {
        this.blockType.add(new Attribute[] { AttributeSideConfig.create(types) });
        return self();
    }

    @SafeVarargs
    public final T without(Class<? extends Attribute>... attrs) {
        this.blockType.remove(attrs);
        return self();
    }

    @SafeVarargs
    public final T with(Attribute.TileAttribute<BE>... attrs) {
        this.blockType.add(attrs);
        return self();
    }

    public final T with(Attribute... attrs) {
        this.blockType.add(attrs);
        return self();
    }

    public T withCustomShape(VoxelShape[] shape) {
        return (T) this.with(new AttributeCustomShape(shape));
    }

    public T withLight(int light) {
        return (T) this.with(new Attributes.AttributeLight(light));
    }

    public T withComputerSupport(String name) {
        return (T) this.with(new Attributes.AttributeComputerIntegration(name));
    }

    public T withComputerSupport(ITier tier, String name) {
        String var10001 = tier.getBaseTier().getLowerName();
        return (T) this.withComputerSupport(var10001 + name);
    }

    public final T externalMultiblock() {
        return (T) this.with(AttributeMultiblock.EXTERNAL, AttributeMobSpawn.WHEN_NOT_FORMED,
                AttributeCustomPathType.WHEN_NOT_FORMED);
    }

    public final T internalMultiblock() {
        return (T) this.with(AttributeMultiblock.INTERNAL, AttributeMobSpawn.WHEN_NOT_FORMED,
                AttributeCustomPathType.WHEN_NOT_FORMED);
    }

    private static class MachineDescription implements ILangEntry {
        private final String key;

        private MachineDescription(String modid, String machineName) {
            this.key = Util.makeDescriptionId("description", ResourceLocation.fromNamespaceAndPath(modid, machineName));
        }

        @Override
        public String getTranslationKey() {
            return key;
        };

    }
}
