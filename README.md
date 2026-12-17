<h1 align="center">Carpet-INF-Addition</h1>

<p align="center">
  <strong>拍张合影吧，旁观的那位也看镜头！</strong><br>
  为 INF Server 开发的 Fabric Carpet 附属模组
</p>

<p align="center">
  <a href="https://github.com/sweetljk/Carpet-INF-Addition/releases/download/mc26.4-v0.3.0/Carpet-INF-Addition-0.3.0-mc26.4.jar"><strong>下载 26.4 版 JAR</strong></a> ·
  <a href="https://github.com/sweetljk/Carpet-INF-Addition/releases">所有版本</a> ·
  <a href="#服主设置">服主设置</a> ·
  <a href="README.en.md">English</a>
</p>

![樱花树下的五人合影，左边的玩家放大了身形，另一位坐在唱片机上。书架上站着小剑客，右侧的玩家头戴 TNT，旁边飘着旁观者的头。](docs/group-photo.png)

<p align="center"><sub>26.4 实机合影　从左到右依次是 <code>/big</code> · <code>/sit</code> · <code>/small</code> · <code>/hat</code> · <code>visibleSpectators</code></sub></p>

## 这张合影怎么拍

命令默认仅管理员可用。想让全服一起拍？[临时开放权限](#服主设置)

**选个身高。** 左边拿花的玩家用了 `/big`，书架上的小剑客用了 `/small`。每条命令直接设置倍率，连续执行不会叠加。拍完输入 **`/normal`**，恢复到 **1×**。

| 放大 | 倍率 | 缩小 | 倍率 |
| --- | ---: | --- | ---: |
| `/big` | **1.5×** | `/small` | **0.3×** |
| `/big pro` | **2×** | `/small pro` | **0.2×** |
| `/big pro max` | **3×** | `/small pro max` | **0.1×** |

**找个位子。** 站在唱片机或其他方块上，输入 `/sit` 原地坐下。按潜行键（默认 <kbd>Shift</kbd>）起身，临时座位随即消失。

**挑顶帽子。** `/hat` 会把主手中的一件物品戴在头上。右边那位选了 TNT。生存模式下，原来的头饰会放回背包。如果换完仍没有空位，记得在脚边捡起来。

**让旁观者入镜。** 管理员输入 `/carpet visibleSpectators true`，其他玩家就能看到旁观者飘在空中的头部。26.4 版会立即刷新显示，双方都不用移动。

<details>
<summary>为什么换不了帽子？</summary>

- 旁观模式下不能使用 `/hat`。当前头饰带有绑定诅咒时也无法替换。
- 不死图腾和装有物品的潜影盒不能戴。空潜影盒可以。
- 创造模式下不会扣除手中物品，也不会返还原头饰。想保留旧头饰，请先手动取下。

</details>

## 安装与版本

请按 **Minecraft 版本** 选择下载页。26.3 和 26.4 的模组版本号都是 0.3.0，请认准文件名末尾的游戏版本。

| Minecraft | 下载页面 | 源码分支 |
| --- | --- | --- |
| **26.4** | [mc26.4-v0.3.0](https://github.com/sweetljk/Carpet-INF-Addition/releases/tag/mc26.4-v0.3.0) | [`26.4`](https://github.com/sweetljk/Carpet-INF-Addition/tree/26.4) |
| 26.3 | [v0.3.0](https://github.com/sweetljk/Carpet-INF-Addition/releases/tag/v0.3.0) | [`26.3`](https://github.com/sweetljk/Carpet-INF-Addition/tree/26.3) |
| 26.2 | [v0.2.1](https://github.com/sweetljk/Carpet-INF-Addition/releases/tag/v0.2.1) | [`26.2`](https://github.com/sweetljk/Carpet-INF-Addition/tree/26.2) |
| 26.1.2 | [mc26.1.2-v0.2.1](https://github.com/sweetljk/Carpet-INF-Addition/releases/tag/mc26.1.2-v0.2.1) | [`26.1.2`](https://github.com/sweetljk/Carpet-INF-Addition/tree/26.1.2) |
| 1.21.11 | [v0.1.1](https://github.com/sweetljk/Carpet-INF-Addition/releases/tag/v0.1.1) | [`main`](https://github.com/sweetljk/Carpet-INF-Addition/tree/main) |

1.21.11 版需要 Fabric Loader 0.19.2+ 和 Carpet 1.4.193+。

1. 为对应的 Minecraft Java 版安装 [Fabric Loader](https://fabricmc.net/use/)、[Fabric API](https://modrinth.com/mod/fabric-api) 和 [Carpet](https://modrinth.com/mod/carpet)。
2. 将对应版本的成品 JAR 放入服务器或单人游戏实例的 `mods` 文件夹。同一实例只保留一个版本。
3. 启动游戏或服务器后，用管理员权限执行 `/carpet list inf`，确认能看到下方四条规则。

## 服主设置

前三条规则分别控制一组命令，可设为 `true`（所有玩家）、`ops`（仅管理员）或 `false`（禁用）。

| 规则 | 默认值 | 控制内容 |
| --- | --- | --- |
| `commandHat` | `ops` | `/hat` |
| `commandSit` | `ops` | `/sit` |
| `commandScale` | `ops` | `/big`、`/small`、`/normal` 及所有档位 |
| `visibleSpectators` | `false` | 普通玩家能否看见旁观者 |

**合影前，临时开放给全服。** 管理员逐行执行下面的命令。重启后，规则会恢复为存档中的设置。

```mcfunction
/carpet commandHat true
/carpet commandSit true
/carpet commandScale true
/carpet visibleSpectators true
```

拍完后，可以把前三条规则改回 `ops`，把 `visibleSpectators` 改回 `false`。

**想让大家随时都能坐下？** 执行 `/carpet setDefault commandSit true`。要移除保存的设置，执行 `/carpet removeDefault commandSit`。

<details>
<summary><strong>从源码构建</strong></summary>

`main` 分支对应 **1.21.11**，使用 JDK 21。要构建 **26.4**，请使用 JDK 25 并检出对应分支。

```sh
git clone --branch 26.4 --single-branch https://github.com/sweetljk/Carpet-INF-Addition.git
cd Carpet-INF-Addition
```

在 Windows 下运行 `.\gradlew.bat clean build`，Linux 或 macOS 下运行 `sh gradlew clean build`。成品在 `build/libs/`。

</details>

---

由 [sweetljk](https://github.com/sweetljk) 为 **INF Server** 开发 · [LGPL-3.0-only](LICENSE) · [反馈问题](https://github.com/sweetljk/Carpet-INF-Addition/issues)

换帽、坐下和旁观者可见功能的部分代码源自 [VulpeusCarpet](https://github.com/Vulpeus-Server/vulpeus-carpet)。Copyright © 2024 VulpeusServer and contributors. 详见 [NOTICE](NOTICE.md)。
