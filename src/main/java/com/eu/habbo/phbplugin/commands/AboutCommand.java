package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogManager;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.messages.outgoing.generic.alerts.MessagesForYouComposer;
import com.eu.habbo.phbplugin.PHBPlugin;

import java.util.Collections;
import java.util.concurrent.TimeUnit;


public class AboutCommand extends Command {
    public AboutCommand() {
        super(null, new String[]{"about", "info", "online", "server", "onlines"});
    }
    public static String credits = Emulator.getTexts().getValue("commands.text.cmd_about.credits.title")+" \n" +
            Emulator.getTexts().getValue("commands.text.cmd_about.credits.desc")+"\n" +
            " TheGeneral\n Beny\n Alejandro\n Capheus\n Skeletor\n Harmonic\n Mike\n Remco\n zGrav \n Quadral \n Harmony\n Swirny\n ArpyAge\n Mikkel\n Rodolfo\n Rasmus\n Kitt Mustang\n Snaiker\n nttzx\n necmi\n Dome\n Jose Flores\n Cam\n Oliver\n Narzo\n Tenshie\n MartenM\n Ridge\n SenpaiDipper";
    @Override
    public boolean handle(GameClient gameClient, String[] params) {

        Emulator.getRuntime().gc();

        int seconds = Emulator.getIntUnixTimestamp() - Emulator.getTimeStarted();
        int day = (int) TimeUnit.SECONDS.toDays(seconds);
        long hours = TimeUnit.SECONDS.toHours(seconds) - (day * 24);
        long minute = TimeUnit.SECONDS.toMinutes(seconds) - (TimeUnit.SECONDS.toHours(seconds) * 60);
        long second = TimeUnit.SECONDS.toSeconds(seconds) - (TimeUnit.SECONDS.toMinutes(seconds) * 60);

        String message = "<b>Arcturus Morningstar + PHBPlugin v"+PHBPlugin.INSTANCE.PHBPluginVersion+"</b>\r\n";

        if (Emulator.getConfig().getBoolean("info.shown", true)) {
            message += "<b>"+Emulator.getTexts().getValue("commands.text.cmd_about.estatisticashotel")+"</b>\r" +
                    "- "+Emulator.getTexts().getValue("commands.text.cmd_about.userson")+": " + Emulator.getGameEnvironment().getHabboManager().getOnlineCount() + "\r" +
                    "- "+Emulator.getTexts().getValue("commands.text.cmd_about.quartosativos")+": " + Emulator.getGameEnvironment().getRoomManager().getActiveRooms().size() + "\r" +
                    "- "+Emulator.getTexts().getValue("commands.text.cmd_about.pico")+": " + PHBPlugin.INSTANCE.UsersPeak + "\r" +
                    "- "+Emulator.getTexts().getValue("commands.text.cmd_about.loja")+":  " + Emulator.getTexts().getValue("commands.text.cmd_about.loja.info").replace("%pages%", String.valueOf(Emulator.getGameEnvironment().getCatalogManager().catalogPages.size())).replace("%items%", String.valueOf(CatalogManager.catalogItemAmount)) + "\r" +
                    "- "+Emulator.getTexts().getValue("commands.text.cmd_about.mobis")+": " + Emulator.getTexts().getValue("commands.text.cmd_about.mobis.info").replace("%items%", String.valueOf(Emulator.getGameEnvironment().getItemManager().getItems().size())) + "\r\n"

            ;
            if(gameClient.getHabbo().getHabboInfo().getRank().getId() >= Emulator.getConfig().getInt("phbplugin.about.serverinfo.minrank")) {
                message += "<b>"+Emulator.getTexts().getValue("commands.text.cmd_about.estatisticasservidor")+"</b>\r" +
                        "- "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime")+": " + day + (day > 1 ? " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.dia")+"s, " : " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.dia")+", ") + hours + (hours > 1 ? " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.hora")+"s, " : " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.hora")+", ") + minute + (minute > 1 ? " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.minuto")+"s, " : " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.minuto")+", ") + second + (second > 1 ? " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.segundo")+"s!" : " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.segundo")+"!") + "\r" +
                        "- "+Emulator.getTexts().getValue("commands.text.cmd_about.ram")+": " + (Emulator.getRuntime().totalMemory() - Emulator.getRuntime().freeMemory()) / (1024 * 1024) + "/" + (Emulator.getRuntime().freeMemory()) / (1024 * 1024) + "MB\r" +
                        "- "+Emulator.getTexts().getValue("commands.text.cmd_about.nucleos")+": " + Emulator.getRuntime().availableProcessors() + "\r" +
                        "- "+Emulator.getTexts().getValue("commands.text.cmd_about.memoria")+": " + Emulator.getRuntime().maxMemory() / (1024 * 1024) + "MB" + "\r\n";
            }

        }

        message += "\r" +

                "<b>"+Emulator.getTexts().getValue("commands.text.cmd_about.obrigado")+"\r\r" +
                "    - O General \n"+
                "    - PedroHB#9569 (+5521998149241)\n" +
                "    - "+Emulator.getTexts().getValue("commands.text.cmd_about.phbplugin.info");
        gameClient.getHabbo().alert(message);
        gameClient.sendResponse(new MessagesForYouComposer(Collections.singletonList(credits)));
        return true;
    }
}
