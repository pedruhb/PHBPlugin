package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewFakesCommand extends Command
{
    public ViewFakesCommand() {
        super("cmd_viewfakes", Emulator.getTexts().getValue("commands.cmd_viewfakes.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        StringBuilder message = new StringBuilder(Emulator.getTexts().getValue("commands.text.cmd_viewfakes"));

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT DISTINCT ip_current AS ip, (SELECT COUNT(id) FROM users WHERE ip_current = ip AND online = '1') AS contas_fakes, (SELECT GROUP_concat(username) FROM users WHERE ip_current = ip AND online = '1') AS contas FROM users WHERE online = '1';")) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    if(set.getInt("contas_fakes") > 1)
                        message.append(set.getString("ip")+" - "+set.getString("contas").replace(",", ", ")+".").append("\r");
                }
            }
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        gameClient.getHabbo().alert(new String[]{message.toString()});

        return true;
    }
}

