package takenokoshi.mekut.client.gui.misc;

import org.jetbrains.annotations.NotNull;

import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.GuiTextureOnlyElement;
import mekanism.client.gui.element.bar.GuiChemicalBar;
import mekanism.client.gui.element.bar.GuiFluidBar;
import mekanism.client.gui.element.progress.GuiProgress;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.text.GuiTextField;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.network.PacketUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.MekanismUtils.ResourceType;
import mekanism.common.util.text.InputValidator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import takenokoshi.mekal.common.inventory.container.MekALDynamicSizedContainer;
import takenokoshi.mekut.common.network.to_server.PacketGuiRatioDistributionDevice;
import takenokoshi.mekut.common.tile.misc.TileEntityRatioDistributionDevice;

public class GuiRatioDistributionDevice extends
        GuiConfigurableTile<TileEntityRatioDistributionDevice, MekALDynamicSizedContainer<TileEntityRatioDistributionDevice>> {

    private GuiTextField[] textFields;

    public GuiRatioDistributionDevice(MekALDynamicSizedContainer<TileEntityRatioDistributionDevice> container,
            Inventory inv, Component title) {
        super(container, inv, title);
        titleLabelY = 4;
        dynamicSlots = true;
        imageWidth += tile.getExtraWidth();
        inventoryLabelX += tile.getExtraWidth() / 2;
        imageHeight += tile.getExtraHeight();
        inventoryLabelY += tile.getExtraHeight() + 2;
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiFluidBar(
                this,
                GuiFluidBar.getProvider(tile.getInputFluidTank(), tile.getFluidTanks(null)),
                25, 35, 16, 16, false));
        addRenderableWidget(new GuiFluidBar(
                this,
                GuiFluidBar.getProvider(tile.getOutputFluidTankA(), tile.getFluidTanks(null)),
                75, 35, 16, 16, false));
        addRenderableWidget(new GuiFluidBar(
                this,
                GuiFluidBar.getProvider(tile.getOutputFluidTankB(), tile.getFluidTanks(null)),
                93, 35, 16, 16, false));
        addRenderableWidget(new GuiChemicalBar(
                this,
                GuiChemicalBar.getProvider(tile.getInputChemicalTank(), tile.getChemicalTanks(null)),
                25, 53, 16, 16, false));
        addRenderableWidget(new GuiChemicalBar(
                this,
                GuiChemicalBar.getProvider(tile.getOutputChemicalTankA(), tile.getChemicalTanks(null)),
                75, 53, 16, 16, false));
        addRenderableWidget(new GuiChemicalBar(
                this,
                GuiChemicalBar.getProvider(tile.getOutputChemicalTankB(), tile.getChemicalTanks(null)),
                93, 53, 16, 16, false));
        addRenderableWidget(new GuiTextureOnlyElement(
                MekanismUtils.getResource(ResourceType.GUI, TransmissionType.ITEM.getTransmission() + ".png"), this,
                5, 16, 18, 18));
        addRenderableWidget(new GuiTextureOnlyElement(
                MekanismUtils.getResource(ResourceType.GUI, TransmissionType.FLUID.getTransmission() + ".png"), this,
                5, 34, 18, 18));
        addRenderableWidget(new GuiTextureOnlyElement(
                MekanismUtils.getResource(ResourceType.GUI, TransmissionType.CHEMICAL.getTransmission() + ".png"), this,
                5, 52, 18, 18));
        int progressHeight = 21;
        addRenderableWidget(new GuiProgress(() -> false, ProgressType.SMALL_RIGHT, this, 46, progressHeight));
        addRenderableWidget(new GuiProgress(() -> false, ProgressType.SMALL_RIGHT, this, 46, progressHeight + 18));
        addRenderableWidget(new GuiProgress(() -> false, ProgressType.SMALL_RIGHT, this, 46, progressHeight + 36));

        textFields = new GuiTextField[6];
        addRenderableWidget(textFields[0] = new GuiTextField(this, 114, 17, 40, 18));
        addRenderableWidget(textFields[1] = new GuiTextField(this, 224, 17, 40, 18));
        addRenderableWidget(textFields[2] = new GuiTextField(this, 114, 35, 40, 18));
        addRenderableWidget(textFields[3] = new GuiTextField(this, 224, 35, 40, 18));
        addRenderableWidget(textFields[4] = new GuiTextField(this, 114, 53, 40, 18));
        addRenderableWidget(textFields[5] = new GuiTextField(this, 224, 53, 40, 18));

        for (int i = 0; i < textFields.length; i++) {
            int p = i;
            textFields[p].setMaxLength(5);
            textFields[p].setInputValidator(InputValidator.DIGIT)
                    .setEnterHandler(() -> sendPacket(p));
        }
    }

    @Override
    protected void drawForegroundText(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        renderTitleText(guiGraphics);
        renderInventoryText(guiGraphics);
        drawScrollingString(guiGraphics, Component.literal(tile.getItemRateA() + ":" + tile.getItemRateB()),
                154, 21, TextAlignment.LEFT, titleTextColor(), 11, false);
        drawScrollingString(guiGraphics, Component.literal(tile.getFluidRateA() + ":" + tile.getFluidRateB()),
                154, 21 + 18, TextAlignment.LEFT, titleTextColor(), 11, false);
        drawScrollingString(guiGraphics, Component.literal(tile.getChemicalRateA() + ":" + tile.getChemicalRateB()),
                154, 21 + 36, TextAlignment.LEFT, titleTextColor(), 11, false);
        super.drawForegroundText(guiGraphics, mouseX, mouseY);
    }

    private void sendPacket(int index) {
        if (textFields[index].getText().isEmpty()) {
            return;
        }
        try {
            PacketUtils.sendToServer(new PacketGuiRatioDistributionDevice(tile.getBlockPos(),
                    Integer.parseInt(textFields[index % 6].getText()), index));
        } catch (Exception e) {
        }
        textFields[index % 6].setText("");
    }

}
