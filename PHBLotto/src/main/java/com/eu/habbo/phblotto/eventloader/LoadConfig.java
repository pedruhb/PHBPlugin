package com.eu.habbo.phblotto.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phblotto.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadConfig() {
        try {
            Emulator.getConfig().register("commands.option.lotto.count", "count");
            Emulator.getConfig().register("commands.option.lotto.award", "award");
            Emulator.getConfig().register("commands.option.lotto.list", "list");
            Emulator.getConfig().register("commands.option.lotto.cost_amount", "900");
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
