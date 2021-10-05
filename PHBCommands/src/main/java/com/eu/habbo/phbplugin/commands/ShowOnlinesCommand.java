package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.Main;

public class ShowOnlinesCommand extends Command {
    public ShowOnlinesCommand(String permission, String[] keys) {
        super(permission, keys);
    }
    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        String s = Emulator.getTexts().getValue("commands.text.cmd_onlines")
                .replace("%users%", String.valueOf(Emulator.getGameEnvironment().getHabboManager().getOnlineCount()));

        gameClient.getHabbo().whisper(s);
        return true;

    }
}