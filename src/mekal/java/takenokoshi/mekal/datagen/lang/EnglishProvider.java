package takenokoshi.mekal.datagen.lang;

import java.util.Arrays;
import java.util.stream.Collectors;

import mekanism.api.text.IHasTranslationKey;
import mekanism.common.registration.impl.DeferredChemical;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import takenokoshi.mekal.common.registration.MachineRegistryObject;

public abstract class EnglishProvider extends LanguageProvider {

    protected final String modid;

    public EnglishProvider(PackOutput output, String modid) {
        super(output, modid, "en_us");
        this.modid = modid;
    }

    public static String format(String name) {

        String[] split = name.split("_");

        return Arrays.stream(split)
                .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1))
                .collect(Collectors.joining(" "));
    }

    protected void addChemical(DeferredChemical<?> chemical) {
        add(chemical.getTranslationKey(), format(chemical.getId().getPath()));
    }

    protected void addLang(IHasTranslationKey langEntry, String translation) {
        add(langEntry.getTranslationKey(), translation);
    }

    protected void addItem(DeferredHolder<Item, ? extends Item> holder) {
        addItem(holder, format(holder.getId().getPath()));
    }

    protected void addBlock(DeferredHolder<Block, ? extends Block> holder) {
        addBlock(holder, format(holder.getId().getPath()));
    }

    protected void addMachine(MachineRegistryObject<?, ?, ?, ?, ?> machineRegistryObject) {
        addBlock(machineRegistryObject.getBlock());
        add("container." + modid + "." + machineRegistryObject.getId().getPath(),
                format(machineRegistryObject.getId().getPath()));
    }
}
