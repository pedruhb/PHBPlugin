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
    public static String credits = "Arcturus Morningstar é um projeto de código aberto baseado no Arcturus por TheGeneral \n" +
            "As seguintes pessoas contribuíram para este emulador:\n" +
            " TheGeneral\n Beny\n Alejandro\n Capheus\n Skeletor\n Harmonic\n Mike\n Remco\n zGrav \n Quadral \n Harmony\n Swirny\n ArpyAge\n Mikkel\n Rodolfo\n Rasmus\n Kitt Mustang\n Snaiker\n nttzx\n necmi\n Dome\n Jose Flores\n Cam\n Oliver\n Narzo\n Tenshie\n MartenM\n Ridge\n SenpaiDipper";
    @Override
    public boolean handle(GameClient gameClient, String[] params) {

        Emulator.getRuntime().gc();

        int seconds = Emulator.getIntUnixTimestamp() - Emulator.getTimeStarted();
        int day = (int) TimeUnit.SECONDS.toDays(seconds);
        long hours = TimeUnit.SECONDS.toHours(seconds) - (day * 24);
        long minute = TimeUnit.SECONDS.toMinutes(seconds) - (TimeUnit.SECONDS.toHours(seconds) * 60);
        long second = TimeUnit.SECONDS.toSeconds(seconds) - (TimeUnit.SECONDS.toMinutes(seconds) * 60);

        String message = "<b>Arcturus Morningstar + PHBPlugin "+PHBPlugin.INSTANCE.PHBPluginVersion+"</b>\r\n";

        if (Emulator.getConfig().getBoolean("info.shown", true)) {
            message += "<b>Estatísticas do hotel</b>\r" +
                    "- Usuários online: " + Emulator.getGameEnvironment().getHabboManager().getOnlineCount() + "\r" +
                    "- Quartos ativos: " + Emulator.getGameEnvironment().getRoomManager().getActiveRooms().size() + "\r" +
                    "- Pico de usuários: " + PHBPlugin.INSTANCE.Last_UsersPeak + "\r" +
                    "- Pico de quartos ativos: " + PHBPlugin.INSTANCE.Last_RoomsPeak + "\r" +
                    "- Loja:  " + Emulator.getGameEnvironment().getCatalogManager().catalogPages.size() + " páginas com " + CatalogManager.catalogItemAmount + " items. \r" +
                    "- Mobis: " + Emulator.getGameEnvironment().getItemManager().getItems().size() + " definições de items" + "\r" +
                    "\n" +
                    "<b>Estatísticas do servidor</b>\r" +
                    "- Uptime: " + day + (day > 1 ? " dias, " : " dia, ") + hours + (hours > 1 ? " horas, " : " hora, ") + minute + (minute > 1 ? " minutos, " : " minuto, ") + second + (second > 1 ? " segundos!" : " segundo!") + "\r" +
                    "- Uso de RAM: " + (Emulator.getRuntime().totalMemory() - Emulator.getRuntime().freeMemory()) / (1024 * 1024) + "/" + (Emulator.getRuntime().freeMemory()) / (1024 * 1024) + "MB\r" +
                    "- Núcleos do processador: " + Emulator.getRuntime().availableProcessors() + "\r" +
                    "- Memória total: " + Emulator.getRuntime().maxMemory() / (1024 * 1024) + "MB" + "\r\n";
        }

        message += "\r" +

                "<b>Obrigado por usar Arcturus. Relate problemas no fórum http://arcturus.wf \r\r" +
                "    - O General \n"+
                "    - PedroHB#9569 (+5521998149241)\n" +
                "    - Use :phbplugin para mais informações do plugin.";
        gameClient.getHabbo().alert(message);
        gameClient.sendResponse(new MessagesForYouComposer(Collections.singletonList(credits)));
        return true;
    }
}
