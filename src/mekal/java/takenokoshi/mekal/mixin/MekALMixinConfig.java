package takenokoshi.mekal.mixin;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Set;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import com.mojang.logging.LogUtils;

public class MekALMixinConfig implements IMixinConfigPlugin {

    private static final Logger LOGGER = LogUtils.getLogger();

    private static final String EJECTOR_CLASS = "mekanism/common/tile/component/TileComponentEjector";

    private static final String RECIPE_TYPE_CLASS = "mekanism/common/recipe/MekanismRecipeType";

    private static Boolean isNewerEjector;
    private static Boolean isNewerRecipeType;

    @Override
    public void onLoad(String mixinPackage) {
        isNewerEjector = !hasField(
                EJECTOR_CLASS,
                "canTankEject",
                "Ljava/util/function/Predicate;");

        isNewerRecipeType = hasMethod(
                RECIPE_TYPE_CLASS,
                "clearCache",
                "(Lnet/neoforged/neoforge/registries/DeferredRegister;)V");
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        boolean result = true;

        if (mixinClassName.contains("TileComponentEjector")) {
            if (mixinClassName.contains("BackwardCompat")) {
                result = isNewerEjector();
            } else if (mixinClassName.contains("ForwardCompat")) {
                result = !isNewerEjector();
            }
        }

        if (mixinClassName.contains("MekanismRecipeType")) {
            if (mixinClassName.contains("ForwardCompat")) {
                result = !isNewerRecipeType();
            }
        }

        LOGGER.info(
                "Mixin decision: {} -> {} (Ejector={}, RecipeType={})",
                mixinClassName,
                result,
                isNewerEjector,
                isNewerRecipeType);

        return result;
    }

    private static boolean isNewerEjector() {
        if (isNewerEjector == null) {
            isNewerEjector = !hasMethod(
                    EJECTOR_CLASS,
                    "setCanTankEject",
                    "(Ljava/util/function/Predicate;)Lmekanism/common/tile/component/TileComponentEjector");
        }
        return isNewerEjector;
    }

    private static boolean isNewerRecipeType() {
        if (isNewerRecipeType == null) {
            isNewerRecipeType = hasMethod(
                    RECIPE_TYPE_CLASS,
                    "clearCache",
                    "(Lnet/neoforged/neoforge/registries/DeferredRegister;)V");
        }
        return isNewerRecipeType;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    private static boolean hasField(String className, String name, String descriptor) {
        ClassNode classNode = readClass(className);

        if (classNode == null) {
            LOGGER.error("Failed to read class: {}", className);
            throw new IllegalStateException("Failed to read " + className);
        }

        LOGGER.info("Fields in {}:", className);

        classNode.fields.forEach(field -> LOGGER.info("{} : {}", field.name, field.desc));

        boolean result = classNode.fields.stream()
                .anyMatch(field -> field.name.equals(name) && field.desc.equals(descriptor));

        LOGGER.info("Field check: {} = {}", name, result);

        return result;
    }

    private static boolean hasMethod(String className, String name, String descriptor) {
        ClassNode classNode = readClass(className);
        if (classNode == null) {
            LOGGER.error("Failed to read class: {}", className);
            throw new IllegalStateException("Failed to read " + className);
        }

        LOGGER.info("Methods in {}:", className);

        classNode.methods.forEach(method -> LOGGER.info("{} : {}", method.name, method.desc));

        boolean result = classNode.methods.stream().anyMatch(method -> method.name.equals(name) &&
                method.desc.equals(descriptor));
        LOGGER.info("Method check: {} = {}", name, result);

        return result;
    }

    private static ClassNode readClass(String className) {
        String resource = className + ".class";

        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();

        try (InputStream stream = classLoader.getResourceAsStream(resource)) {
            if (stream == null) {
                LOGGER.error("Resource stream is null: {}", resource);
                return null;
            }

            ClassNode classNode = new ClassNode();
            new ClassReader(stream).accept(classNode, ClassReader.SKIP_CODE);
            return classNode;

        } catch (IOException e) {
            throw new RuntimeException("Failed to read class: " + className, e);
        }
    }

}
