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

Client analytics are **on by default**. Open the mod's settings in Mod Menu (Fabric) or the Mods list (Forge or NeoForge). In the client options, turn off **Send usage statistics** under **yori3o analytics** and save. This affects all participating yori3o mods in this game directory. You can also set `config/yori3o-telemetry/enabled.txt` to `false` before starting Minecraft.

Only yori3o receives reports at yori3o.com. Reports include random installation and session IDs, launch time, Minecraft and loader versions, supported yori3o mods and versions, game language, session length and time in worlds. They exclude hardware identifiers, account names, server addresses and other mods. Session details expire after 30 days and activity days after 61 days.

Turning off analytics clears queued sessions and keeps your local deletion credentials. **Delete my data** disables analytics and requests removal of your sessions and activity days. If offline, the request retries even after restarting. A hash of the old installation ID blocks late requests for eight days. Totals without installation IDs remain. Reopen the settings after deletion to enable analytics with a new ID.

Do not share or distribute the `config/yori3o-telemetry` directory. It contains private deletion credentials, queued events and your preference.
