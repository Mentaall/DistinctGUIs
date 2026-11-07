# Distinct GUIs

Give every part of Minecraft's interface its **own GUI scale**.

Open **Mod Menu -> Distinct GUIs -> Config**. Each button cycles `Default, GUI 1, GUI 2, ...`.
"Default" follows the normal Options -> Video Settings -> GUI Scale.

- **HUD: Bars & Items** - crosshair, hotbar, health, armor, hunger, air, mount health, XP bar/level, held item name, status effects, spectator menu
- **HUD: Overlays & Text** - boss bars, chat, scoreboard, player list, title, action bar, caption subtitles
- **Menus & Screens** - inventory, containers, pause, title, options, worlds/servers, chat screen, death screen, everything else

Config file: `config/distinctguis.json`

## Build

`./gradlew build` -> jar in `build/libs/` (use the one without `-sources`).
On GitHub: push, open the **Actions** tab, download the `Artifacts` zip. Tag `v1.0.0` to get a Release.

## License

CC0-1.0
