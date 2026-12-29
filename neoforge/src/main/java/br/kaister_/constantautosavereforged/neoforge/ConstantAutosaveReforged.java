package br.kaister_.constantautosavereforged.neoforge;

import net.neoforged.fml.common.Mod;

@Mod(ConstantAutosaveReforged.MOD_ID)
public final class ConstantAutosaveReforged {
    public static final String MOD_ID = "constantautosavereforged";

    public ConstantAutosaveReforged() {
        ServerTickHandler.register();
        AutosaveCommand.register();
    }
}
