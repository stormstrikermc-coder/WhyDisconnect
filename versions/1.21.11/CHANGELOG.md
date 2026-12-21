# Changelog

## 0.2.1+1.21.11 — 1.21.11 compatibility branch

- Ported the 0.2.1 diagnostic classifier, history storage and in-game UI to Minecraft 1.21.11.
- Switched to remapping Loom for obfuscated Minecraft 1.21.11.
- Uses official Mojang mappings and Java 21 bytecode.
- Uses the 1.21.11 Fabric API line.
- Fixed screen API differences (`GuiGraphics` / `Screen#render` and client `setScreen`).
- Kept connection-reset diagnosis separate from timeout diagnosis.

This is a source compatibility port and still needs a local Gradle build and in-game verification before release.
