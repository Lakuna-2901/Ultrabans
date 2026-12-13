# Changelog

## 4.0.0-lakuna.1 (2026-12-13)

- Paper 1.21.1 / Java 21 port of Ultrabans 4.0.0 (GPL-3.0).
- Reconciled the half-finished upstream UUID rewrite so the plugin
  compiles and runs: cache model, missing classes/methods, Unban and
  Mute UUID keying, permission node names, SQLite/MySQL DDL,
  config.yml merge-conflict markers, login IP-ban lookup, Ping via
  Player#getPing. See README.md for details.
