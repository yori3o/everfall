<div align="center">

# 🍂 Everfall

Interactive background particles for Minecraft menus: falling leaves, snowflakes, drifting petals and rising flames. Let them settle on buttons, sweep them away, or pick them up with your mouse.

[![Modrinth downloads](https://img.shields.io/modrinth/dt/yo-everfall?logo=modrinth&label=Modrinth)](https://modrinth.com/mod/yo-everfall)
[![License](https://img.shields.io/github/license/yori3o/everfall)](LICENSE)
[![Issues](https://img.shields.io/github/issues/yori3o/everfall)](https://github.com/yori3o/everfall/issues)

</div>

<p align="center">
  <img src="https://cdn.modrinth.com/data/rENFVC5k/images/e700056faf141ad4ad5bf91640b34ecfeaa048cc.png" width="32%" alt="Осень">
  <img src="https://cdn.modrinth.com/data/rENFVC5k/images/ec6800ba1fb95ebf9331bf7e67bf917d498d1b20.png" width="32%" alt="Зима">
  <img src="https://cdn.modrinth.com/data/rENFVC5k/images/8ae732194c20db55ce9e3c66f2bd2e164c04f572.png" width="32%" alt="Весна">
</p>

## ⭐ Features:

- Four seasonal themes with an auto-selection feature;
- Frost motes that rise behind menu controls, available through manual selection and the [temporary profile API](docs/RESOURCE_PROFILES.md).
- Interaction with the mouse cursor, collisions with widgets, and positional audio;
- Configurable settings for particle count, wind strength, gravity, sound, and other features;
- Support for custom profiles via resource packs.

## 📅 Supported versions

| Minecraft | Fabric | NeoForge |
|---|:---:|:---:|
| 1.21.1 | ✔️ | ✔️ |
| 26.1 | ✔️ | ✔️ |
| 26.2 | ✔️ | ✔️ |
| 26.3 | ✔️ | ✔️ |

## ⚙️ Getting started

Install the matching Everfall and **YetAnotherConfigLib (YACL)** versions on your client. On Fabric, **Mod Menu** provides the settings button; on NeoForge, open Everfall's configuration from the Mods screen.

Seasonal selection is enabled by default. Turn it off to choose a theme yourself, including Fire. Enable **Particles in the background** if you want the interface to cover the particles and disable interaction.

## 📖 Documentation

[Player settings, custom profiles and development](docs/README.md) · [Building all versions](docs/BUILD_AND_COMPATIBILITY.md)

## 🐞 Issues & suggestions

Found a bug or have an idea? [Open an issue](https://github.com/yori3o/everfall/issues). Include your Minecraft version, loader and relevant resource packs or menu mods.

## Usage analytics

This mod bundles Yori3o's Telemetry. Basic analytics are **on by default** for new profiles. Open the mod's settings in Mod Menu (Fabric) or Mods (Forge or NeoForge) and choose Off to opt out. The same setting applies to all participating Yori3o mods in this profile. No separate library download is required.

When enabled, the client sends one session to yori3o.com per launch, shared across supported mods in the same game directory. The report includes random installation and session IDs, launch time, Minecraft and loader versions, game language, supported yori3o projects and versions, total session length and time in worlds. No hardware ID, account name, other mods, world name or server address is included. When no supported mods are installed, the report lists only yo_telemetry. The server requires at least one project ID.

The installation UUID is generated at random for this profile, stored locally and sent over HTTPS as sender_uuid. The server stores its digest. The deletion secret is sent only to delete data.

Extended mode adds only the region code from the system locale at session start. Switching from Basic to Extended mid-session applies to the next session. Switching back stops region uploads, including queued retries. The mode is stored in config/yori3o-telemetry/mode.txt (off, basic or extended). Set it to off before launch to prevent collection. Older opt-in.txt and enabled.txt preferences are migrated on first use. Checkpoints are written locally every minute. Undelivered sessions are retried on later launches. Disabling clears queued sessions and keeps the deletion credentials. Confirming deletion turns off collection and queues a request that retries after network failure, including after a restart. A new opt-in after deletion creates a fresh identity. Keep the directory until deletion is confirmed and never share it with a modpack or bug report.

Session details expire after 30 days and activity days after 61 days. Deletion removes these records. A hash of the old ID prevents late uploads for eight days. Totals without identifiers remain.
