package studio.stxrm.whydisconnect.client.diagnostics;

/** A player-friendly explanation for a Minecraft disconnect message. */
public record DisconnectDiagnosis(String category, String summary, String nextStep) {
}
