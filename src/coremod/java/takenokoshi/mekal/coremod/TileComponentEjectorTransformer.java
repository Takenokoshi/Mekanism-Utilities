package takenokoshi.mekal.coremod;

import java.util.Set;

import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

import cpw.mods.modlauncher.api.ITransformer;
import cpw.mods.modlauncher.api.ITransformerVotingContext;
import cpw.mods.modlauncher.api.TargetType;
import cpw.mods.modlauncher.api.TransformerVoteResult;

public class TileComponentEjectorTransformer implements ITransformer<ClassNode> {

    @Override
    public @NotNull ClassNode transform(ClassNode input, ITransformerVotingContext context) {
        // 10.7.19に存在し10.7.20には存在しないフィールドの有無でver判定を行う
        boolean isOld = false;
        for (int i = 0; i < input.fields.size(); i++) {
            FieldNode fieldNode = input.fields.get(i);
            if (fieldNode.name.equals("canTankEject") && fieldNode.desc.equals("Ljava/util/function/Predicate;")) {
                isOld = true;
                break;
            }
        }

        if (isOld) {
            // 10.7.20で新設されるメソッドと同一デスクリプタのメソッドを作成し、該当メソッドを使うアドオンとの互換性を持たせる
            input.fields.add(new FieldNode(Opcodes.ACC_PRIVATE,
                    "canChemicalTankEject",
                    "Ljava/util/function/BiPredicate;",
                    "Ljava/util/function/BiPredicate<Lmekanism/common/tile/component/config/DataType;Lmekanism/api/chemical/IChemicalTank;>;",
                    null));
            input.fields.add(new FieldNode(Opcodes.ACC_PRIVATE,
                    "canFluidTankEject",
                    "Ljava/util/function/BiPredicate;",
                    "Ljava/util/function/BiPredicate<Lmekanism/common/tile/component/config/DataType;Lmekanism/api/fluid/IExtendedFluidTank;>;",
                    null));
            input.fields.add(new FieldNode(Opcodes.ACC_PRIVATE,
                    "canEnergyContainerEject",
                    "Ljava/util/function/BiPredicate;",
                    "Ljava/util/function/BiPredicate<Lmekanism/common/tile/component/config/DataType;Lmekanism/api/energy/IEnergyContainer;>;",
                    null));

            MethodNode setCanChemicalTankEject = new MethodNode(Opcodes.ACC_PUBLIC,
                    "setCanChemicalTankEject",
                    "(Ljava/util/function/BiPredicate;)Lmekanism/common/tile/component/TileComponentEjector;",
                    "(Ljava/util/function/BiPredicate<Lmekanism/common/tile/component/config/DataType;Lmekanism/api/chemical/IChemicalTank;>;)Lmekanism/common/tile/component/TileComponentEjector;",
                    null);

            setCanChemicalTankEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
            setCanChemicalTankEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));

            setCanChemicalTankEject.instructions.add(new FieldInsnNode(
                    Opcodes.PUTFIELD,
                    "mekanism/common/tile/component/TileComponentEjector",
                    "canChemicalTankEject",
                    "Ljava/util/function/BiPredicate;"));

            setCanChemicalTankEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
            setCanChemicalTankEject.instructions.add(new InsnNode(Opcodes.ARETURN));

            setCanChemicalTankEject.maxStack = 2;
            setCanChemicalTankEject.maxLocals = 2;

            input.methods.add(setCanChemicalTankEject);

            MethodNode setCanFluidTankEject = new MethodNode(Opcodes.ACC_PUBLIC,
                    "setCanFluidTankEject",
                    "(Ljava/util/function/BiPredicate;)Lmekanism/common/tile/component/TileComponentEjector;",
                    "(Ljava/util/function/BiPredicate<Lmekanism/common/tile/component/config/DataType;Lmekanism/api/fluid/IExtendedFluidTank;>;)Lmekanism/common/tile/component/TileComponentEjector;",
                    null);

            setCanFluidTankEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
            setCanFluidTankEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));

            setCanFluidTankEject.instructions.add(new FieldInsnNode(
                    Opcodes.PUTFIELD,
                    "mekanism/common/tile/component/TileComponentEjector",
                    "canFluidTankEject",
                    "Ljava/util/function/BiPredicate;"));

            setCanFluidTankEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
            setCanFluidTankEject.instructions.add(new InsnNode(Opcodes.ARETURN));

            setCanFluidTankEject.maxStack = 2;
            setCanFluidTankEject.maxLocals = 2;

            input.methods.add(setCanFluidTankEject);

            MethodNode setCanEnergyContainerEject = new MethodNode(Opcodes.ACC_PUBLIC,
                    "setCanEnergyContainerEject",
                    "(Ljava/util/function/BiPredicate;)Lmekanism/common/tile/component/TileComponentEjector;",
                    "(Ljava/util/function/BiPredicate<Lmekanism/common/tile/component/config/DataType;Lmekanism/api/energy/IEnergyContainer;>;)Lmekanism/common/tile/component/TileComponentEjector;",
                    null);

            setCanEnergyContainerEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
            setCanEnergyContainerEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));

            setCanEnergyContainerEject.instructions.add(new FieldInsnNode(
                    Opcodes.PUTFIELD,
                    "mekanism/common/tile/component/TileComponentEjector",
                    "canEnergyContainerEject",
                    "Ljava/util/function/BiPredicate;"));

            setCanEnergyContainerEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
            setCanEnergyContainerEject.instructions.add(new InsnNode(Opcodes.ARETURN));

            setCanEnergyContainerEject.maxStack = 2;
            setCanEnergyContainerEject.maxLocals = 2;

            input.methods.add(setCanEnergyContainerEject);

            // 旧版メソッドの中身を新版に揃える
            int ejectIndex = -1, setCanTankEjectIndex = -1;
            for (int i = 0; i < input.methods.size(); i++) {
                MethodNode methodNode = input.methods.get(i);
                if (ejectIndex == -1 && methodNode.name.equals("eject") && methodNode.desc.equals(
                        "(Lmekanism/common/lib/transmitter/TransmissionType;Lnet/minecraft/core/Direction;Lmekanism/common/tile/component/config/ConfigInfo;)V")) {
                    ejectIndex = i;
                }
                if (setCanTankEjectIndex == -1 && methodNode.name.equals("setCanTankEject") && methodNode.desc.equals(
                        "(Ljava/util/function/Predicate;)Lmekanism/common/tile/component/TileComponentEjector;")) {
                    setCanTankEjectIndex = i;
                }
            }

            if (ejectIndex != -1) {
                MethodNode eject = input.methods.get(ejectIndex);
                modifyEject(eject);
            }

            if (setCanTankEjectIndex != -1) {
                MethodNode setCanTankEject = input.methods.get(setCanTankEjectIndex);
                setCanTankEject.instructions.clear();
                initSetCanTankEject(setCanTankEject);
            }

        } else {
            // 10.7.19に存在したメソッドと同一デスクリプタのメソッドを復活させて、10.7.19のメソッドを使っているアドオンとの互換性を持たせる
            MethodNode setCanTankEject = new MethodNode(Opcodes.ACC_PUBLIC,
                    "setCanTankEject",
                    "(Ljava/util/function/Predicate;)Lmekanism/common/tile/component/TileComponentEjector;",
                    "(Ljava/util/function/Predicate<Lmekanism/api/chemical/IChemicalTank;>;)Lmekanism/common/tile/component/TileComponentEjector;",
                    null);
            initSetCanTankEject(setCanTankEject);
            input.methods.add(setCanTankEject);
        }
        return input;
    }

    private void modifyEject(MethodNode eject) {
        int i = 0;
        while (i < eject.instructions.size()) {
            AbstractInsnNode insn = eject.instructions.get(i);
            if (insn instanceof FieldInsnNode fieldInsn) {
                // canTankEjectのフィールド読み込みを差し替えて、canChemicalTankEjectを読み込ませる
                if (fieldInsn.getOpcode() == Opcodes.GETFIELD
                        && fieldInsn.name.equals("canTankEject")) {
                    fieldInsn.name = "canChemicalTankEject";
                    fieldInsn.desc = "Ljava/util/function/BiPredicate;";
                }
            }
            if (insn instanceof MethodInsnNode methodInsn) {
                // canTankEjectで判定する部分をcanChemicalTankEject用に変更
                // 周囲の構造を判定に用いることで他のINVOKEINTERFACEに影響を及ぼさないようにする
                // Predicate#testの呼び出しはそもそも1つしかないが、念のため
                if (methodInsn.getOpcode() == Opcodes.INVOKEINTERFACE
                        && methodInsn.owner.equals("java/util/function/Predicate")
                        && methodInsn.name.equals("test")
                        && searchInByteCode(eject.instructions, i, -2).getOpcode() == Opcodes.GETFIELD
                        && searchInByteCode(eject.instructions, i, -1).getOpcode() == Opcodes.ALOAD) {

                    eject.instructions.insertBefore(searchInByteCode(eject.instructions, i, -1),
                            new VarInsnNode(Opcodes.ALOAD, 6));
                    // i-1の前に項目追加を行ったので、そのままだと次のループで同じInsnNodeを確認してしまう
                    // iを1増やすことでズレを補正する
                    i++;
                    methodInsn.owner = "java/util/function/BiPredicate";
                    methodInsn.desc = "(Ljava/lang/Object;Ljava/lang/Object;)Z";
                }

                // IExtendedFluidTank.isEmptyの呼び出しを捕捉し、その次のifneの直後に判定を追加する
                else if (methodInsn.getOpcode() == Opcodes.INVOKEINTERFACE
                        && methodInsn.owner.equals("mekanism/api/fluid/IExtendedFluidTank")
                        && methodInsn.name.equals("isEmpty")
                        && searchInByteCode(eject.instructions, i, -1).getOpcode() == Opcodes.ALOAD
                        && searchInByteCode(eject.instructions, i, 1) instanceof JumpInsnNode jumpInsnNode
                        && jumpInsnNode.getOpcode() == Opcodes.IFNE
                        && searchInByteCode(eject.instructions, i, 2) instanceof VarInsnNode varInsnNode
                        && varInsnNode.getOpcode() == Opcodes.ALOAD) {
                    InsnList insert = new InsnList();

                    LabelNode allowLabel = new LabelNode();

                    // this.canFluidTankEject == null なら判定をスキップ
                    insert.add(new VarInsnNode(Opcodes.ALOAD, 0));
                    insert.add(new FieldInsnNode(
                            Opcodes.GETFIELD,
                            "mekanism/common/tile/component/TileComponentEjector",
                            "canFluidTankEject",
                            "Ljava/util/function/BiPredicate;"));
                    insert.add(new JumpInsnNode(Opcodes.IFNULL, allowLabel));

                    // this.canFluidTankEject.test(dataType, tank)
                    insert.add(new VarInsnNode(Opcodes.ALOAD, 0));
                    insert.add(new FieldInsnNode(
                            Opcodes.GETFIELD,
                            "mekanism/common/tile/component/TileComponentEjector",
                            "canFluidTankEject",
                            "Ljava/util/function/BiPredicate;"));
                    insert.add(new VarInsnNode(Opcodes.ALOAD, 6));
                    insert.add(new VarInsnNode(Opcodes.ALOAD, 14));
                    insert.add(new MethodInsnNode(
                            Opcodes.INVOKEINTERFACE,
                            "java/util/function/BiPredicate",
                            "test",
                            "(Ljava/lang/Object;Ljava/lang/Object;)Z",
                            true));

                    // falseなら元のIFNEと同じ位置へジャンプ
                    insert.add(new JumpInsnNode(Opcodes.IFEQ, jumpInsnNode.label));

                    // Predicateがnull、またはtrueならaddDataへ進む
                    insert.add(allowLabel);

                    eject.instructions.insert(jumpInsnNode, insert);
                    // insertした10個のnodeとその手前のjumpInsnNode、奥のvarInsnNodeの判定はスキップさせる
                    i += 12;
                }
                // エネルギーについても液体と同様に処理する
                else if (methodInsn.getOpcode() == Opcodes.INVOKEINTERFACE
                        && methodInsn.owner.equals("mekanism/api/energy/IEnergyContainer")
                        && methodInsn.name.equals("isEmpty")
                        && searchInByteCode(eject.instructions, i, -1).getOpcode() == Opcodes.ALOAD
                        && searchInByteCode(eject.instructions, i, 1) instanceof JumpInsnNode jumpInsnNode
                        && jumpInsnNode.getOpcode() == Opcodes.IFNE
                        && searchInByteCode(eject.instructions, i, 2) instanceof VarInsnNode varInsnNode
                        && varInsnNode.getOpcode() == Opcodes.ALOAD) {
                    InsnList insert = new InsnList();
                    LabelNode allowLabel = new LabelNode();
                    insert.add(new VarInsnNode(Opcodes.ALOAD, 0));
                    insert.add(new FieldInsnNode(
                            Opcodes.GETFIELD,
                            "mekanism/common/tile/component/TileComponentEjector",
                            "canEnergyContainerEject",
                            "Ljava/util/function/BiPredicate;"));
                    insert.add(new JumpInsnNode(Opcodes.IFNULL, allowLabel));
                    insert.add(new VarInsnNode(Opcodes.ALOAD, 0));
                    insert.add(new FieldInsnNode(
                            Opcodes.GETFIELD,
                            "mekanism/common/tile/component/TileComponentEjector",
                            "canEnergyContainerEject",
                            "Ljava/util/function/BiPredicate;"));
                    insert.add(new VarInsnNode(Opcodes.ALOAD, 6));
                    insert.add(new VarInsnNode(Opcodes.ALOAD, 15));
                    insert.add(new MethodInsnNode(
                            Opcodes.INVOKEINTERFACE,
                            "java/util/function/BiPredicate",
                            "test",
                            "(Ljava/lang/Object;Ljava/lang/Object;)Z",
                            true));
                    insert.add(new JumpInsnNode(Opcodes.IFEQ, jumpInsnNode.label));
                    insert.add(allowLabel);
                    eject.instructions.insert(jumpInsnNode, insert);
                    i += 12;
                }
            }
            i++;
        }
    }

    private void initSetCanTankEject(MethodNode setCanTankEject) {
        setCanTankEject.instructions.clear();
        setCanTankEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
        setCanTankEject.instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
        setCanTankEject.instructions.add(new MethodInsnNode(
                Opcodes.INVOKESTATIC,
                "takenokoshi/mekal/coremod/MekALCoreMod",
                "convertPredicate",
                "(Ljava/util/function/Predicate;)Ljava/util/function/BiPredicate;",
                false));
        setCanTankEject.instructions.add(new MethodInsnNode(
                Opcodes.INVOKEVIRTUAL,
                "mekanism/common/tile/component/TileComponentEjector",
                "setCanChemicalTankEject",
                "(Ljava/util/function/BiPredicate;)Lmekanism/common/tile/component/TileComponentEjector;",
                false));
        setCanTankEject.instructions.add(new InsnNode(Opcodes.ARETURN));
        setCanTankEject.maxStack = 2;
        setCanTankEject.maxLocals = 2;
    }

    private static AbstractInsnNode searchInByteCode(InsnList list, int pos, int d) {
        if (pos < 0 || pos >= list.size()) {
            return null;
        }

        AbstractInsnNode insn = list.get(pos);

        if (d > 0) {
            while (d > 0) {
                insn = insn.getNext();

                while (insn != null && insn.getOpcode() == -1) {
                    insn = insn.getNext();
                }

                if (insn == null) {
                    return null;
                }

                d--;
            }
        } else {
            while (d < 0) {
                insn = insn.getPrevious();

                while (insn != null && insn.getOpcode() == -1) {
                    insn = insn.getPrevious();
                }

                if (insn == null) {
                    return null;
                }

                d++;
            }
        }

        return insn;
    }

    @Override
    public @NotNull TransformerVoteResult castVote(ITransformerVotingContext context) {
        return TransformerVoteResult.YES;
    }

    @Override
    public @NotNull Set<Target<ClassNode>> targets() {
        return Set.of(Target.targetClass("mekanism.common.tile.component.TileComponentEjector"));
    }

    @Override
    public @NotNull TargetType<ClassNode> getTargetType() {
        return TargetType.CLASS;
    }

}
