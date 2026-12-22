<h1 align="center">Carpet-INF-Addition</h1>

<p align="center">
  <strong>Everyone in the frame. Yes, even the spectators.</strong><br>
  A Fabric Carpet extension for INF Server
</p>

<p align="center">
  <a href="https://github.com/sweetljk/Carpet-INF-Addition/releases/download/mc26.4.1-v0.3.0/Carpet-INF-Addition-0.3.0-mc26.4.1.jar"><strong>Download the 26.4.1 JAR</strong></a> ·
  <a href="https://github.com/sweetljk/Carpet-INF-Addition/releases">All versions</a> ·
  <a href="#server-settings">Server settings</a> ·
  <a href="README.md">简体中文</a>
</p>

![Five players under cherry trees, including a tiny player with a sword on a bookshelf, a player wearing TNT and a floating spectator head](docs/group-photo.png)

<p align="center"><sub>Minecraft 26.4 · From left to right, <code>/big</code> · <code>/sit</code> · <code>/small</code> · <code>/hat</code> · <code>visibleSpectators</code></sub></p>

## Recreate the group photo

Commands require operator access by default. [Let everyone join in](#server-settings).

**Pick a height.** The player holding a poppy used `/big`. The swordsman on the bookshelf used `/small`. Each command sets a fixed scale, so repeating it has no extra effect. Type **`/normal`** to return to **1×**.

| Grow | Scale | Shrink | Scale |
| --- | ---: | --- | ---: |
| `/big` | **1.5×** | `/small` | **0.3×** |
| `/big pro` | **2×** | `/small pro` | **0.2×** |
| `/big pro max` | **3×** | `/small pro max` | **0.1×** |

**Take a seat.** Stand on a block and type `/sit`. Press your sneak key (<kbd>Shift</kbd> by default) to stand up. The temporary seat disappears when you leave it.

**Pick a hat.** Type `/hat` to wear one item from your main hand. The player on the right picked TNT. In Survival, your previous headgear goes back into your inventory. If no slot is free after the swap, look for it on the ground.

**Bring spectators into the shot.** An operator can run `/carpet visibleSpectators true` to show spectators as floating heads. The change takes effect even when everyone stands still.

<details>
<summary>Why can’t I swap hats?</summary>

- Spectators cannot use `/hat`. A worn item with Curse of Binding also blocks the swap.
- Totems of Undying and shulker boxes containing items cannot be worn. Empty shulker boxes are fine.
- In Creative, you keep the item in your hand, but the previous headgear is replaced without being returned. Take it off first if you want to keep it.

</details>

## Installation

This branch targets **Minecraft Java 26.4.1**. The test environment uses Java 25, Fabric Loader 0.20.1, Fabric API 0.170.1+26.4.1 and [Carpet 26.4.1+v261219](https://github.com/gnembon/fabric-carpet/releases/tag/v26.4.1). [Find a different version](https://github.com/sweetljk/Carpet-INF-Addition/blob/main/README.en.md#installation).

1. Install [Fabric Loader](https://fabricmc.net/use/), [Fabric API](https://modrinth.com/mod/fabric-api) and [Carpet](https://modrinth.com/mod/carpet) for your Minecraft Java Edition version.
2. Add `Carpet-INF-Addition-0.3.0-mc26.4.1.jar` to the `mods` folder of your server or singleplayer instance. Keep only one copy installed.
3. Start the server or open a world. As an operator, run `/carpet list inf` and check that the four rules below appear.

## Server settings

Player commands are operator-only by default. Set each command rule to `true` for everyone, `ops` for operators or `false` to disable it.

| Rule | Default | Controls |
| --- | --- | --- |
| `commandHat` | `ops` | `/hat` |
| `commandSit` | `ops` | `/sit` |
| `commandScale` | `ops` | `/big`, `/small`, `/normal` and all presets |
| `visibleSpectators` | `false` | Whether other players can see spectators |

**For one photo session**, run these commands one at a time. The saved settings return on restart.

```mcfunction
/carpet commandHat true
/carpet commandSit true
/carpet commandScale true
/carpet visibleSpectators true
```

After the photo, set the first three rules back to `ops` and `visibleSpectators` to `false` to restore the original defaults.

**Want everyone to be able to sit after a restart?** Run `/carpet setDefault commandSit true`. To clear the saved setting, run `/carpet removeDefault commandSit`.

<details>
<summary><strong>Build from source · 26.4.1</strong></summary>

Use JDK 25 with the included Gradle 9.8.0 wrapper and Loom 1.19.7. The [Carpet dependency](libs/) is available at build time and is installed separately in the game.

| Platform | Build and test | Tests only |
| --- | --- | --- |
| Windows | `.\gradlew.bat clean build` | `.\gradlew.bat runGameTest` |
| Linux / macOS | `./gradlew clean build` | `./gradlew runGameTest` |

The [five GameTests](src/gametest/java/com/inf/carpetaddition/InfGameTest.java) cover scale and permissions, hats, a full inventory, seating and spectator tracking. The test world lives in `build/run/gameTest/` and the JARs in `build/libs/`. If native libraries are missing from the Gradle cache, pass `-PminecraftLibraries=<path>` with the path to your Minecraft `libraries` directory.

</details>

---

Built by [sweetljk](https://github.com/sweetljk) for **INF Server** · [LGPL-3.0-only](LICENSE) · [Report an issue](https://github.com/sweetljk/Carpet-INF-Addition/issues)

Parts of the hat, seating and spectator features come from [VulpeusCarpet](https://github.com/Vulpeus-Server/vulpeus-carpet). Copyright © 2024 VulpeusServer and contributors. See [NOTICE](NOTICE.md).
