Constant Autosave Reforged - NeoForge 1.21.1

Build:
  gradlew build

The compiled JAR will be in build/libs/.

Commands (permission level 2):
  /autosave interval <seconds>
      Changes the autosave interval immediately.
      Example: /autosave interval 30

  /autosave status
      Shows the current interval.

Default interval: 60 seconds.

The mod calls MinecraftServer.saveEverything(false, true, false), so it performs a real world save rather than creating a separate backup.
