package takenokoshi.mekut.common.upgrade;

import java.util.List;

import mekanism.common.block.attribute.Attribute;
import takenokoshi.mekal.common.upgrade.IUpgradeableAttributePlugin;
import takenokoshi.mekal.common.upgrade.UpgradeableAttributePlugin;
import takenokoshi.mekut.common.tier.MekUtTier;

@UpgradeableAttributePlugin
public class MekUtUpgradeableAttributes implements IUpgradeableAttributePlugin {

    @Override
    public List<Class<? extends Attribute>> getTargetClasses() {
        return List.of(MekUtTier.AttributeMekUtUpgradeable.class);
    }

}
