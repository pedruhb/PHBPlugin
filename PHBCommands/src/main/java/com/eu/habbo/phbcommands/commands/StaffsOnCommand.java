package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;

public class StaffsOnCommand extends Command {
    public StaffsOnCommand() {
        super("cmd_staffson", Emulator.getTexts().getValue("commands.cmd_staffson.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        StringBuilder message = new StringBuilder(Emulator.getTexts().getValue("commands.text.cmd_staffson")).append("\r");

        for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
            Integer rankuser = habbo.getHabboInfo().getRank().getId();
            if (rankuser >= Emulator.getConfig().getInt("commands.staffons.minrank")) {
                message.append(habbo.getHabboInfo().getUsername()+" - "+habbo.getHabboInfo().getRank().getName()+" ("+habbo.getHabboInfo().getRank().getId()+")").append("\r");

            }
        }

        gameClient.getHabbo().alert(new String[]{message.toString()});
        return true;
    }
}
