#Ultrabans
Administration system for Minecraft Bukkit Servers
[![Build Status](http://ci.modcrafting.com/job/Ultrabans/badge/icon)](http://ci.modcrafting.com/job/Ultrabans/)
Warning builds may pass, this only means that it compiled without errors, this does not indicate a fully functional build.
#Licensing
![Open Source](http://www.gnu.org/graphics/gplv3-127x51.png)
To view a full copy of the license see https://github.com/deathmarine/Ultrabans/blob/master/License

## Paper 1.21.1 port (4.0.0-lakuna.1)

Fork port by Lakuna (2026-12-13) of deathmarine/Ultrabans 4.0.0
(GPL-3.0; see the bundled `License` file, also included in the jar).
Original copyright notices are unchanged.

- Paper 1.21.1 / Java 21 (`paper-api`, `api-version: 1.21`,
  maven-compiler-plugin 3.13.0). The original pom had no Bukkit
  dependency and targeted Java 1.6 with Windows-style paths.
- The upstream HEAD was a merge of a half-finished UUID rewrite and
  did not compile or load as-is. Reconciled minimally:
  - main class cache fields restored to the
    `Map<String, List<InfoBan>>` model the rest of the code uses;
    references to never-committed `CheckID` / `InfoIP` / `InfoAlias`
    classes removed (`checkIPofUUID` / `checkUUIDofIP` reimplemented
    over `cacheIP`)
  - `InfoBan` gained the 5-argument constructor and `getName()`
    (first alias, else UUID) that callers already expected
  - `Database` gained `addPlayer` / `getAddress` / `setAddress` /
    `getName` compatibility methods; `addUUID` now actually binds
    the alias parameter
  - `Unban` uses `InfoBan` (was the renamed-away `BanInfo`) and
    UUID-keyed cache/DB access; vanilla unban via `BanList.pardon`
    (`OfflinePlayer.setBanned` was removed)
  - `Mute` keys the muted set by UUID, matching the chat listener
  - permission checks fixed from `ultraban.*` to the declared
    `ultrabans.*` nodes
  - SQLite DDL: missing comma after `alias`, `%table%` placeholders
    now substituted; MySQL bans table gained the `alias` column
  - `config.yml`: committed merge-conflict markers removed,
    `MySQL.Password` indentation fixed
  - login listener IP-ban lookup read the wrong cache key;
    admin/reason message substitution fixed
  - `Ban` treats RCON (RemoteConsoleCommandSender) like the
    console for the override-permission exemption
  - `Ping` uses `Player#getPing()` instead of NMS reflection, and
    its placeholder replacement now takes effect
  - `Formatting.validIP` alias added, null offline names guarded,
    `deletePlyrdat` returns whether anything was deleted
- SQLite storage works out of the box (driver bundled with Paper).
  MySQL mode is untested.
