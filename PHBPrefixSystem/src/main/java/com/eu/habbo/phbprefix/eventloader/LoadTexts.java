package com.eu.habbo.phbprefix.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbprefix.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadTexts {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadTexts() {
        try {
            LOGGER.info("[PHBPrefixSystem] - Loading texts...");

            Emulator.getTexts().register("phbplugin.generic.black", "black");
            Emulator.getTexts().register("phbplugin.generic.green", "green");
            Emulator.getTexts().register("phbplugin.generic.red", "red");
            Emulator.getTexts().register("phbplugin.generic.yellow", "yellow");
            Emulator.getTexts().register("phbplugin.generic.blue", "blue");
            Emulator.getTexts().register("phbplugin.generic.cyan", "cyan");
            Emulator.getTexts().register("phbplugin.generic.brown", "brown");
            Emulator.getTexts().register("phbplugin.generic.purple", "purple");
            Emulator.getTexts().register("phbplugin.generic.rainbow", "rainbow");
            Emulator.getTexts().register("phbplugin.generic.random", "random");

            Emulator.getTexts().register("commands.text.cmd_namecolor.success", "Color changed!");
            Emulator.getTexts().register("commands.cmd_namecolor.keys", "nomecor;cornome;namecolor");
            Emulator.getTexts().register("commands.description.cmd_namecolor", ":namecolor [color]");
            Emulator.getTexts().register("commands.text.cmd_namecolor.example", "You must type :name color");
            Emulator.getTexts().register("commands.text.cmd_namecolor.color", "Choose from colors: black, green, red, yellow, blue, brown or purple, rainbow or random. You can also see more colors in the store.");

            Emulator.getTexts().register("commands.text.cmd_prefixcolor.success", "Color changed!");
            Emulator.getTexts().register("commands.cmd_prefixcolor.keys", "corprefixo;prefixocor;colorprefix;prefixcolor");
            Emulator.getTexts().register("commands.description.cmd_prefixcolor", ":prefixcolor [color]");
            Emulator.getTexts().register("commands.text.cmd_prefixcolor.example", "You must type :prefixcolor color");
            Emulator.getTexts().register("commands.text.cmd_prefixcolor.color", "Choose from colors: black, green, red, yellow, blue, brown or purple, rainbow or random. You can also see more colors in the store.");

            Emulator.getTexts().register("commands.text.cmd_prefix.params", "You must put the prefix you want.");
            Emulator.getTexts().register("commands.text.cmd_prefix.length", "Your prefix cannot be longer than 11 characters.");
            Emulator.getTexts().register("commands.text.cmd_prefix.adminprefix", "You cannot use an administrative prefix.");
            Emulator.getTexts().register("commands.text.cmd_prefix.ok", "Your prefix has been changed!");
            Emulator.getTexts().register("commands.cmd_prefix.keys", "prefix;setprefix;prefixo;tag");

            Emulator.getTexts().register("commands.cmd_textcolor.keys", "cortexto;textocor;saycolor;textcolor;speechcolor");
            Emulator.getTexts().register("commands.description.cmd_textcolor", ":textcolor - changes the color of your speech.");
            Emulator.getTexts().register("commands.text.cmd_textcolor.erro", "You must type :text [color]");
            Emulator.getTexts().register("commands.text.cmd_textcolor.example", "Choose from colors: black, green, red, blue, cyan or purple.");
            Emulator.getTexts().register("commands.text.cmd_textcolor.ok", "Color changed!");

            Emulator.getConfig().register("phbprefix.textcolor.enabled", "1");

            Emulator.getTexts().register("commands.description.cmd_prefix", ":prefix [prefix] - Set Prefix");
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
