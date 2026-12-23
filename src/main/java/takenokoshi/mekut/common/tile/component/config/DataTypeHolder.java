package takenokoshi.mekut.common.tile.component.config;

import mekanism.common.tile.component.config.DataType;

public class DataTypeHolder {
    private DataType value;

    public void setValue(DataType value) {
        if (this.value != null) {
            return;
        }
        this.value = value;
    }

    public DataType getValue() {
        return value;
    }

    public boolean is(DataType type) {
        return this.value == type;
    }
}
