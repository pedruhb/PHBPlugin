package com.eu.habbo.phbprefix.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class TextColorCommand extends Command {
    public TextColorCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        boolean result = false;
        boolean finished = false;
        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_textcolor.erro"));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_textcolor.example"));
        } else {
            String Cor = strings[1];
            String CorCodigo = "";
            if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.black")) || Cor.equalsIgnoreCase("off") || Cor.equalsIgnoreCase("black")) {
                CorCodigo = "black";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.green")) || Cor.equals("green")) {
                CorCodigo = "green";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.red")) || Cor.equals("red")) {
                CorCodigo = "red";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.blue")) || Cor.equals("blue")) {
                CorCodigo = "blue";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.cyan")) || Cor.equals("cyan")) {
                CorCodigo = "cyan";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generic.purple")) || Cor.equals("purple")) {
                CorCodigo = "purple";
            } else {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_textcolor.example"));
                finished = true;
            }
            if (!finished) {
                gameClient.getHabbo().getHabboStats().cache.put("text_color", CorCodigo);/// Altera na DB
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET text_color = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
                    pstmt.setString(1, CorCodigo);
                    pstmt.setInt(2, gameClient.getHabbo().getHabboInfo().getId());
                    pstmt.execute();
                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_textcolor.ok"));
                result = true;
            }
        }

        return result;
    }
}

