package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.*;

public class ViewFakesCommand extends Command
{
    public ViewFakesCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {
    String mensagem_alert = Emulator.getTexts().getValue("commands.text.cmd_viewfakes")+"\n\n";
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT DISTINCT ip_current AS ip, (SELECT COUNT(id) FROM users WHERE ip_current = ip AND online = '1') AS contas_fakes, (SELECT GROUP_concat(username) FROM users WHERE ip_current = ip AND online = '1') AS contas FROM users WHERE online = '1';")) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    if(set.getInt("contas_fakes") > 1)
                        mensagem_alert += set.getString("ip")+" -- "+set.getString("contas").replace(",", ", ")+"\n";
                }
            }
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }
        gameClient.getHabbo().alert(mensagem_alert);

        return true;
    }
}

