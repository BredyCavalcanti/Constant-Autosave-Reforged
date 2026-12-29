package br.kaister_.constantautosavereforged;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;

public final class ServerTickHandler {
    private static final int DEFAULT_INTERVAL_SECONDS = 300;
    private static int intervalSeconds = DEFAULT_INTERVAL_SECONDS;
    private static int tickCounter;
    private static MinecraftServer activeServer;

    private ServerTickHandler() {}

    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(ServerTickHandler::onServerTick);
    }

    private static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        MinecraftServer server = event.getServer();
        if (!server.isRunning()) return;

        if (activeServer != server) {
            activeServer = server;
            tickCounter = 0;
        }

        if (++tickCounter >= intervalSeconds * 20) {
            tickCounter = 0;
            server.saveEverything(false, true, false);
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
