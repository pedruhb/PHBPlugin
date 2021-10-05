package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

public class ShowOnlinesCommand extends Command {

    public ShowOnlinesCommand() {
        super("cmd_online", Emulator.getTexts().getValue("commands.cmd_online.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_online")
                .replace("%users%", String.valueOf(Emulator.getGameEnvironment().getHabboManager().getOnlineCount())));
        return true;
    }
}