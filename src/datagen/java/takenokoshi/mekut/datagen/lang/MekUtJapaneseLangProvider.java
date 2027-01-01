package takenokoshi.mekut.datagen.lang;

import java.util.EnumMap;
import java.util.Map;

import mekanism.api.text.IHasTranslationKey;
import mekanism.common.registration.impl.DeferredChemical;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.common.data.LanguageProvider;
import takenokoshi.mekal.common.registration.MachineRegistryObject;
import takenokoshi.mekut.common.MekUt;
import takenokoshi.mekut.common.MekUtLang;
import takenokoshi.mekut.common.registries.MekUtChemicals;
import takenokoshi.mekut.common.registries.MekUtFactoryType;
import takenokoshi.mekut.common.registries.MekUtFluids;
import takenokoshi.mekut.common.registries.MekUtItems;
import takenokoshi.mekut.common.registries.MekUtMachines;
import takenokoshi.mekut.common.registries.MekUtMetalType;
import takenokoshi.mekut.common.tier.MekUtTier;

public class MekUtJapaneseLangProvider extends LanguageProvider {

    public MekUtJapaneseLangProvider(PackOutput output) {
        super(output, MekUt.MODID, "ja_jp");
    }

    @Override
    protected void addTranslations() {
        addMachine(MekUtMachines.BREEDING_CHAMBER, "繫殖室");
        addMachine(MekUtMachines.BUTCHERING_MACHINE, "屠畜機");
        addMachine(MekUtMachines.CHARGING_MACHINE, "帯電機");
        addMachine(MekUtMachines.CHEMICAL_EXTRACTOR, "化学抽出機");
        addMachine(MekUtMachines.FABRICATION_MACHINE, "製造機");
        addMachine(MekUtMachines.FEEDING_CHAMBER, "給餌室");
        addMachine(MekUtMachines.FREEZING_MACHINE, "凍結機");
        addMachine(MekUtMachines.HYDRAULIC_EXTRACTOR, "水圧抽出機");
        addMachine(MekUtMachines.LIFE_SYNTHESIZER, "生命合成機");
        addMachine(MekUtMachines.MINERAL_EXTRACTOR, "鉱物抽出機");
        addMachine(MekUtMachines.NEUTRON_IRRADIATOR, "中性子照射機");
        addMachine(MekUtMachines.PROTON_ACCLERATOR, "陽子加速機");
        addMachine(MekUtMachines.SCULK_EXTRACTOR, "スカルク抽出機");
        addMachine(MekUtMachines.SHEARING_MACHINE, "刈取機");
        addMachine(MekUtMachines.SPALLATION_MACHINE, "陽子線核破砕機");
        addMachine(MekUtMachines.SPAWNING_CHAMBER, "召喚室");
        addMachine(MekUtMachines.SQUEEZER, "圧搾機");
        addMachine(MekUtMachines.SUBMATERIAL_CONVERTER, "副素材変換機");
        addMachine(MekUtMachines.SYNTHESIZING_CHAMBER, "合成室");

        final Map<MekUtTier, String> tierNames = new EnumMap<>(MekUtTier.class);
        tierNames.put(MekUtTier.BASIC_STANDARD, "基本標準");
        tierNames.put(MekUtTier.ADVANCED_EXTENDED, "発展拡張");
        tierNames.put(MekUtTier.ELITE_PRECISION, "精鋭精密");
        tierNames.put(MekUtTier.ULTIMATE_MULTILAYER, "究極複層");

        for (final MekUtTier tier : MekUtTier.values()) {
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.BREEDING, tier),
                    tierNames.get(tier) + "繫殖ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.BUTCHERING, tier),
                    tierNames.get(tier) + "屠畜ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.CHARGING, tier),
                    tierNames.get(tier) + "帯電ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.FEEDING, tier),
                    tierNames.get(tier) + "給餌ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.FREEZING, tier),
                    tierNames.get(tier) + "凍結ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.HYDRAULIC_EXTRACTION, tier),
                    tierNames.get(tier) + "水圧抽出ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.LIFE_SYNTHESIS, tier),
                    tierNames.get(tier) + "生命合成ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.MINERAL_EXTRACTION, tier),
                    tierNames.get(tier) + "鉱物抽出ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.SCULK_EXTRACTION, tier),
                    tierNames.get(tier) + "スカルク抽出ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.SHEARING, tier),
                    tierNames.get(tier) + "刈取ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.SPAWNING, tier),
                    tierNames.get(tier) + "召喚ファクトリー");
            addMachine(MekUtMachines.FACTORIES.get(MekUtFactoryType.SQUEEZING, tier),
                    tierNames.get(tier) + "圧搾ファクトリー");
        }
        addMachine(MekUtMachines.RATIO_DISTRIBUTION_DEVICE, "比率分配装置");

        addLang(MekUtMachines.BREEDING_CHAMBER.descriptionEntry, "モブに食料を与えて繫殖させる機械です。");
        addLang(MekUtMachines.BUTCHERING_MACHINE.descriptionEntry, "モブからドロップアイテムを入手する機械です。");
        addLang(MekUtMachines.CHARGING_MACHINE.descriptionEntry, "アイテムに電気を帯びさせる機械です。");
        addLang(MekUtMachines.CHEMICAL_EXTRACTOR.descriptionEntry, "化学物質の抽出を効率よく行う機械です。");
        addLang(MekUtMachines.FABRICATION_MACHINE.descriptionEntry, "機械や部品を作成する機械です。");
        addLang(MekUtMachines.FEEDING_CHAMBER.descriptionEntry, "モブに食料を与えて成長や回復を促す機械です。");
        addLang(MekUtMachines.FREEZING_MACHINE.descriptionEntry, "液体を冷やしてアイテムにする機械です。");
        addLang(MekUtMachines.HYDRAULIC_EXTRACTOR.descriptionEntry, "水を消費して鉱石からより多くの素材を入手する機械です。");
        addLang(MekUtMachines.LIFE_SYNTHESIZER.descriptionEntry, "モブを作り出す機械です。");
        addLang(MekUtMachines.MINERAL_EXTRACTOR.descriptionEntry, "鉱石からより多くの鉱物を得られる機械です。");
        addLang(MekUtMachines.NEUTRON_IRRADIATOR.descriptionEntry, "太陽中性子の代わりに中性子ビームを照射することで、太陽中性子反応機と同様の核反応を引き起こす特殊な装置。");
        addLang(MekUtMachines.PROTON_ACCLERATOR.descriptionEntry,"エネルギーと水素を消費して陽子ビームを発射します。");
        addLang(MekUtMachines.SCULK_EXTRACTOR.descriptionEntry, "モブを原料にスカルクを生産する機械です。");
        addLang(MekUtMachines.SHEARING_MACHINE.descriptionEntry, "モブから刈り取る機械です。");
        addLang(MekUtMachines.SPALLATION_MACHINE.descriptionEntry, "陽子ビームを原子核に衝突させて核破砕反応を引き起こし、中性子ビームと複数の核種を生成する。");
        addLang(MekUtMachines.SPAWNING_CHAMBER.descriptionEntry, "モブを召喚する機械です。");
        addLang(MekUtMachines.SQUEEZER.descriptionEntry, "アイテムから液体を絞り出す機械です。");
        addLang(MekUtMachines.SUBMATERIAL_CONVERTER.descriptionEntry, "冶金吹込機やオスミウム圧縮機の為の副素材変換を独立して行う機械です。");
        addLang(MekUtMachines.SYNTHESIZING_CHAMBER.descriptionEntry, "複数の素材を組み合わせて新たな素材を作成する機械です。");
        addLang(MekUtMachines.PROTON_BEAM_GENERATOR.descriptionEntry, "エネルギーと水素を消費して陽子ビームを発射します。");

        addLang(MekUtMachines.RATIO_DISTRIBUTION_DEVICE.descriptionEntry, "アイテム・液体・化学物質を指定の比率で分配します。");

        addBlock(MekUtFluids.GLOWSTONE_SOLVENT::getBlock, "グロウストーン溶媒");
        addBlock(MekUtFluids.SODIUM_HYDROXIDE::getBlock, "水酸化ナトリウム");

        addItem(MekUtItems.STANDARD_CONTROL_CIRCUIT, "標準制御回路");
        addItem(MekUtItems.EXTENDED_CONTROL_CIRCUIT, "拡張制御回路");
        addItem(MekUtItems.PRECISION_CONTROL_CIRCUIT, "精密制御回路");
        addItem(MekUtItems.MULTILAYER_CONTROL_CIRCUIT, "複層制御回路");

        addItem(MekUtItems.BASIC_STANDARD_TIER_INSTALLER, "基本標準ティアインストーラー");
        addItem(MekUtItems.ADVANCED_EXTENDED_TIER_INSTALLER, "発展拡張ティアインストーラー");
        addItem(MekUtItems.ELITE_PRECISION_TIER_INSTALLER, "精鋭精密ティアインストーラー");
        addItem(MekUtItems.ULTIMATE_MULTILAYER_TIER_INSTALLER, "究極複層ティアインストーラー");
        addItem(MekUtItems.ULTIMATE_MULTILAYER_DIRECT_INSTALLER, "究極複層ダイレクトインストーラー");

        addItem(MekUtItems.ENRICHED_GLOWSTONE, "濃縮グロウストーン");
        addItem(MekUtItems.ENRICHED_EMERALD, "濃縮エメラルド");
        addItem(MekUtItems.INACTIVE_MAGNET, "磁石の素");
        addItem(MekUtItems.MAGNET, "磁石");
        addItem(MekUtItems.BORAX, "ホウ砂");
        addItem(MekUtItems.RARE_EARTH_DUST, "レアアースの粉");
        addItem(MekUtItems.CALCIUM_CARBIDE_DUST, "カルシウムカーバイドの粉");
        addItem(MekUtItems.CALCIUM_HYDROXIDE_DUST, "水酸化カルシウムの粉");
        addItem(MekUtItems.NONWOVEN_FABRIC, "不織布");
        addItem(MekUtItems.SALTPETER, "硝石");
        addItem(MekUtItems.RAW_DIAMOND, "ダイヤモンドの原石");
        addItem(MekUtItems.QUARTZ_CLUSTER, "クォーツの塊");
        addItem(MekUtItems.NETHERITE_CRYSTAL, "ネザライトの結晶");
        addItem(MekUtItems.NETHERITE_FRAGMENT, "ネザライトの小片");
        addItem(MekUtItems.NETHERITE_PELLET, "ネザライトペレット");
        addProcessingMaterials();

        addChemical(MekUtChemicals.GLOWSTONE, "グロウストーン");
        addChemical(MekUtChemicals.EMERALD, "エメラルド");
        addChemical(MekUtChemicals.SCULK, "スカルク");
        addChemical(MekUtChemicals.GLOWSTONE_SOLVENT, "グロウストーン溶媒");
        addChemical(MekUtChemicals.SPENT_GLOWSTONE_SOLVENT, "使用済グロウストーン溶媒");
        addChemical(MekUtChemicals.DECAYED_NUCLEAR_WASTE, "減衰済核廃棄物");
        addChemical(MekUtChemicals.RARE_EARTHS, "レアアース");
        addChemical(MekUtChemicals.DEPLETED_URANIUM, "劣化ウラン");
        addChemical(MekUtChemicals.THORIUM, "トリウム");
        addChemical(MekUtChemicals.URANIUM_233, "ウラン233");
        addChemical(MekUtChemicals.RADIUM_226, "ラジウム226");
        addChemical(MekUtChemicals.LEAD_210, "鉛210");
        addChemical(MekUtChemicals.BORON, "ホウ素");
        addChemical(MekUtChemicals.BERYLLIUM, "ベリリウム");
        addChemical(MekUtChemicals.HELIUM, "ヘリウム");
        addChemical(MekUtChemicals.HELIUM_3, "ヘリウム3");
        addChemical(MekUtChemicals.SODIUM_HYDROXIDE, "水酸化ナトリウム");
        addChemical(MekUtChemicals.NITRIC_ACID, "硝酸");
        addChemical(MekUtChemicals.AQUA_REGIA, "王水");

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
        addChemical(MekUtChemicals.NETHERITE_SLURRY, "ネザライトの懸濁液");

        final Map<DyeColor, String> colorNames = new EnumMap<>(DyeColor.class);
        colorNames.put(DyeColor.WHITE, "白色");
        colorNames.put(DyeColor.ORANGE, "橙色");
        colorNames.put(DyeColor.MAGENTA, "赤紫色");
        colorNames.put(DyeColor.LIGHT_BLUE, "空色");
        colorNames.put(DyeColor.YELLOW, "黄色");
        colorNames.put(DyeColor.LIME, "黄緑色");
        colorNames.put(DyeColor.PINK, "桃色");
        colorNames.put(DyeColor.GRAY, "灰色");
        colorNames.put(DyeColor.LIGHT_GRAY, "薄灰色");
        colorNames.put(DyeColor.CYAN, "青緑色");
        colorNames.put(DyeColor.PURPLE, "紫色");
        colorNames.put(DyeColor.BLUE, "青色");
        colorNames.put(DyeColor.BROWN, "茶色");
        colorNames.put(DyeColor.GREEN, "緑色");
        colorNames.put(DyeColor.RED, "赤色");
        colorNames.put(DyeColor.BLACK, "黒色");

        addItem(MekUtItems.CHICKEN, "鶏");
        addItem(MekUtItems.BABY_CHICKEN, "子鶏");
        addItem(MekUtItems.PIG, "豚");
        addItem(MekUtItems.BABY_PIG, "仔豚");
        addItem(MekUtItems.COW, "牛");
        addItem(MekUtItems.BABY_COW, "仔牛");
        addItem(MekUtItems.RABBIT, "兎");
        addItem(MekUtItems.BABY_RABBIT, "子兎");
        addItem(MekUtItems.HOGLIN, "ホグリン");
        addItem(MekUtItems.BABY_HOGLIN, "子ホグリン");
        addItem(MekUtItems.MOOSHROOM, "ムーシュルーム");
        addItem(MekUtItems.BABY_MOOSHROOM, "子ムーシュルーム");
        addItem(MekUtItems.BROWN_MOOSHROOM, "茶ムーシュルーム");
        addItem(MekUtItems.BABY_BROWN_MOOSHROOM, "子茶ムーシュルーム");
        for (DyeColor color : DyeColor.values()) {
            addItem(MekUtItems.SHEEPS.get(color), colorNames.get(color) + "の羊");
            addItem(MekUtItems.BABY_SHEEPS.get(color), colorNames.get(color) + "の仔羊");
            addItem(MekUtItems.SHEARED_SHEEPS.get(color), "毛刈りされた" + colorNames.get(color) + "の羊");
        }
        addItem(MekUtItems.SNOW_GOLEM, "雪だるま");
        addItem(MekUtItems.CREEPER, "クリーパー");
        addItem(MekUtItems.BABY_CREEPER, "小さな緑の悪魔");
        addItem(MekUtItems.CHARGED_CREEPER, "帯電クリーパー");
        addItem(MekUtItems.CHARGED_BABY_CREEPER, "帯電子どもクリーパー");
        addItem(MekUtItems.ENDERMAN, "エンダーマン");
        addItem(MekUtItems.BABY_ENDERMAN, "子どもエンダーマン");
        addItem(MekUtItems.SHULKER, "シュルカー");
        addItem(MekUtItems.ZOMBIFIED_PIGLIN, "ゾンビピグリン");
        addItem(MekUtItems.BABY_ZOMBIFIED_PIGLIN, "かつて子どもゾンビピッグマンと呼ばれていたもの");
        addItem(MekUtItems.ELDER_GUARDIAN, "五大ボスの妨害系代表");
        addItem(MekUtItems.GUARDIAN, "ガーディアン");
        addItem(MekUtItems.ZOMBIE, "ゾンビ");
        addItem(MekUtItems.BABY_ZOMBIE, "子どもゾンビ");
        addItem(MekUtItems.SKELETON, "スケルトン");
        addItem(MekUtItems.BABY_SKELETON, "子どもスケルトン");
        addItem(MekUtItems.WITHER_SKELETON, "ウィザースケルトン");
        addItem(MekUtItems.BABY_WITHER_SKELETON, "子どもウィザースケルトン");
        addItem(MekUtItems.BLAZE, "ポテト屋");
        addItem(MekUtItems.WITHER, "中間素材");

        addLang(MekUtLang.BEAMDIR_LEFT, "ビームの方向:左");
        addLang(MekUtLang.BEAMDIR_RIGHT, "ビームの方向:右");
        addLang(MekUtLang.BEAMDIR_TOGGLE, "ビームの方向を切り替え");
        addLang(MekUtLang.BEAM_PROTON, "陽子ビーム");
        addLang(MekUtLang.BEAM_NEUTRON, "中性子ビーム");
        addLang(MekUtLang.BEAM_POWER, "ビームの強度:%1$s");
        addLang(MekUtLang.MEKUT, "Mekanism: Utlities");
        addLang(MekUtLang.SIDE_DATA_INPUT_OUTPUT1, "搬入・搬出(1)");
        addLang(MekUtLang.SIDE_DATA_INPUT_OUTPUT2, "搬入・搬出(2)");
        addLang(MekUtLang.UPGRADE_PRECISION, "精密");
        addLang(MekUtLang.UPGRADE_PRECISION_DESCRIPTION, "化学物質の消費量を一定にします。");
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

        MekUtChemicals.METAL_DIRTY_SLURRIES.forEach((type, chemical) -> {
            addChemical(chemical, "汚れた" + typeTranslations.get(type) + "の懸濁液");
        });
        MekUtChemicals.METAL_CLEAN_SLURRIES.forEach((type, chemical) -> {
            addChemical(chemical, "純粋な" + typeTranslations.get(type) + "の懸濁液");
        });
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

    protected void addLang(IHasTranslationKey langEntry, String translation) {
        add(langEntry.getTranslationKey(), translation);
    }

}
