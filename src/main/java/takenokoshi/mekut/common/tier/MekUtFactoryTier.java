package takenokoshi.mekut.common.tier;

import mekanism.common.block.attribute.Attribute;

public enum MekUtFactoryTier {
    BASIC_STANDARD(4, "basic_standard"),
    ADVANCED_EXTENDED(6, "advanced_extended"),
    ELITE_PRECISION(8, "elite_precision"),
    ULTIMATE_MULTILAYER(10, "ultimate_multilayer"),
    ;

    public final int processes;
    public final String name;

    private MekUtFactoryTier(int processes, String name) {
        this.processes = processes;
        this.name = name;
    }

    public AttributeMekUtFactoryTier attribute() {
        return new AttributeMekUtFactoryTier(this);
    }

    public static record AttributeMekUtFactoryTier(MekUtFactoryTier tier) implements Attribute {
    }
}
