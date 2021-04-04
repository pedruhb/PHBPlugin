package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.utils.RoomCacheManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RoomCooldownCommand extends Command
{
    public RoomCooldownCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {
        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_roomcooldown.error"));
            return true;
        }

        Integer tempo = Integer.valueOf(strings[1]);

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("UPDATE rooms SET phbplugin_cooldown = ? WHERE id = ?")) {
            statement.setInt(1, tempo);
            statement.setInt(2, gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId());
            statement.execute();
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_roomcooldown.sucesso").replace("%cooldown%", tempo.toString()));
            RoomCacheManager.getInstance().put(String.valueOf(gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId()), tempo.toString());
            return true;

        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        return true;
    }
}