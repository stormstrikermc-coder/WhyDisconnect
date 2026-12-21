package studio.stxrm.whydisconnect.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.network.chat.Component;
import studio.stxrm.whydisconnect.WhyDisconnect;
import studio.stxrm.whydisconnect.client.diagnostics.DisconnectDiagnosis;
import studio.stxrm.whydisconnect.client.diagnostics.DisconnectHistoryStore;
import studio.stxrm.whydisconnect.client.diagnostics.DisconnectRecord;
import studio.stxrm.whydisconnect.client.diagnostics.ReasonClassifier;
import studio.stxrm.whydisconnect.client.gui.WhyDisconnectScreen;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class WhyDisconnectClient implements ClientModInitializer {
    private static final org.slf4j.Logger LOGGER = WhyDisconnect.LOGGER;
    private static String lastCapturedReason;
    private static long lastCaptureMillis;
    private static String latestReport = "";
    private static String latestMessage = "";
    private static DisconnectDiagnosis latestDiagnosis = new DisconnectDiagnosis(
            "No disconnect recorded",
            "WhyDisconnect has not captured a disconnect in this session yet.",
            "Try joining a server that rejects the current client version or connection."
    );

    @Override
    public void onInitializeClient() {
        LOGGER.info("WhyDisconnect 0.2.1 (Minecraft 1.21.11) client diagnostics are ready.");

        // Add our entry point after vanilla has built its disconnect screen widgets.
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof DisconnectedScreen) {
                boolean alreadyAdded = Screens.getButtons(screen).stream()
                        .anyMatch(widget -> widget.getMessage().getString().equals("WhyDisconnect"));
                if (!alreadyAdded) {
                    int buttonWidth = 124;
                    int x = Math.max(8, scaledWidth - buttonWidth - 10);
                    Screens.getButtons(screen).add(Button.builder(
                                    Component.literal("WhyDisconnect"),
                                    button -> client.setScreen(new WhyDisconnectScreen(
                                            screen, latestDiagnosis, latestMessage, latestReport
                                    ))
                            )
                            .bounds(x, 10, buttonWidth, 20)
                            .build());
                }
            }
        });
    }

    /** Called by the mixin when Minecraft opens its native DisconnectedScreen. */
    public static void captureDisconnect(String reason) {
        String safeReason = reason == null || reason.isBlank()
                ? "(Minecraft did not provide a readable reason)"
                : reason.strip();

        // Screen init may run again after a resize. Avoid recording the same event twice.
        long now = System.currentTimeMillis();
        if (safeReason.equals(lastCapturedReason) && now - lastCaptureMillis < 2_000L) {
            return;
        }
        lastCapturedReason = safeReason;
        lastCaptureMillis = now;

        latestDiagnosis = ReasonClassifier.classify(safeReason);
        latestMessage = safeReason;
        String timestamp = OffsetDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

        String report = String.join(System.lineSeparator(),
                "WhyDisconnect - Local Diagnostic Report",
                "Captured: " + timestamp,
                "Category: " + latestDiagnosis.category(),
                "What it means: " + latestDiagnosis.summary(),
                "Suggested next step: " + latestDiagnosis.nextStep(),
                "",
                "Original Minecraft message:",
                safeReason,
                "",
                "Privacy: this report is stored locally. WhyDisconnect does not send it anywhere. Review the original message before sharing, as Minecraft may include server details."
        );
        latestReport = report;

        LOGGER.warn("Disconnect detected: {}", safeReason);
        LOGGER.info("WhyDisconnect category: {}", latestDiagnosis.category());
        LOGGER.info("WhyDisconnect explanation: {}", latestDiagnosis.summary());

        try {
            var gameDirectory = FabricLoader.getInstance().getGameDir();
            var reportFile = DisconnectHistoryStore.save(gameDirectory, report);
            LOGGER.info("Saved local disconnect report to {}", reportFile.toAbsolutePath());
        } catch (IOException exception) {
            LOGGER.error("Could not save the local disconnect report.", exception);
        }
    }

    public static List<DisconnectRecord> getRecentHistory() {
        return DisconnectHistoryStore.loadRecent(FabricLoader.getInstance().getGameDir());
    }

    public static String getLatestReport() {
        if (!latestReport.isBlank()) {
            return latestReport;
        }
        try {
            var report = FabricLoader.getInstance().getGameDir().resolve("why-disconnect").resolve("latest.txt");
            if (java.nio.file.Files.isRegularFile(report)) {
                return java.nio.file.Files.readString(report, StandardCharsets.UTF_8);
            }
        } catch (IOException exception) {
            LOGGER.warn("Could not read the latest local report.", exception);
        }
        return "No WhyDisconnect report is available yet.";
    }
}
