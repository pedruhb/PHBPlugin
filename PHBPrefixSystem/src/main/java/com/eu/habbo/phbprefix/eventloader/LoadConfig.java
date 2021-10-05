package com.eu.habbo.phbprefix.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbprefix.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadConfig() {
        try {
            Emulator.getConfig().register("phbprefix.textcolor.enabled", "1");
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage());
        }
    }
}
