# Changelog

## Unreleased

- Added build projects for every stable Java release from Minecraft 1.21 through 1.21.11.
- Added build projects for Minecraft 26.1, 26.1.1, 26.1.2, 26.2, 26.3, 26.4, and 26.4.1.
- Expanded GitHub Actions to build all 19 targets using their corresponding Java major version.
- Fixed the Minecraft 1.21.11 Gradle resource-expansion syntax.
- Kept every version under one repository for distribution through one Modrinth project page.

## 0.2.1

- Corrected connection-reset classification so reset messages are not treated as timeouts.
- Added a dedicated connection-reset explanation that does not assume a specific underlying cause.
