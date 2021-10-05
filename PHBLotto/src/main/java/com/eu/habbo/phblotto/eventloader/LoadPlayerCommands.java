package com.eu.habbo.phblotto.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.phblotto.Main;
import com.eu.habbo.phblotto.commands.LoteriaCommand;
import com.eu.habbo.phblotto.commands.LoteriaComprarCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadPlayerCommands {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadPlayerCommands() {
        try {
            LOGGER.info("[PHBLotto] - Loading Commands...");
            CommandHandler.addCommand(new LoteriaComprarCommand("cmd_buylotto", Emulator.getTexts().getValue("commands.cmd_buylotto.keys").split(";")));
            CommandHandler.addCommand(new LoteriaCommand("cmd_lotto", Emulator.getTexts().getValue("commands.cmd_lotto.keys").split(";")));
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
