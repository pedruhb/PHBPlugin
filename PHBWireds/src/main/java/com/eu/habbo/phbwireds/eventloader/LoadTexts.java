package com.eu.habbo.phbwireds.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbwireds.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadTexts {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadTexts() {
        try {

            Emulator.getTexts().register("wired.effect.sendusertoroom.roomerror", "The room reported in wired does not exist!");
            Emulator.getTexts().register("wired.effect.userfreeze.frozen", "You've been frozen by a Wired!");
            Emulator.getTexts().register("wired.effect.userfreeze.unfrozen", "You were unfrozen by a Wired!");
            Emulator.getTexts().register("wired.effect.closedices.text", "You have closed %count% dices.");
            Emulator.getTexts().register("phbplugin.wired.givefurnione.error", "You already won this award.");
            Emulator.getTexts().register("phbplugin.wireds.giveachievement.success", "A Wired gave you %value% achievement points.");
            Emulator.getTexts().register("phbplugin.wireds.givebadge.error", "A wired one tried to give you an emblem, but you already have it.");
            Emulator.getTexts().register("phbplugin.wireds.givebadge.success", "A wired gave you a badge!");
            Emulator.getTexts().register("phbplugin.wireds.givefurni.error", "Item %itemid% does not exist!");
            Emulator.getTexts().register("phbplugin.wireds.givefurni.success", "A wired gave you a mobi!");
            Emulator.getTexts().register("phbplugin.wireds.givecredits.success", "A wired gave you %value% credits!");
            Emulator.getTexts().register("phbplugin.wireds.giveduckets.success", "A wired gave you %value% duckets!");
            Emulator.getTexts().register("phbplugin.wireds.givediamonds.success", "A wired gave you %value% diamonds!");
            Emulator.getTexts().register("phbplugin.wireds.givepoints.success", "A wired gave you %value% points!");
            Emulator.getTexts().register("phbplugin.wired.givediamonds.onetime.error", "You have already received your diamond!");
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
