# Constant Autosave Reforged

A NeoForge mod for **Minecraft 1.21.1** that periodically saves the current world.

## Commands

Permission level 2:

- `/autosave interval <seconds>` — changes the autosave interval immediately.
- `/autosave status` — displays the current interval.

The default interval is **60 seconds**. The mod calls Minecraft's world-save routine; it does not create a separate backup.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.251
- Java 21
- Gradle 8.8 (the included Windows launcher downloads it when needed)

## Building

On Windows:

```bat
gradlew.bat build
```

The compiled mod is written to `build/libs/`.

## Project layout

- `src/main/java/` — mod source
- `src/main/resources/` — mod metadata, language files, and icon
- `gradle/wrapper/` — Gradle wrapper configuration

Generated Gradle and build output is intentionally excluded from version control.
