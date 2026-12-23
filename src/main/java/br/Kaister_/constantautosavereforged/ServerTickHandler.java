package br.kaister_.constantautosavereforged;

import net.minecraft.server.MinecraftServer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class ServerTickHandler {
    private static final int DEFAULT_INTERVAL_SECONDS = 300;
    private static int intervalSeconds = DEFAULT_INTERVAL_SECONDS;
    private static int tickCounter = 0;

    private ServerTickHandler() {}

    public static void register() {
        NeoForge.EVENT_BUS.addListener(ServerTickHandler::onServerTick);
    }

    private static void onServerTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        if (!server.isRunning()) return;

        tickCounter++;
        int intervalTicks = intervalSeconds * 20;
        if (tickCounter >= intervalTicks) {
            tickCounter = 0;

            // Do not force an immediate storage flush on every periodic autosave.
            // Chunk data can be written by the normal asynchronous storage pipeline;
            // shutdown/manual saves remain responsible for flushing pending writes.
            server.saveEverything(false, false, false);
        }
    }

    public static void setIntervalSeconds(int seconds) {
        intervalSeconds = Math.max(1, seconds);
        tickCounter = 0;
    }

    public static int getIntervalSeconds() {
        return intervalSeconds;
    }
}
