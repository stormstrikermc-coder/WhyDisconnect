# WhyDisconnect — Minecraft 1.21.11 build

This is the Java 21 / remapping Fabric Loom build for Minecraft 1.21.11.

From the repository root, run:

```powershell
.\gradlew.bat -p versions\1.21.11 clean build
```

The production/remapped JAR is in `build/libs/`; do not install `-sources` or `-dev` JARs.

This source port includes the diagnosis logic and in-game interface. It is **not yet verified**: run the build and test the mod in a clean Minecraft 1.21.11 Fabric instance before advertising this target as supported.
