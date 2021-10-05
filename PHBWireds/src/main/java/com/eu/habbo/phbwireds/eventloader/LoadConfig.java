package com.eu.habbo.phbwireds.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbwireds.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadConfig() {
        try {
            Emulator.getConfig().register("phbplugin.wireds.seasonal.id", "103");
            Emulator.getConfig().register("phbplugin.wired.showbubble.image_url", "${image.library.url}notifications/furni_placement_error.png");
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
