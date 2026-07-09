# discord-cmd

A tiny Paper plugin for [Horizons SMP](https://discord.gg/zPZBPbQgx) that adds an in-game `/discord` command, so players can quickly grab the server's Discord invite link without alt-tabbing to a website or wiki page.

This is one of several small custom plugins written for Horizons SMP. It is independent of "Ori", the server's Discord bot that relays chat/events between Discord and the game — `discord-cmd` doesn't talk to Discord at all, it simply prints a static invite link in chat.

## What it does

- Registers a single command, `/discord`.
- When run, it sends the player a chat message with a clickable link to the server's Discord invite, formatted with [MiniMessage](https://docs.advntr.dev/minimessage/index.html) (colored text + a clickable, underlined URL).
- That's it — no listeners, no external network calls, no persistent config or data.

The invite link is currently hardcoded in [`DiscordCmd.java`](src/main/java/nl/jdries/discordcmd/DiscordCmd.java). If you fork this for your own server, update the `MSG` constant (and the invite URL inside it) before building.

## Requirements

- Java 21+
- Maven
- A Paper server on API version 1.21.11 (`api-version: "26.1.1"` in `plugin.yml`)

## Build

```bash
mvn package
```

The built jar will be at `target/discord-cmd-1.0.jar`.

## Install

1. Build the jar (see above), or grab it from a release if one is published.
2. Drop `discord-cmd-1.0.jar` into your Paper server's `plugins/` folder.
3. Restart or reload the server.

No configuration file is required — the plugin has no `config.yml`. To change the Discord invite link, edit the `MSG` constant in source and rebuild.

## Commands & Permissions

| Command    | Description                        | Permission |
|------------|-------------------------------------|------------|
| `/discord` | Sends the Discord invite link       | none (open to all players) |

`plugin.yml` sets the command's permission to `""`, meaning it's usable by anyone with no permission plugin configuration needed.

## License

No license specified yet — all rights reserved by default. Open an issue if you'd like to use this and need an explicit license.
