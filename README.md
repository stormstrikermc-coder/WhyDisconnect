# WhyDisconnect

**A client-side Minecraft Fabric utility that explains common disconnect errors locally.**

Published by **Stxrm Studios**.

WhyDisconnect reads the reason Minecraft displays on its native disconnect screen, classifies common problems on-device, explains what they mean, and keeps a small local history. It does not send reports to a server or use telemetry.

## One project, multiple Minecraft versions

This repository contains version-specific build projects so the same mod can be distributed through **one Modrinth project page** while each Minecraft generation receives the correct compatible JAR.

| Minecraft target | Java | Build directory | Current status |
|---|---:|---|---|
| 1.21.11 | 21 | `versions/1.21.11` | Port prepared; needs build and in-game verification |
| 26.4.1 | 25 | `versions/26.4.1` | 0.2.0 runtime UI tested; 0.2.1 classifier fix needs retesting |

These are the targets currently included. Other 1.21.x and 26.x releases are **not automatically supported**; they will be added after their own build and runtime checks.

## Features

- Captures the original reason from Minecraft's disconnect screen, including failed initial server connections.
- Local explanations for common version mismatches, mod/loader mismatches, connection resets, timeouts, unreachable servers, authentication issues, and access restrictions.
- In-game diagnostic screen.
- Copyable local report.
- Recent disconnect history (up to ten reports).
- No telemetry and no diagnostic network requests.

A diagnosis is an interpretation of the message Minecraft provides, not proof of the underlying network cause. For example, a connection-reset message does not establish whether the server, proxy, firewall, or network path caused it.

## Build on Windows

Install the required JDKs:

- JDK 21 for Minecraft 1.21.11.
- JDK 25 for Minecraft 26.4.1.

The repository uses one shared Gradle wrapper. Each target keeps its own Gradle build and dependency configuration in its version folder.

Build one target:

```powershell
.\gradlew.bat -p versions\26.4.1 clean build
```

Or run the helper from the repository root to build both targets sequentially:

```powershell
.\BUILD-ALL.bat
```

The distributable JAR is the file in that target's `build/libs/` directory that does **not** end in `-sources.jar` or `-dev.jar`.

## Development and CI

GitHub Actions builds each configured target on pushes and pull requests. Each target is compiled using its required Java version. CI artifacts are for validation; a target should only be marked as supported after its build and in-game behavior have been checked.

## Privacy

Reports are stored in the Minecraft game directory under `why-disconnect/`. The original disconnect message is preserved for troubleshooting and may contain server details. Review a report before sharing it. WhyDisconnect does not transmit the report.

## License

Original project source is licensed under the [MIT License](LICENSE). Third-party libraries and tools retain their own licenses.

## AI-assisted development disclosure

Generative AI tools assisted with code drafting, debugging, documentation, and project scaffolding. The project owner has directed the design and performed Minecraft runtime testing, and remains responsible for reviewing, understanding, testing, and maintaining the published code. AI assistance is not a substitute for meaningful human development. Before publishing on any platform, the project owner must ensure that the human contribution meets that platform's current rules and accurately disclose AI use. Project-page artwork and screenshots should be created by a human and show the actual mod in-game.
