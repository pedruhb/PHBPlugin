package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.google.gson.JsonObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DisableSexCommand extends Command
{
    public DisableSexCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        String eventAlert = gameClient.getHabbo().getHabboStats().cache.get("sex_enabled").toString();

        if(eventAlert.equals("false") || eventAlert.contains("false")) {
            gameClient.getHabbo().getHabboStats().cache.put("sex_enabled", "true");
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_disablesex_enabled"));
        }
        else {
            gameClient.getHabbo().getHabboStats().cache.put("sex_enabled", "false");
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_disablesex_disabled"));
        }

        /// Altera na DB
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET sex_enabled = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, gameClient.getHabbo().getHabboStats().cache.get("sex_enabled").toString());
            pstmt.setInt(2, gameClient.getHabbo().getHabboInfo().getId());
            pstmt.execute();
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        return true;
    }
}

