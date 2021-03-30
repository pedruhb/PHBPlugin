package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.PHBPlugin;
public class PHBPluginCommand extends Command {
    public PHBPluginCommand() {
        super(null, new String[]{"phbplugin", "phb"});
    }
     @Override
    public boolean handle(GameClient gameClient, String[] params) {
        String message = "<b>PHBPlugin "+PHBPlugin.INSTANCE.PHBPluginVersion+"</b>\r\n";
        message += "\r" +
                "<b>Obrigado por usar o PHBPlugin. \r\r" +
                "    - WhatsApp:  +55 21 99814-9241" + "\r" +
                "    - Email:  pedrohenriquebottoni@gmail.com" + "\r" +
                "    - Discord:  PedroHB#9569" + "\r" +
                "\r" +
                "    - Mais informações:  https://github.com/pedruhb/plugin";
        gameClient.getHabbo().alert(message);
        return true;
    }
}