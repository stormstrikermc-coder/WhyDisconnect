# WhyDisconnect - Minecraft 1.21.10 build

This is the version-specific Fabric build for Minecraft 1.21.10.

From the repository root, run:

    .\gradlew.bat -p versions\1.21.10 clean build

The installable JAR is in build/libs; do not install the sources JAR.

This target is included in the unified repository and CI matrix. A successful CI compilation is necessary but in-game testing is still required before claiming runtime compatibility.

Reports are stored locally. WhyDisconnect does not send telemetry or upload diagnostic reports.
