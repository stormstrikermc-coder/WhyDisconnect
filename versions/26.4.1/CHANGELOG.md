# Changelog

## 0.2.1

- Fixed `SocketException: Connection reset` being incorrectly classified as a connection timeout.
- Added a dedicated **Connection reset** diagnosis with cautious guidance that does not assume a specific cause.
- Restricted timeout classification to explicit timeout messages and `SocketTimeoutException`.

## 0.2.0

- Added a WhyDisconnect button to Minecraft's native disconnect screen.
- Added an in-game diagnostic screen with the category, explanation, next step, and original Minecraft message.
- Added a Copy report action.
- Added a recent-history screen with up to ten locally retained reports.
- Added automatic pruning so the history folder keeps at most ten reports.
- Normalized Windows line endings when reading history.
- Added the Fabric Screen API dependency.

## 0.1.0

- Captured Minecraft's native disconnect reason.
- Classified common connection failures locally.
- Wrote `why-disconnect/latest.txt`.
