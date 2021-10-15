package com.eu.habbo.phbcommands.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbcommands.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadConfig() {
        try {
            LOGGER.info("[PHBCommands] - Loading Settings...");

            Emulator.getConfig().register("commands.cmd_reward.badge.prefix", "NVLL");
            Emulator.getConfig().register("commands.cmd_reward.badge.max", "100");
            Emulator.getConfig().register("commands.cmd_reward.remove.old.badge", "0");
            Emulator.getConfig().register("commands.cmd_reward.seasonal.id", "103");

            Emulator.getConfig().register("commands.afk.enable", "517");

            Emulator.getConfig().register("commands.rosie.bubble.image.url","${image.library.url}notifications/generic.png");
            Emulator.getConfig().register("commands.rosie.buyroom.currency.type","5");

            Emulator.getConfig().register("commands.staffons.minrank", "10");

            Emulator.getConfig().register("phbcommands.blockcmd.enabled", "1");

            Emulator.getConfig().register("phbplugin.cmd_tie.enable", "995");


        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
