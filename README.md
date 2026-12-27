# Imposter — Fabric 1.21.11

A client-side mod that creates fake player messages.

## Commands

- `/imp <name> <message>` — broadcasts a message using Minecraft's built-in `chat.type.text` translation.
- `/impmsg <to> <name> <message>` — sends the recipient the built-in incoming private-message translation.

Examples:

```text
/imp Steve The Overworld!
/impmsg Alex The Nether!
```

I don't know what i'm doing with my time anymore

## Server permissions

The mod sends client-side `/tellraw` commands. The server must permit the player to execute `/tellraw` (usually operator/cheats permission). It does not bypass server permissions (lowkey gotta find a way to make that possible, but I don't got time to do that right now)

`/impmsg` targets one player with `/tellraw`, formatted using the vanilla incoming-whisper translation. It is not a real `/msg` packet (duh)
