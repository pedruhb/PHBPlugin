package com.eu.habbo.phbrconcommands.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbrconcommands.PHBPlugin;
import com.eu.habbo.phbrconcommands.rconcommands.DesligarEmuladorCommand;
import com.eu.habbo.phbrconcommands.rconcommands.ObtemInformacoesCommand;
import com.eu.habbo.phbrconcommands.rconcommands.ReiniciarEmuladorCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadPlayerCommands {
    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    public static void loadPlayerCommands() {
        try {
            LOGGER.info("[PHBRconCommands] - Loading commands...");
            Emulator.getRconServer().addRCONMessage("desligar", (Class) DesligarEmuladorCommand.class);
            Emulator.getRconServer().addRCONMessage("reiniciar", (Class) ReiniciarEmuladorCommand.class);
            Emulator.getRconServer().addRCONMessage("serverinfo", (Class) ObtemInformacoesCommand.class);
            Emulator.getRconServer().addRCONMessage("cataltd", (Class) com.eu.habbo.phbrconcommands.rconcommands.CataLTDCommand.class);
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
