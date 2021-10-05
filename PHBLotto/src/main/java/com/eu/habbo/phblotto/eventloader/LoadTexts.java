package com.eu.habbo.phblotto.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phblotto.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadTexts {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadTexts() {
        try {
            Emulator.getTexts().register("commands.cmd_buylotto.keys", "loteriacomprar;buyticket;buylotto");
            Emulator.getTexts().register("commands.description.cmd_buylotto", ":buylotto - Buy a lotto ticket");
            Emulator.getTexts().register("commands.text.cmd_buylotto.errorcredits", "You don't have diamonds needed to buy a ticket, the lottery costs %value% diamonds!");
            Emulator.getTexts().register("commands.text.cmd_buylotto.buyed", "Ticket purchased, good luck!");
            Emulator.getTexts().register("commands.text.cmd_buylotto.error", "You have already purchased a lottery ticket!");

            Emulator.getTexts().register("commands.cmd_lotto.keys", "lotto;loteria");
            Emulator.getTexts().register("commands.description.cmd_lotto", ":lotto list/award/count");
            Emulator.getTexts().register("commands.text.cmd_lotto.error", "Use :lottery count, list or award");
            Emulator.getTexts().register("commands.text.cmd_lotto.total", "There are a total of %total% tickets sold.");
            Emulator.getTexts().register("commands.text.cmd_lotto.error_search_user", "The user who won was not found, maybe he is offline... (User id: %ïd%)");
            Emulator.getTexts().register("commands.text.cmd_lotto.bubble", "%username% won the lottery.");
            Emulator.getTexts().register("commands.text.cmd_lotto.list", "List of users participating in the lottery:<br>");

        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}