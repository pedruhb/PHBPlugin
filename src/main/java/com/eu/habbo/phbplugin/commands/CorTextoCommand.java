package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class CorTextoCommand extends Command
{
    public CorTextoCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        boolean result = false;
        boolean finished = false;
        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_cortexto.erro"));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_cortexto.exemplos"));
        } else {
            String Cor = strings[1];
            String CorCodigo = "";
            if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.preto")) || Cor.equalsIgnoreCase("off") || Cor.equalsIgnoreCase("black")) {
                CorCodigo = "black";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.verde")) || Cor.equals("green")) {
                CorCodigo = "green";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.vermelho")) || Cor.equals("red")) {
                CorCodigo = "red";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.azul")) || Cor.equals("blue")) {
                CorCodigo = "blue";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.ciano")) || Cor.equals("cyan")) {
                CorCodigo = "cyan";
            } else if (Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.roxo")) || Cor.equals("purple")) {
                CorCodigo = "purple";
            } else {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_cortexto.cores"));
                finished = true;
            }
            if (!finished) {
                gameClient.getHabbo().getHabboStats().cache.put("texto_cor", CorCodigo);/// Altera na DB
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET texto_cor = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
                    pstmt.setString(1, CorCodigo);
                    pstmt.setInt(2, gameClient.getHabbo().getHabboInfo().getId());
                    pstmt.execute();
                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_cortexto.ok"));
                result = true;
            }
        }

        return result;
    }
}

