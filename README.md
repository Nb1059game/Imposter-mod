# Imposter — Fabric 1.21.11

A client-side, command-only Fabric mod that creates vanilla-formatted tellraw messages.

## Commands

- `/imp <name> <message>` — broadcasts a message using Minecraft's built-in `chat.type.text` translation.
- `/impmsg <to> <name> <message>` — sends the recipient the built-in incoming private-message translation.

Examples:

```text
/imp Steve Hello everyone!
/impmsg Alex Steve Hey, what's up?
```

These are staged tellraw messages, not authenticated player chat. There is no Imposter prefix, disclaimer, GUI, screen, keybind, or configuration menu.

## Server permissions

The mod sends normal server-side `/tellraw` commands. The server must permit the player to execute `/tellraw` (usually operator/cheats permission). It does not bypass server permissions.

`/impmsg` targets one player with `/tellraw`, formatted using the vanilla incoming-whisper translation. It is not a real `/msg` packet.

## Build locally

Requires JDK 21 and internet access:

```bash
./gradlew build
```

The JAR is written to `build/libs/`.

## Build online without installing Java locally

This project includes `.github/workflows/build.yml`.

1. Create a new GitHub repository.
2. Upload the contents of this project folder to the repository (not the ZIP file itself).
3. Open the repository's **Actions** tab.
4. Select **Build Imposter** and run it with **Run workflow**, or push a commit.
5. Wait for the workflow to finish successfully.
6. Open the completed workflow run and download the `imposter-fabric-1.21.11` artifact.

GitHub Actions runs the build on a hosted Linux machine with Java 21. No Java or Gradle installation is needed on your Mac for this online build.
