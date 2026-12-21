# Contributing

Thanks for helping improve WhyDisconnect.

1. Open an issue before large changes so the intended behavior can be discussed.
2. Keep diagnosis wording cautious: a disconnect message is evidence, not necessarily proof of the underlying cause.
3. Do not add telemetry, remote report uploads, credential collection, or collection of server details without an explicit privacy review and user-facing disclosure.
4. Keep Minecraft-generation-specific code inside its matching `versions/<minecraft-version>/` directory.
5. Build the affected target with its configured JDK and run it in a clean Fabric instance.
6. Include the exact Minecraft version, Fabric Loader/API versions, logs, and reproduction steps in bug reports. Remove account tokens, passwords, and private server information.

All contributions must be original or compatible with the licenses of their sources. By submitting a contribution, you agree it may be distributed under the repository's MIT License unless otherwise stated.
