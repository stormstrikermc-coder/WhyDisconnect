package studio.stxrm.whydisconnect.client.diagnostics;

import java.util.Locale;

/** Classifies common disconnect messages without contacting any external service. */
public final class ReasonClassifier {
    private ReasonClassifier() {
    }

    public static DisconnectDiagnosis classify(String message) {
        String text = message == null ? "" : message.toLowerCase(Locale.ROOT);

        if (containsAny(text,
                "outdated client", "outdated server", "incompatible client",
                "incompatible server", "protocol version", "unsupported protocol",
                "different minecraft version", "minecraft version mismatch")) {
            return new DisconnectDiagnosis(
                    "Minecraft version mismatch",
                    "Your Minecraft version does not match the version accepted by this server.",
                    "Read the version named in the disconnect message and launch that Minecraft version in a separate launcher installation. This client-side mod cannot translate Minecraft protocols or update the server."
            );
        }

        if (containsAny(text,
                "mismatched mods", "incompatible mods", "mod rejections",
                "missing mods", "missing on client", "missing on server",
                "mod list", "fabric loader")) {
            return new DisconnectDiagnosis(
                    "Mod or loader mismatch",
                    "The server rejected the installed mod set or mod loader configuration.",
                    "Check whether the server requires Fabric, NeoForge, Forge, or specific mod versions. Use the server's published modpack or ask its staff for the required mod list."
            );
        }

        // A reset is not a timeout. Keep this check before timeout matching so
        // SocketException: Connection reset is never mislabeled as timed out.
        if (containsAny(text,
                "connection reset", "connection reset by peer",
                "forcibly closed by the remote host", "forcibly closed by the remote computer")) {
            return new DisconnectDiagnosis(
                    "Connection reset",
                    "The connection was unexpectedly reset while Minecraft was communicating with the server. This message alone cannot tell whether the server, a proxy, a firewall, or a network device caused it.",
                    "Retry once. If this happens only on one server, ask its staff to check the server or proxy. If it happens on several servers, compare another network and check local router or firewall settings. A reset message alone does not prove packet loss."
            );
        }

        if (containsAny(text,
                "sockettimeoutexception", "timed out", "timeout", "read timed out")) {
            return new DisconnectDiagnosis(
                    "Connection timed out",
                    "The connection did not receive a response before Minecraft's timeout limit was reached.",
                    "Check whether the server is online, then retry. If it keeps happening across multiple servers, compare another network and investigate possible latency or packet loss."
            );
        }

        if (containsAny(text,
                "connection refused", "no route to host", "unknown host",
                "could not connect", "failed to connect", "unresolved address")) {
            return new DisconnectDiagnosis(
                    "Server could not be reached",
                    "Minecraft could not establish a network connection to the server address.",
                    "Check the server address and whether the server is online. If the address is correct, ask the server owner whether connections are currently available."
            );
        }

        if (containsAny(text,
                "invalid session", "failed to verify username", "not authenticated",
                "authentication servers", "session has expired", "multiplayer.disconnect.authservers_down")) {
            return new DisconnectDiagnosis(
                    "Minecraft account session",
                    "Minecraft could not verify the current game session.",
                    "Close the game, sign out and back into the official launcher, then launch the game again. Never share your account password or session token with anyone."
            );
        }

        if (containsAny(text, "banned", "banished", "not whitelisted", "not on the whitelist")) {
            return new DisconnectDiagnosis(
                    "Server access restriction",
                    "The server appears to be restricting access to this account.",
                    "Check the server's rules and whitelist requirements, or contact its staff."
            );
        }

        if (text.isBlank()) {
            return new DisconnectDiagnosis(
                    "Unknown disconnect",
                    "Minecraft opened a disconnect screen but did not provide a readable reason.",
                    "Keep the Minecraft disconnect screen and check latest.log for additional details."
            );
        }

        return new DisconnectDiagnosis(
                "Unclassified disconnect",
                "Minecraft provided a reason, but WhyDisconnect does not recognise this message yet.",
                "Use the original message below when searching the server's help resources or asking its staff."
        );
    }

    private static boolean containsAny(String text, String... fragments) {
        for (String fragment : fragments) {
            if (text.contains(fragment)) {
                return true;
            }
        }
        return false;
    }
}
