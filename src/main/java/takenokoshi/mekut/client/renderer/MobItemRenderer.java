package takenokoshi.mekut.client.renderer;

import java.util.HashMap;
import java.util.Map;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.animal.MushroomCow.MushroomType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import takenokoshi.mekut.common.registries.MekUtItems;

public class MobItemRenderer extends BlockEntityWithoutLevelRenderer {

    private static final float SCALE = 0.6F;
    private static final float ROTATION_X = 20F;
    private static final float ROTATION_Y = 45F;
    private static final float ROTATION_Z = 20F;
    private final Minecraft minecraft;

    private final Map<Item, MobItemDefinition> mobItemMap;

    public MobItemRenderer(
            BlockEntityRenderDispatcher blockEntityRenderDispatcher,
            EntityModelSet entityModelSet) {
        super(blockEntityRenderDispatcher, entityModelSet);
        minecraft = Minecraft.getInstance();
        mobItemMap = new HashMap<>();
    }

    private void initValues() {
        mobItemMap.put(MekUtItems.CHICKEN.value(),
                new MobItemDefinition(EntityType.CHICKEN, false, DyeColor.WHITE, false));
        mobItemMap.put(MekUtItems.BABY_CHICKEN.value(),
                new MobItemDefinition(EntityType.CHICKEN, true, DyeColor.WHITE, false));
        mobItemMap.put(MekUtItems.PIG.value(),
                new MobItemDefinition(EntityType.PIG, false, DyeColor.PINK, false));
        mobItemMap.put(MekUtItems.BABY_PIG.value(),
                new MobItemDefinition(EntityType.PIG, true, DyeColor.PINK, false));
        mobItemMap.put(MekUtItems.COW.value(),
                new MobItemDefinition(EntityType.COW, false, DyeColor.BLACK, false));
        mobItemMap.put(MekUtItems.BABY_COW.value(),
                new MobItemDefinition(EntityType.COW, true, DyeColor.BLACK, false));
        mobItemMap.put(MekUtItems.RABBIT.value(),
                new MobItemDefinition(EntityType.RABBIT, false, DyeColor.BROWN, false));
        mobItemMap.put(MekUtItems.BABY_RABBIT.value(),
                new MobItemDefinition(EntityType.RABBIT, true, DyeColor.BROWN, false));
        mobItemMap.put(MekUtItems.HOGLIN.value(),
                new MobItemDefinition(EntityType.HOGLIN, false, DyeColor.BROWN, false));
        mobItemMap.put(MekUtItems.BABY_HOGLIN.value(),
                new MobItemDefinition(EntityType.HOGLIN, true, DyeColor.BROWN, false));
        mobItemMap.put(MekUtItems.MOOSHROOM.value(),
                new MobItemDefinition(EntityType.MOOSHROOM, false, DyeColor.RED, false));
        mobItemMap.put(MekUtItems.BABY_MOOSHROOM.value(),
                new MobItemDefinition(EntityType.MOOSHROOM, true, DyeColor.RED, false));
        mobItemMap.put(MekUtItems.BROWN_MOOSHROOM.value(),
                new MobItemDefinition(EntityType.MOOSHROOM, false, DyeColor.BROWN, false));
        mobItemMap.put(MekUtItems.BABY_BROWN_MOOSHROOM.value(),
                new MobItemDefinition(EntityType.MOOSHROOM, true, DyeColor.BROWN, false));
        MekUtItems.SHEEPS.forEach((color, holder) -> {
            mobItemMap.put(holder.value(), new MobItemDefinition(EntityType.SHEEP, false, color, false));
        });
        MekUtItems.BABY_SHEEPS.forEach((color, holder) -> {
            mobItemMap.put(holder.value(), new MobItemDefinition(EntityType.SHEEP, true, color, false));
        });
        MekUtItems.SHEARED_SHEEPS.forEach((color, holder) -> {
            mobItemMap.put(holder.value(), new MobItemDefinition(EntityType.SHEEP, false, color, true));
        });
    }

    @Override
    public void renderByItem(
            ItemStack stack,
            ItemDisplayContext context,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            int packedOverlay) {
        ClientLevel level = minecraft.level;

        if (level == null) {
            return;
        }

        Entity entity = createEntity(stack, level);

        if (entity == null) {
            return;
        }

        poseStack.pushPose();
        entity.setYRot(0);
        if (entity instanceof LivingEntity living) {
            living.setYBodyRot(0);
            living.setYHeadRot(0);
        }
        // アイテムの中心に配置
        poseStack.translate(0.5, 0.5, 0.5);

        // 回転
        poseStack.mulPose(Axis.YP.rotationDegrees(ROTATION_Y));
        poseStack.mulPose(Axis.XP.rotationDegrees(ROTATION_X));
        poseStack.mulPose(Axis.ZP.rotationDegrees(ROTATION_Z));

        // 共通スケール
        poseStack.scale(SCALE, SCALE, SCALE);

        // エンティティの足元を中央に合わせる
        poseStack.translate(0, -entity.getBbHeight() / 2, 0);

        minecraft.getEntityRenderDispatcher().render(
                entity,
                0, 0, 0,
                0,
                0,
                poseStack,
                buffer,
                packedLight);

        poseStack.popPose();
    }

    private Entity createEntity(ItemStack stack, ClientLevel level) {
        if (mobItemMap.isEmpty()) {
            initValues();
        }
        MobItemDefinition mobItemDefinition = mobItemMap.get(stack.getItem());
        if (mobItemDefinition == null) {
            return null;
        }
        Entity entity = mobItemDefinition.entityType.create(level);
        if (entity instanceof AgeableMob ageableMob) {
            ageableMob.setBaby(mobItemDefinition.baby);
        }
        if (entity instanceof MushroomCow mushroomCow) {
            mushroomCow.setVariant(mobItemDefinition.color == DyeColor.BROWN ? MushroomType.BROWN : MushroomType.RED);
        } else if (entity instanceof Sheep sheep) {
            sheep.setColor(mobItemDefinition.color);
            sheep.setSheared(mobItemDefinition.sheared);
        }
        return entity;
    }

    private record MobItemDefinition(
            EntityType<?> entityType,
            boolean baby,
            DyeColor color,
            boolean sheared) {
    }

}