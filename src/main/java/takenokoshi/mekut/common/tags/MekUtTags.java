package takenokoshi.mekut.common.tags;

import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import takenokoshi.mekut.common.MekUt;

public class MekUtTags {
    public static class Items {

        public static final TagKey<Item> ENDERMAN_HOLDABLE = ItemTags.create(MekUt.rl("enderman_holdable"));
        public static final TagKey<Item> SHEEPS = ItemTags.create(MekUt.rl("sheeps"));
        public static final TagKey<Item> BABY_SHEEPS = ItemTags.create(MekUt.rl("baby_sheeps"));
        public static final TagKey<Item> SHEARED_SHEEPS = ItemTags.create(MekUt.rl("sheared_sheeps"));
        public static final TagKey<Item> COWS = ItemTags.create(MekUt.rl("cows"));

    }
}
