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
import java.util.Locale;

public class DisableEventAlertCommand extends Command
{
    public DisableEventAlertCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        String eventAlert = gameClient.getHabbo().getHabboStats().cache.get("event_alert").toString();

        if(eventAlert.equals("false") || eventAlert.contains("false")) {
            gameClient.getHabbo().getHabboStats().cache.put("event_alert", "true");
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_eventosoff_enabled"));
        }
        else {
            gameClient.getHabbo().getHabboStats().cache.put("event_alert", "false");
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_eventosoff_disabled"));
        }

        /// Altera na DB
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET event_alert = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, gameClient.getHabbo().getHabboStats().cache.get("event_alert").toString());
            pstmt.setInt(2, gameClient.getHabbo().getHabboInfo().getId());
            pstmt.execute();
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        /*
        /// Envia json eventalert
        JsonObject CreateJson = new JsonObject();
        CreateJson.addProperty("tipo", "event_alert");
        CreateJson.addProperty("valor", gameClient.getHabbo().getHabboStats().cache.get("event_alert").toString());
        String json = CreateJson.toString();
        PHBPlugin.sendJsonForUser(json, gameClient.getHabbo().getHabboInfo().getId());
        */

        return true;
    }
}

