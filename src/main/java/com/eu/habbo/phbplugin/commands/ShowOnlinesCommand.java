package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.PHBPlugin;

public class ShowOnlinesCommand extends Command {
    public ShowOnlinesCommand(String permission, String[] keys) {
        super(permission, keys);
    }
    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_onlines").replace("%users%", Emulator.getGameEnvironment().getHabboManager().getOnlineCount()+"").replace("%pico%", PHBPlugin.INSTANCE.MaxUsersOn +""));
            return true;
    }
}