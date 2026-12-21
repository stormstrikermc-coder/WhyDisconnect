# WhyDisconnect

**A client-side Minecraft Fabric utility that explains common disconnect errors locally.**

Published by **Stxrm Studios**.

WhyDisconnect reads the reason Minecraft displays on its native disconnect screen, classifies common problems on-device, explains what they mean, and keeps a small local history. It does not send reports to a server or use telemetry.

## One project, multiple Minecraft versions

This is one source repository and one intended Modrinth project. The source is organized into version-specific build folders because Minecraft generations use different mapping and rendering toolchains. GitHub Actions builds each folder independently; compatible JARs are intended to be published as separate files on the same Modrinth project page.

The repository currently contains every stable Java release in the 1.21 series and the stable 26.x releases available when this matrix was prepared:

| Minecraft | Java | Directory |
|---|---:|---|
| 1.21 | 21 | versions/1.21 |
| 1.21.1 | 21 | versions/1.21.1 |
| 1.21.2 | 21 | versions/1.21.2 |
| 1.21.3 | 21 | versions/1.21.3 |
| 1.21.4 | 21 | versions/1.21.4 |
| 1.21.5 | 21 | versions/1.21.5 |
| 1.21.6 | 21 | versions/1.21.6 |
| 1.21.7 | 21 | versions/1.21.7 |
| 1.21.8 | 21 | versions/1.21.8 |
| 1.21.9 | 21 | versions/1.21.9 |
| 1.21.10 | 21 | versions/1.21.10 |
| 1.21.11 | 21 | versions/1.21.11 |
| 26.1 | 25 | versions/26.1 |
| 26.1.1 | 25 | versions/26.1.1 |
| 26.1.2 | 25 | versions/26.1.2 |
| 26.2 | 25 | versions/26.2 |
| 26.3 | 25 | versions/26.3 |
| 26.4 | 25 | versions/26.4 |
| 26.4.1 | 25 | versions/26.4.1 |

Snapshots and prereleases are not included in this stable matrix. New stable Minecraft releases can be added to the same repository and workflow.

## Features

- Captures the original reason from Minecraft's native disconnect screen, including failed initial connections.
- Local explanations for common version mismatches, mod/loader mismatches, connection resets, timeouts, unreachable servers, authentication issues, and access restrictions.
- In-game diagnostic screen.
- Copyable local report.
- Recent disconnect history (up to ten reports).
- No telemetry and no diagnostic network requests.

A diagnosis is an interpretation of the message Minecraft provides, not proof of the underlying network cause. For example, a connection-reset message does not establish whether the server, proxy, firewall, or network path caused it.

## Build on Windows

Install JDK 21 for the legacy 1.21.x targets and JDK 25 for 26.x targets.

Build one target:

    .\gradlew.bat -p versions\26.4.1 clean build

Or run BUILD-ALL.bat from the repository root to build the full matrix with the currently selected Java runtime. If your local setup cannot build both toolchain generations under one JDK, use the GitHub Actions matrix, which selects JDK 21 or JDK 25 per target.

The installable JAR is in that target's build/libs directory. Do not install the -sources or -dev JAR.

## CI and verification status

Every push and pull request runs a 19-target build matrix. A passing CI build proves that the project compiles for that target; it does not by itself prove the in-game disconnect hook, UI behavior, or classifier accuracy. Runtime testing is still required per version before it is advertised as fully verified.

## Privacy

Reports are stored in the Minecraft game directory under why-disconnect/. The original disconnect message is preserved for troubleshooting and may contain server details. Review a report before sharing it. WhyDisconnect does not transmit the report.

## License

Original project source is licensed under the MIT License (LICENSE). Third-party libraries and tools retain their own licenses; see THIRD-PARTY-NOTICES.md.

## AI-assisted development disclosure

Generative AI tools assisted with code drafting, debugging, documentation, and project scaffolding. The project owner has directed the design and performed Minecraft runtime testing, and remains responsible for reviewing, understanding, testing, and maintaining the published code. AI assistance is not a substitute for meaningful human development. Before publishing on any platform, the project owner must ensure that the human contribution meets that platform's current rules and accurately disclose AI use. Project-page artwork and screenshots should be created by a human and show the actual mod in-game.
