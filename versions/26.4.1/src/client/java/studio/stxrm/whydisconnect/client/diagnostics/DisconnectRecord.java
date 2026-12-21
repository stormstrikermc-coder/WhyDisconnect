package studio.stxrm.whydisconnect.client.diagnostics;

/** A locally stored disconnect event shown in the recent-history screen. */
public record DisconnectRecord(String capturedAt, String category, String originalMessage) {
}
