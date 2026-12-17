# Carpet-INF-Addition 0.3.0 · Minecraft 26.4

Carpet-INF-Addition 是 INF Server 使用的 Fabric Carpet 附属模组。26.4 版沿用 26.3 的命令、规则和默认权限，用 Carpet 的 `CommandHelper.commandPermission` 注册命令。

## 安装

在 Minecraft **26.4** 实例或服务器的 `mods` 目录放入 `Carpet-INF-Addition-0.3.0-mc26.4.jar`，同一目录只保留一个版本。带 `-sources` 的文件用于阅读源码。

本版使用 Java 25、Fabric Loader 0.20.1、[Fabric API 0.169.4+26.4](https://maven.fabricmc.net/net/fabricmc/fabric-api/fabric-api/0.169.4%2B26.4/) 和 Carpet 26.4+v261209 构建和测试。Carpet 与 Fabric API 单独安装。

## 命令与规则

| Carpet 规则 | 默认值 | 用途 |
| --- | --- | --- |
| `commandHat` | `ops` | 允许使用 `/hat` |
| `commandSit` | `ops` | 允许使用 `/sit` |
| `commandScale` | `ops` | 允许使用 `/big`、`/small`、`/normal` |
| `visibleSpectators` | `false` | 开启后，普通玩家也能看到旁观者的头部 |

例如，管理员执行 `/carpet commandSit true` 可允许所有玩家坐下，执行 `/carpet commandSit ops` 可恢复默认权限。执行 `/carpet visibleSpectators true` 后，已经在旁观模式的玩家无需移动即可被看到。

- `/hat` 将一件主手物品戴在头上。生存模式下，原头饰会退回背包，背包没有空位时会掉落。旁观者无法换帽，绑定诅咒、不死图腾和装有物品的潜影盒限制保持不变。
- `/sit` 让站在地面上的玩家坐下。按潜行键离座时，临时盔甲架会被清理。

| 放大 | 倍率 | 缩小 | 倍率 |
| --- | --- | --- | --- |
| `/big` | 1.5× | `/small` | 0.3× |
| `/big pro` | 2× | `/small pro` | 0.2× |
| `/big pro max` | 3× | `/small pro max` | 0.1× |

执行 `/normal` 恢复到 1×。

## 构建与测试

使用 JDK 25、Gradle Wrapper 9.8.0 和 Loom 1.19.7，参考 [Fabric 26.4 开发说明](https://fabricmc.net/2026/12/08/264.html)。本工程在 `libs` 中提供编译、测试用的 `fabric-carpet-26.4+v261209.jar`，构建不会把它嵌入成品。

在项目根目录运行 `gradlew.bat clean build`，Linux 或 macOS 下运行 `./gradlew clean build`。如果 Gradle 缓存中缺少原生库，可以通过 `-PminecraftLibraries=<路径>` 指定本机 Minecraft 的 `libraries` 目录。

`build` 会运行 `src/gametest` 中的五项 [Fabric GameTest](https://docs.fabricmc.net/develop/automatic-testing)，覆盖缩放权限和倍率、换帽、满背包掉落、坐下与离座、旁观者追踪。测试世界位于 `build/run/gameTest`。可运行 `gradlew.bat runGameTest` 单独测试。成品与源码 JAR 位于 `build/libs`。

## Credits

This project contains portions derived from **VulpeusCarpet**:

https://github.com/Vulpeus-Server/vulpeus-carpet

Copyright (C) 2024 VulpeusServer and contributors.

The corresponding source code is licensed under the **GNU Lesser General Public License v3.0**.

## License

Carpet-INF-Addition is licensed under the **GNU Lesser General Public License v3.0 (LGPL-3.0)**.

See [LICENSE](LICENSE) for the full license text.

## Author

**INF Server**

Source code:

https://github.com/sweetljk/Carpet-INF-Addition
