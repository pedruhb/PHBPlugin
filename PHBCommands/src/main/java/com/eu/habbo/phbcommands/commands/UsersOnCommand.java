package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;

public class UsersOnCommand extends Command {
    public UsersOnCommand() {
        super("cmd_userson", Emulator.getTexts().getValue("commands.cmd_userson.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        StringBuilder message = new StringBuilder(Emulator.getTexts().getValue("commands.text.cmd_userson")).append("\r");

        for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {

            if(habbo.getHabboInfo().getCurrentRoom() != null)
                message.append(habbo.getHabboInfo().getUsername()+" "+Emulator.getTexts().getValue("commands.text.cmd_userson.onroom")+" "+habbo.getHabboInfo().getCurrentRoom().getName()+ " ("+habbo.getHabboInfo().getCurrentRoom().getId()+")").append("\r");
            else
                message.append(habbo.getHabboInfo().getUsername()+" "+Emulator.getTexts().getValue("commands.text.cmd_userson.onhotelview")).append("\r");

        }

        gameClient.getHabbo().alert(new String[]{message.toString()});
        return true;
    }
}
