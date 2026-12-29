# Constant Autosave Reforged

A lightweight autosave mod for Minecraft. The same distributable JAR targets **Forge 1.20.1**, **Forge 1.21.1**, and **NeoForge 1.21.1**.

## Commands

Permission level 2:

- `/autosave interval <seconds>` — changes the autosave interval immediately.
- `/autosave status` — displays the current interval.

The default interval is **300 seconds (5 minutes)**. The mod uses Minecraft's normal world-save routine; it does not create a separate backup. It works in dedicated servers and integrated single-player worlds.

## Build

Run `gradlew.bat universalJar` on Windows. The single distributable archive is written to `build/libs/`.

The Forge implementation is compiled against Forge 1.20.1 and targets the compatible Forge event API shared with Forge 1.21.1. The NeoForge implementation is compiled separately against NeoForge 1.21.1.
