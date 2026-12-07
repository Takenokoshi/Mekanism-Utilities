package takenokoshi.mekal.coremod;

import java.util.Set;

import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

import cpw.mods.modlauncher.api.ITransformer;
import cpw.mods.modlauncher.api.ITransformerVotingContext;
import cpw.mods.modlauncher.api.TargetType;
import cpw.mods.modlauncher.api.TransformerVoteResult;

public class MekanismRecipeTypeTransformer implements ITransformer<ClassNode> {

    private static final String CONSTRUCTOR_DESC = "(Lnet/minecraft/resources/ResourceLocation;Ljava/util/function/Function;)V";
    private static final String GET_RECIPES_UNCACHED_DESC = "(Lnet/minecraft/world/item/crafting/RecipeManager;Lnet/minecraft/core/RegistryAccess;)Ljava/util/List;";
    private static final String CLEAR_CACHE_REGISTER_DESC = "(Lnet/neoforged/neoforge/registries/DeferredRegister;)V";
    private static final String CLEAR_CACHE_REGISTER_SIGNATURE = "(Lnet/neoforged/neoforge/registries/DeferredRegister<Lnet/minecraft/world/item/crafting/RecipeType<*>;>;)V";
    private static final String CLEAR_CACHE_DESC = "()V";
    private static final String CLEAR_CACHES_DESC = "()V";

    @Override
    public @NotNull ClassNode transform(ClassNode input, ITransformerVotingContext context) {

        boolean isOld = true;
        for (int i = 0; i < input.methods.size(); i++) {
            MethodNode methodNode = input.methods.get(i);
            if (methodNode.name.equals("clearCache")
                    && methodNode.desc.equals(CLEAR_CACHE_REGISTER_DESC)) {
                isOld = false;
                break;
            }
        }

        if (!isOld) {
            return input;
        }
        input.methods.add(createClearCacheRegister());
        for (int i = 0; i < input.methods.size(); i++) {
            MethodNode methodNode = input.methods.get(i);

            if (methodNode.name.equals("<init>")
                    && methodNode.desc.equals(CONSTRUCTOR_DESC)
                    && (methodNode.access & Opcodes.ACC_PRIVATE) != 0) {
                methodNode.access = (methodNode.access & ~Opcodes.ACC_PRIVATE) | Opcodes.ACC_PUBLIC;
            } else if (methodNode.name.equals("getRecipesUncached")
                    && methodNode.desc.equals(GET_RECIPES_UNCACHED_DESC)
                    && (methodNode.access & Opcodes.ACC_PRIVATE) != 0) {
                methodNode.access = (methodNode.access & ~Opcodes.ACC_PRIVATE) | Opcodes.ACC_PROTECTED;
            } else if (methodNode.name.equals("clearCache")
                    && methodNode.desc.equals(CLEAR_CACHE_DESC)) {
                modifyClearCache(methodNode);
            }
        }
        return input;
    }

    private static void modifyClearCache(MethodNode method) {
        method.instructions.clear();

        method.instructions.add(new FieldInsnNode(
                Opcodes.GETSTATIC,
                "mekanism/common/recipe/MekanismRecipeType",
                "RECIPE_TYPES",
                "Lmekanism/common/registration/impl/RecipeTypeDeferredRegister;"));

        method.instructions.add(new MethodInsnNode(
                Opcodes.INVOKESTATIC,
                "mekanism/common/recipe/MekanismRecipeType",
                "clearCache",
                CLEAR_CACHE_REGISTER_DESC,
                false));

        method.instructions.add(new InsnNode(Opcodes.RETURN));

        method.maxStack = 1;
        method.maxLocals = 0;
    }

    private static MethodNode createClearCacheRegister() {
        MethodNode method = new MethodNode(
                Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "clearCache",
                CLEAR_CACHE_REGISTER_DESC,
                CLEAR_CACHE_REGISTER_SIGNATURE,
                null);

        InsnList instructions = method.instructions;

        LabelNode loopStart = new LabelNode();
        LabelNode loopEnd = new LabelNode();

        // Iterator iterator = recipeTypes.getEntries().iterator();
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
        instructions.add(new MethodInsnNode(
                Opcodes.INVOKEVIRTUAL,
                "net/neoforged/neoforge/registries/DeferredRegister",
                "getEntries",
                "()Ljava/util/Collection;",
                false));
        instructions.add(new MethodInsnNode(
                Opcodes.INVOKEINTERFACE,
                "java/util/Collection",
                "iterator",
                "()Ljava/util/Iterator;",
                true));
        instructions.add(new VarInsnNode(Opcodes.ASTORE, 1));

        // while (iterator.hasNext())
        instructions.add(loopStart);
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
        instructions.add(new MethodInsnNode(
                Opcodes.INVOKEINTERFACE,
                "java/util/Iterator",
                "hasNext",
                "()Z",
                true));
        instructions.add(new JumpInsnNode(Opcodes.IFEQ, loopEnd));

        // Holder entry = (Holder) iterator.next();
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
        instructions.add(new MethodInsnNode(
                Opcodes.INVOKEINTERFACE,
                "java/util/Iterator",
                "next",
                "()Ljava/lang/Object;",
                true));
        instructions.add(new TypeInsnNode(
                Opcodes.CHECKCAST,
                "net/minecraft/core/Holder"));
        instructions.add(new VarInsnNode(Opcodes.ASTORE, 2));

        // if (entry.value() instanceof MekanismRecipeType)
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 2));
        instructions.add(new MethodInsnNode(
                Opcodes.INVOKEINTERFACE,
                "net/minecraft/core/Holder",
                "value",
                "()Ljava/lang/Object;",
                true));
        instructions.add(new TypeInsnNode(
                Opcodes.INSTANCEOF,
                "mekanism/common/recipe/MekanismRecipeType"));
        instructions.add(new JumpInsnNode(Opcodes.IFEQ, loopStart));

        // ((MekanismRecipeType) entry.value()).clearCaches();
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 2));
        instructions.add(new MethodInsnNode(
                Opcodes.INVOKEINTERFACE,
                "net/minecraft/core/Holder",
                "value",
                "()Ljava/lang/Object;",
                true));
        instructions.add(new TypeInsnNode(
                Opcodes.CHECKCAST,
                "mekanism/common/recipe/MekanismRecipeType"));
        instructions.add(new MethodInsnNode(
                Opcodes.INVOKEVIRTUAL,
                "mekanism/common/recipe/MekanismRecipeType",
                "clearCaches",
                CLEAR_CACHES_DESC,
                false));

        instructions.add(new JumpInsnNode(Opcodes.GOTO, loopStart));

        instructions.add(loopEnd);
        instructions.add(new InsnNode(Opcodes.RETURN));

        method.maxStack = 1;
        method.maxLocals = 3;

        return method;
    }

    @Override
    public @NotNull TransformerVoteResult castVote(ITransformerVotingContext context) {
        return TransformerVoteResult.YES;
    }

    @Override
    public @NotNull Set<Target<ClassNode>> targets() {
        return Set.of(Target.targetClass("mekanism.common.recipe.MekanismRecipeType"));
    }

    @Override
    public @NotNull TargetType<ClassNode> getTargetType() {
        return TargetType.CLASS;
    }

}
