package takenokoshi.mekut.common.tags;

import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import takenokoshi.mekut.common.MekUt;

public class MekUtTags {
    public static class Items {

        public static final TagKey<Item> ENDERMAN_HOLDABLE = ItemTags.create(MekUt.rl("enderman_holdable"));

    }
}
