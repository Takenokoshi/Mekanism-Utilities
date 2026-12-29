package takenokoshi.mekut.common.registries;

import mekanism.common.content.blocktype.BlockType;
import mekanism.common.content.blocktype.BlockType.BlockTypeBuilder;
import takenokoshi.mekut.common.MekUtLang;

public class MekUtBlockTypes {

    public static final BlockType OBSIDIAN_CASING = BlockTypeBuilder
            .createBlock(MekUtLang.DESCRIPTION_OBSIDIAN_CASING)
            .build();
}
