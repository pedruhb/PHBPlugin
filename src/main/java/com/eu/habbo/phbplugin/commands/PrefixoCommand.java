package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomUnitEffect;
import com.eu.habbo.habbohotel.users.Habbo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class PrefixoCommand extends Command
{
    public PrefixoCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixo.lengtherror"));
            return false;
        }

       String Prefixo = strings[1].replaceAll("(<.*?>)|(&.*?;)|([ ]{2,})", "");

        if(Prefixo.length() > 11) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixo.maxlengtherror"));
            return false;
        }

        if(gameClient.getHabbo().getHabboInfo().getRank().getId() < 10)
            if(Prefixo.equals("ADM") || Prefixo.equals("MOD") || Prefixo.equals("EMB") || Prefixo.equals("CEO") || Prefixo.equals("GER") || Prefixo.equals("DEV")) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixo.adminprefix"));
            return false;
        }

        gameClient.getHabbo().getHabboStats().cache.put("prefixo", Prefixo);

        /// Altera na DB
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET prefixo = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, Prefixo);
            pstmt.setInt(2, gameClient.getHabbo().getHabboInfo().getId());
            pstmt.execute();
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixo.ok"));

        return true;
    }
}

