package br.kaister_.constantautosavereforged;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public final class AutosaveCommand {
    private AutosaveCommand() {}

    public static void register() {
        NeoForge.EVENT_BUS.addListener(AutosaveCommand::onRegisterCommands);
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
            Commands.literal("autosave")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("interval")
                    .then(Commands.argument("seconds", IntegerArgumentType.integer(1))
                        .executes(context -> {
                            int seconds = IntegerArgumentType.getInteger(context, "seconds");
                            ServerTickHandler.setIntervalSeconds(seconds);
                            context.getSource().sendSuccess(
                                () -> Component.translatable(
                                    "commands.constantautosavereforged.interval_set",
                                    seconds
                                ),
                                true
                            );
                            return 1;
                        })
                    )
                )
                .then(Commands.literal("status")
                    .executes(context -> {
                        int seconds = ServerTickHandler.getIntervalSeconds();
                        context.getSource().sendSuccess(
                            () -> Component.translatable(
                                "commands.constantautosavereforged.status",
                                seconds
                            ),
                            false
                        );
                        return 1;
                    })
                )
        );
    }
}
