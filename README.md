# Thirst
Thirst plugin for Spigot. Adds a thirst mechanic into minecraft!

Spigot Link: https://www.spigotmc.org/resources/thirst.24610/

---

## Revival port — Paper 1.21.1

This repository is an unofficial revival fork of [cadenkriese/Thirst](https://github.com/cadenkriese/Thirst). The original project is no longer maintained for current servers, so it has been ported to **Paper 1.21.1** (Java 21). All credit for the original plugin goes to its original author(s). The original license and copyright notices are preserved unchanged — see `LICENSE` in this repository (license: GPL-3.0).

Current port version: **1.9.11-lakuna.2** — see [CHANGELOG.md](CHANGELOG.md) for the port's change history.

What changed in the port:
- Paper API 1.21.1; Java 21; PlaceholderAPI 2.11.6 expansion rewrite; WorldGuard 7 support; HikariCP 5.1.0.
- The Yamler dependency was rebuilt from source and is bundled under libs-repo (the upstream repositories are gone); MVdW/AutoUpdater stubs are compile-time only and not bundled.
- bStats removed (the original author's bStats ID could not be recovered).
- Fixed drinking not restoring thirst (legacy potion data comparison).
- 1.9.11-lakuna.2: the water check is limited to PotionMeta WATER; leftover debug output removed.
