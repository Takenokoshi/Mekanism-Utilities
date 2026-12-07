package takenokoshi.mekut.datagen.lang;

import java.util.EnumMap;
import java.util.Map;

import mekanism.common.registration.impl.DeferredChemical;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import takenokoshi.mekal.common.registration.MachineRegistryObject;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.common.registries.MekUtMetalType;

public class MekUtJapaneseLangProvider extends LanguageProvider {

    public MekUtJapaneseLangProvider(PackOutput output) {
        super(output, MekUt.MODID, "ja_jp");
    }

    @Override
    protected void addTranslations() {
        addMachine(MekUtMachines.FREEZING_MACHINE, "凍結機");
        addMachine(MekUtMachines.HYDRAULIC_EXTRACTOR, "水圧抽出機");
        addMachine(MekUtMachines.MINERAL_EXTRACTOR, "鉱物抽出機");
        addMachine(MekUtMachines.SQUEEZER, "圧搾機");
        addMachine(MekUtMachines.SUBMATERIAL_CONVERTER, "副素材変換機");

        addItem(MekUtItems.STANDARD_CONTROL_CIRCUIT, "標準制御回路");
        addItem(MekUtItems.EXTENDED_CONTROL_CIRCUIT, "拡張制御回路");
        addItem(MekUtItems.PRECISION_CONTROL_CIRCUIT, "精密制御回路");
        addItem(MekUtItems.MULTILAYER_CONTROL_CIRCUIT, "複層制御回路");

        addItem(MekUtItems.ENRICHED_GLOWSTONE, "濃縮グロウストーン");
        addItem(MekUtItems.CALCIUM_CARBIDE_DUST, "カルシウムカーバイドの粉");
        addItem(MekUtItems.CALCIUM_HYDROXIDE_DUST, "水酸化カルシウムの粉");
        addItem(MekUtItems.NONWOVEN_FABRIC, "不織布");
        addItem(MekUtItems.RAW_DIAMOND, "ダイヤモンドの原石");
        addItem(MekUtItems.NETHERITE_CRYSTAL, "ネザライトの結晶");
        addProcessingMaterials();

        addChemical(MekUtChemicals.GLOWSTONE, "グロウストーン");
        addChemical(MekUtChemicals.EMERALD, "エメラルド");
        addChemical(MekUtChemicals.GLOWSTONE_SOLVENT, "グロウストーン溶媒");
        addChemical(MekUtChemicals.SPENT_GLOWSTONE_SOLVENT, "使用済グロウストーン溶媒");

        addChemical(MekUtChemicals.ACETYLENE, "アセチレン");
        addChemical(MekUtChemicals.BENZENE, "ベンゼン");
        addChemical(MekUtChemicals.CYCLOHEXANE, "シクロヘキサン");
        addChemical(MekUtChemicals.KA_OIL, "KAオイル");
        addChemical(MekUtChemicals.ADIPIC_ACID, "アジピン酸");
        addChemical(MekUtChemicals.ADIPAMIDE, "アジポアミド");
        addChemical(MekUtChemicals.ADIPONITRILE, "アジポニトリル");
        addChemical(MekUtChemicals.HEXAMETHYLENE_DIAMINE, "ヘキサメチレンジアミン");
        addChemical(MekUtChemicals.I_II_DICHLOROETHANE, "1,2-ジクロロエタン");
        addChemical(MekUtChemicals.CHLOROETHYLENE, "クロロエチレン");
        addChemical(MekUtChemicals.POLYVINYL_CHLORIDE, "ポリ塩化ビニル");
        addChemical(MekUtChemicals.PROPYLENE, "プロピレン");
        addChemical(MekUtChemicals.POLYPROPYLENE, "ポリプロピレン");
        addChemical(MekUtChemicals.HYDROGEN_CHLORIDE_OXIGEN_MIXED_GAS, "塩化水素・酸素混合ガス");
        addChemical(MekUtChemicals.CARBON_MONOXIDE, "一酸化炭素");
        addChemical(MekUtChemicals.METHANOL, "メタノール");
    }

    protected void addMachine(MachineRegistryObject<?, ?, ?, ?, ?> machineRegistryObject, String translation) {
        addBlock(machineRegistryObject.getBlock(), translation);
        add("container.mekut." + machineRegistryObject.getId().getPath(), translation);
    }

    protected void addChemical(DeferredChemical<?> chemical, String translation) {
        add(chemical.getTranslationKey(), translation);
    }

    private void addProcessingMaterials() {
        final Map<MekUtMetalType, String> typeTranslations = new EnumMap<>(MekUtMetalType.class);
        typeTranslations.put(MekUtMetalType.ALUMINUM, "アルミニウム");
        typeTranslations.put(MekUtMetalType.TITANIUM, "チタン");
        typeTranslations.put(MekUtMetalType.CHROMIUM, "クロム");
        typeTranslations.put(MekUtMetalType.COBALT, "コバルト");
        typeTranslations.put(MekUtMetalType.NICKEL, "ニッケル");
        typeTranslations.put(MekUtMetalType.ZINC, "亜鉛");
        typeTranslations.put(MekUtMetalType.TUNGSTEN, "タングステン");
        typeTranslations.put(MekUtMetalType.IRIDIUM, "イリジウム");
        typeTranslations.put(MekUtMetalType.PLATINUM, "白金");
        typeTranslations.put(MekUtMetalType.REDSTONE, "レッドストーン");

        MekUtItems.METAL_CRYSTALS.forEach((type, item) -> {
            addItem(item, typeTranslations.get(type) + "の結晶");
        });
        MekUtItems.METAL_SHARDS.forEach((type, item) -> {
            addItem(item, typeTranslations.get(type) + "の欠片");
        });
        MekUtItems.METAL_CLUMPS.forEach((type, item) -> {
            addItem(item, typeTranslations.get(type) + "の凝塊");
        });
        MekUtItems.METAL_DIRTY_DUSTS.forEach((type, item) -> {
            addItem(item, "汚れた" + typeTranslations.get(type) + "の粉");
        });
    }

}
