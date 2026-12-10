package takenokoshi.mekal.common.upgrade;

import java.lang.annotation.ElementType;
import java.util.List;
import java.util.stream.Stream;

import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.attribute.AttributeUpgradeable;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModFileInfo;
import net.neoforged.neoforgespi.locating.IModFile;

public class MekALUpgradeableAttributeManager {

    public static final List<Class<? extends Attribute>> UPGRADEABLE_ATTRIBUTES = getUpgradeableAttributes();

    private static List<Class<? extends Attribute>> getUpgradeableAttributes() {
        return ModList.get().getModFiles().stream()
                .map(IModFileInfo::getFile)
                .map(IModFile::getScanResult)
                .flatMap(scanData -> scanData.getAnnotatedBy(
                        UpgradeableAttributePlugin.class,
                        ElementType.TYPE))
                .flatMap(data -> {
                    try {
                        Class<?> pluginClass = Class.forName(data.clazz().getClassName());
                        if (IUpgradeableAttributePlugin.class.isAssignableFrom(pluginClass)) {
                            IUpgradeableAttributePlugin plugin = (IUpgradeableAttributePlugin) pluginClass
                                    .getDeclaredConstructor().newInstance();
                            return plugin.getTargetClasses().stream();
                        }
                        return Stream.empty();
                    } catch (Exception e) {
                        return Stream.empty();
                    }
                })
                .toList();
    }

    public static boolean isBlockUpgradeable(Holder<Block> block) {
        if (Attribute.has(block, AttributeUpgradeable.class)) {
            return true;
        }
        return UPGRADEABLE_ATTRIBUTES.stream().anyMatch(clazz -> Attribute.has(block, clazz));
    }
}
