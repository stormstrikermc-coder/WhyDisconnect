# WhyDisconnect — Minecraft 26.4.1 build

This is the Java 25 / non-remapping Fabric Loom build for Minecraft 26.4.1.

From the repository root, run:

```powershell
.\gradlew.bat -p versions\26.4.1 clean build
```

The installable JAR is in `build/libs/`; do not install the `-sources` JAR.

Dependencies are configured in `gradle.properties`. The current project version is 0.2.1. The 0.2.0 UI and version-mismatch flow were tested in-game. The 0.2.1 connection-reset classifier correction still needs a fresh in-game verification before a stable release is tagged.

The mod is client-side and stores reports locally in the Minecraft game directory. No telemetry or report upload is implemented.
