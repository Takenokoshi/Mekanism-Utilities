package takenokoshi.mekut.client.renderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class MobItemClientExtensions implements IClientItemExtensions {

    private final BlockEntityWithoutLevelRenderer renderer;

    public MobItemClientExtensions() {
        Minecraft mc = Minecraft.getInstance();
        renderer = new MobItemRenderer(
                mc.getBlockEntityRenderDispatcher(),
                mc.getEntityModels());
    }

    @Override
    public BlockEntityWithoutLevelRenderer getCustomRenderer() {
        return renderer;
    }
}