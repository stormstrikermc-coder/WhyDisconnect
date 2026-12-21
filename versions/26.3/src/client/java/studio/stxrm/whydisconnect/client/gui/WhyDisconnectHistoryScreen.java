package studio.stxrm.whydisconnect.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import studio.stxrm.whydisconnect.client.WhyDisconnectClient;
import studio.stxrm.whydisconnect.client.diagnostics.DisconnectRecord;

import java.util.List;

/** Displays the ten most recent disconnect reports stored on this device. */
public final class WhyDisconnectHistoryScreen extends Screen {
    private final Screen parent;
    private List<DisconnectRecord> history = List.of();

    public WhyDisconnectHistoryScreen(Screen parent) {
        super(Component.literal("Disconnect history"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.history = WhyDisconnectClient.getRecentHistory();
        this.addRenderableWidget(Button.builder(Component.literal("Back"), button -> this.onClose())
                .bounds(this.width / 2 - 102, this.height - 31, 98, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Copy latest report"), button ->
                        this.minecraft.keyboardHandler.setClipboard(WhyDisconnectClient.getLatestReport()))
                .bounds(this.width / 2 + 4, this.height - 31, 116, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        graphics.centeredText(this.font, this.title, this.width / 2, 24, 0xFFFFFFFF);
        graphics.centeredText(this.font, Component.literal("Up to 10 recent reports stored locally"),
                this.width / 2, 42, 0xFF9AA7B8);

        int left = 24;
        int right = this.width - 24;
        int rowY = 64;
        int rowHeight = Math.min(34, Math.max(21, (this.height - 112) / 10));

        if (this.history.isEmpty()) {
            graphics.centeredText(this.font, Component.literal("No disconnect history yet."),
                    this.width / 2, this.height / 2, 0xFFE4EAF2);
        } else {
            for (int index = 0; index < this.history.size() && index < 10; index++) {
                DisconnectRecord record = this.history.get(index);
                int y = rowY + index * rowHeight;
                graphics.fill(left, y, right, y + rowHeight - 2, index % 2 == 0 ? 0xB9222B38 : 0xB91D2530);
                graphics.text(this.font, Component.literal((index + 1) + ". " + shorten(record.category(), 34)
                                + "  ·  " + shorten(record.capturedAt(), 30)),
                        left + 8, y + 4, 0xFFFFB36B);
                graphics.text(this.font, Component.literal(shorten(record.originalMessage(), 96)),
                        left + 8, y + 16, 0xFFE4EAF2);
            }
        }
    }

    private static String shorten(String value, int maxLength) {
        if (value == null || value.isBlank()) {
            return "(no message)";
        }
        String singleLine = value.replace('\n', ' ').replace('\r', ' ').strip();
        if (singleLine.length() <= maxLength) {
            return singleLine;
        }
        return singleLine.substring(0, Math.max(0, maxLength - 1)) + "…";
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }
}
