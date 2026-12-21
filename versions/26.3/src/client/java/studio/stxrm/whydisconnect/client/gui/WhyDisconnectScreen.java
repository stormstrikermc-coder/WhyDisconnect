package studio.stxrm.whydisconnect.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import studio.stxrm.whydisconnect.client.WhyDisconnectClient;
import studio.stxrm.whydisconnect.client.diagnostics.DisconnectDiagnosis;

/** Player-facing explanation screen opened from Minecraft's disconnect screen. */
public final class WhyDisconnectScreen extends Screen {
    private final Screen parent;
    private final DisconnectDiagnosis diagnosis;
    private final String originalMessage;
    private final String report;
    private String actionStatus = "";

    public WhyDisconnectScreen(Screen parent, DisconnectDiagnosis diagnosis, String originalMessage, String report) {
        super(Component.literal("WhyDisconnect"));
        this.parent = parent;
        this.diagnosis = diagnosis;
        this.originalMessage = originalMessage == null || originalMessage.isBlank() ? "No message captured." : originalMessage;
        this.report = report == null || report.isBlank() ? WhyDisconnectClient.getLatestReport() : report;
    }

    @Override
    protected void init() {
        int buttonWidth = 104;
        int gap = 6;
        int totalWidth = buttonWidth * 3 + gap * 2;
        int startX = (this.width - totalWidth) / 2;
        int y = this.height - 32;

        this.addRenderableWidget(Button.builder(Component.literal("Copy report"), button -> {
            this.minecraft.keyboardHandler.setClipboard(this.report);
            this.actionStatus = "Report copied to clipboard. Review it before sharing.";
        }).bounds(startX, y, buttonWidth, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("History"), button ->
                this.minecraft.gui.setScreen(new WhyDisconnectHistoryScreen(this))
        ).bounds(startX + buttonWidth + gap, y, buttonWidth, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Back"), button -> this.onClose())
                .bounds(startX + (buttonWidth + gap) * 2, y, buttonWidth, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        int panelWidth = Math.min(420, this.width - 32);
        int left = (this.width - panelWidth) / 2;
        int right = left + panelWidth;

        graphics.centeredText(this.font, this.title, this.width / 2, 28, 0xFFFFFFFF);
        graphics.fill(left, 54, right, this.height - 48, 0xD91A202B);
        graphics.fill(left, 54, right, 56, 0xFFFFA34A);

        graphics.text(this.font, Component.literal("DIAGNOSIS"), left + 14, 70, 0xFFFFB36B);
        graphics.textWithWordWrap(this.font, Component.literal(this.diagnosis.category()),
                left + 14, 85, panelWidth - 28, 0xFFFFFFFF);

        graphics.text(this.font, Component.literal("WHAT IT MEANS"), left + 14, 119, 0xFFFFB36B);
        graphics.textWithWordWrap(this.font, Component.literal(this.diagnosis.summary()),
                left + 14, 134, panelWidth - 28, 0xFFE4EAF2);

        graphics.text(this.font, Component.literal("SUGGESTED NEXT STEP"), left + 14, 184, 0xFFFFB36B);
        graphics.textWithWordWrap(this.font, Component.literal(this.diagnosis.nextStep()),
                left + 14, 199, panelWidth - 28, 0xFFE4EAF2);

        graphics.text(this.font, Component.literal("ORIGINAL MINECRAFT MESSAGE"), left + 14, 293, 0xFFFFB36B);
        graphics.textWithWordWrap(this.font, Component.literal(this.originalMessage),
                left + 14, 308, panelWidth - 28, 0xFFBBC7D6);

        if (!this.actionStatus.isBlank()) {
            graphics.centeredText(this.font, Component.literal(this.actionStatus), this.width / 2, this.height - 47, 0xFF9FE3AE);
        }
        graphics.centeredText(this.font, Component.literal("All analysis and reports stay on this device."),
                this.width / 2, this.height - 15, 0xFF9AA7B8);
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }
}
