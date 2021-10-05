package com.eu.habbo.phbprefix.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class PrefixColorCommand extends Command {
    public PrefixColorCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixcolor.example"));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixcolor.color"));
            return false;
        }

        String Cor = strings[1];
        String CorCodigo = "";

        if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.black"))) {
            CorCodigo = "off";
        } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.green"))) {
            CorCodigo = "#00FF00";
        } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.red"))) {
            CorCodigo = "#FF0000";
        } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.yellow"))) {
            CorCodigo = "#FFFF01";
        } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.blue"))) {
            CorCodigo = "#0000FF";
        } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.brown"))) {
            CorCodigo = "#742F25";
        } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.purple"))) {
            CorCodigo = "#D300FF";
        } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.rainbow"))) {
            CorCodigo = "rainbow";
        } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.random"))) {
            CorCodigo = "random";
        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixcolor.color"));
            return false;
        }


        gameClient.getHabbo().getHabboStats().cache.put("prefix_color", CorCodigo);

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET prefix_color = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, CorCodigo);
            pstmt.setInt(2, gameClient.getHabbo().getHabboInfo().getId());
            pstmt.execute();
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixcolor.success"));

        return true;
    }
}

