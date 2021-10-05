package com.eu.habbo.phbrconcommands.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbrconcommands.PHBPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadTexts {
    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    public static void loadTexts() {
        try {
            LOGGER.info("[PHBRconCommands] - Loading texts...");
            Emulator.getTexts().register("rconcommands.cataltd.notification", "A new rare has been added to the hotel, hurry up to be the first to buy!");
            Emulator.getTexts().register("rconcommands.uptime.day", "day");
            Emulator.getTexts().register("rconcommands.uptime.hour", "hour");
            Emulator.getTexts().register("rconcommands.uptime.minute", "minute");
            Emulator.getTexts().register("rconcommands.uptime.second", "second");
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
