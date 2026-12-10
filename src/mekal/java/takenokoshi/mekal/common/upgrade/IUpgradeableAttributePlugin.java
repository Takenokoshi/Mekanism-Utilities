package takenokoshi.mekal.common.upgrade;

import java.util.List;

import mekanism.common.block.attribute.Attribute;
public interface IUpgradeableAttributePlugin {

    List<Class<? extends Attribute>> getTargetClasses();
}