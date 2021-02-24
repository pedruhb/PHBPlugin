package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.websockets.outgoing.common.VideoComposer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class StaffsOnCommand extends Command {
    public StaffsOnCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        StringBuilder message = new StringBuilder(Emulator.getTexts().getValue("commands.text.cmd_staffson")).append("\r");

        for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
            Integer rankuser = habbo.getHabboInfo().getRank().getId();
            if (rankuser >= Emulator.getConfig().getInt("phbplugin.commands.staffons.minrank")) {
                message.append(habbo.getHabboInfo().getUsername()+" - "+habbo.getHabboInfo().getRank().getName()+" ("+habbo.getHabboInfo().getRank().getId()+")").append("\r");

            }
        }

        gameClient.getHabbo().alert(new String[]{message.toString()});
        return true;
    }
}
