package com.eu.habbo.phbprefix.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.phbprefix.Main;
import com.eu.habbo.phbprefix.commands.NameColorCommand;
import com.eu.habbo.phbprefix.commands.PrefixColorCommand;
import com.eu.habbo.phbprefix.commands.PrefixCommand;
import com.eu.habbo.phbprefix.commands.TextColorCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadPlayerCommands {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadPlayerCommands() {
        try {
            LOGGER.info("[PHBPrefixSystem] - Loading commands...");
            CommandHandler.addCommand(new PrefixCommand("cmd_prefix", Emulator.getTexts().getValue("commands.cmd_prefix.keys").split(";")));
            CommandHandler.addCommand(new PrefixColorCommand("cmd_prefixcolor", Emulator.getTexts().getValue("commands.cmd_prefixcolor.keys").split(";")));
            CommandHandler.addCommand(new NameColorCommand("cmd_namecolor", Emulator.getTexts().getValue("commands.cmd_namecolor.keys").split(";")));
            CommandHandler.addCommand(new TextColorCommand("cmd_textcolor", Emulator.getTexts().getValue("commands.cmd_textcolor.keys").split(";")));
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage());
        }
    }
}
