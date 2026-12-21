# CX Client

A small Fabric utility client for **Minecraft 1.21.11** (Java 21): module system, click GUI, HUD arraylist, JSON config.

## Modules
Sprint, Speed, Flight, Fullbright, ESP (glow), KillAura. Open the GUI with **Right Shift**.

## Build (GitHub Actions)
1. Push this folder to a GitHub repo.
2. Open the **Actions** tab, run **Build** (it also runs on every push).
3. Download the `cxclient-jar` artifact. Put the jar (plus Fabric API) in `.minecraft/mods`.

Tag a commit `v1.0.0` and the workflow also attaches the jar to a GitHub Release.

## Adding a module
Create a class in `module/impl/` extending `Module`, override `onTick()` (and `onEnable`/`onDisable`),
then add it to the list in `ModuleManager`.

## Notes
- Uses official Mojang mappings. If a Minecraft method name fails to compile, check it against the 1.21.11 mappings.
- Cheat modules are for singleplayer and servers that allow them. Many servers ban them.
