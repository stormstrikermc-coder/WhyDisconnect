package studio.stxrm.whydisconnect.client.diagnostics;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/** Stores the latest report and at most ten local history reports. */
public final class DisconnectHistoryStore {
    public static final int MAX_HISTORY = 10;

    private DisconnectHistoryStore() {
    }

    public static Path save(Path gameDirectory, String report) throws IOException {
        Path root = gameDirectory.resolve("why-disconnect");
        Path history = root.resolve("history");
        Files.createDirectories(history);

        Path latest = root.resolve("latest.txt");
        Files.writeString(latest, report, StandardCharsets.UTF_8);

        String uniqueName = System.currentTimeMillis() + "-" + Long.toUnsignedString(System.nanoTime()) + ".txt";
        Files.writeString(history.resolve(uniqueName), report, StandardCharsets.UTF_8);
        prune(history);
        return latest;
    }

    public static List<DisconnectRecord> loadRecent(Path gameDirectory) {
        Path history = gameDirectory.resolve("why-disconnect").resolve("history");
        if (!Files.isDirectory(history)) {
            return List.of();
        }

        try (Stream<Path> files = Files.list(history)) {
            return files
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .sorted(Comparator.comparing(DisconnectHistoryStore::lastModified).reversed())
                    .limit(MAX_HISTORY)
                    .map(DisconnectHistoryStore::readRecord)
                    .toList();
        } catch (IOException exception) {
            return List.of();
        }
    }

    private static FileTime lastModified(Path path) {
        try {
            return Files.getLastModifiedTime(path);
        } catch (IOException exception) {
            return FileTime.fromMillis(0);
        }
    }

    private static DisconnectRecord readRecord(Path path) {
        try {
            String report = Files.readString(path, StandardCharsets.UTF_8);
            String captured = valueAfter(report, "Captured: ");
            String category = valueAfter(report, "Category: ");
            String message = sectionAfter(report, "Original Minecraft message:");
            return new DisconnectRecord(captured, category, message);
        } catch (IOException exception) {
            return new DisconnectRecord("Unknown time", "Unreadable report", "Could not read this report.");
        }
    }

    private static String valueAfter(String text, String prefix) {
        for (String line : text.split("\\R")) {
            if (line.startsWith(prefix)) {
                return line.substring(prefix.length()).strip();
            }
        }
        return "Unknown";
    }

    private static String sectionAfter(String text, String heading) {
        // Reports are written with the host OS line separator; normalize Windows CRLF.
        text = text.replace("\r\n", "\n").replace('\r', '\n');
        int start = text.indexOf(heading);
        if (start < 0) {
            return "No original message was stored.";
        }
        start += heading.length();
        while (start < text.length() && (text.charAt(start) == '\r' || text.charAt(start) == '\n')) {
            start++;
        }
        int end = text.indexOf("\n\nPrivacy:", start);
        if (end < 0) {
            end = text.length();
        }
        return text.substring(start, end).strip().replace('\n', ' ').replace('\r', ' ');
    }

    private static void prune(Path history) throws IOException {
        List<Path> files;
        try (Stream<Path> stream = Files.list(history)) {
            files = new ArrayList<>(stream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .sorted(Comparator.comparing(DisconnectHistoryStore::lastModified).reversed())
                    .toList());
        }

        for (int index = MAX_HISTORY; index < files.size(); index++) {
            Files.deleteIfExists(files.get(index));
        }
    }
}
