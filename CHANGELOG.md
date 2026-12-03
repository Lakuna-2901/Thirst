# Changelog

Changes introduced by this revival port. The original project's own history lives in the original repository ([cadenkriese/Thirst](https://github.com/cadenkriese/Thirst)) and in this fork's git history.

## [1.9.11-lakuna.2] — 2026-12-03

Unofficial port of [cadenkriese/Thirst](https://github.com/cadenkriese/Thirst) to Paper 1.21.1 / Java 21. License: GPL-3.0 (unchanged from the original).

### Port changes
- Paper API 1.21.1; Java 21; PlaceholderAPI 2.11.6 expansion rewrite; WorldGuard 7 support; HikariCP 5.1.0.
- The Yamler dependency was rebuilt from source and is bundled under libs-repo (the upstream repositories are gone); MVdW/AutoUpdater stubs are compile-time only and not bundled.
- bStats removed (the original author's bStats ID could not be recovered).
- Fixed drinking not restoring thirst (legacy potion data comparison).
- 1.9.11-lakuna.2: the water check is limited to PotionMeta WATER; leftover debug output removed.

### Verification
- Built successfully and verified running on a Paper 1.21.1 test server (survival2).
