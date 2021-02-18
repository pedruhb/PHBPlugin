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
            gameClient.getHabbo().whisper("Você deve digitar :cortexto cor");
            gameClient.getHabbo().whisper("Escolha entre as cores: preto, verde, vermelho, azul, ciano ou roxo.");
        } else {
            String Cor = strings[1].toLowerCase();
            String CorCodigo = "";
            if (Cor.equals("preto") || Cor.equals("off") || Cor.equals("black")) {
                CorCodigo = "black";
            } else if (Cor.equals("verde") || Cor.equals("green")) {
                CorCodigo = "green";
            } else if (Cor.equals("vermelho") || Cor.equals("red")) {
                CorCodigo = "red";
            } else if (Cor.equals("azul") || Cor.equals("blue")) {
                CorCodigo = "blue";
            } else if (Cor.equals("ciano") || Cor.equals("cyan")) {
                CorCodigo = "cyan";
            } else if (Cor.equals("roxo") || Cor.equals("purple")) {
                CorCodigo = "purple";
            } else {
                gameClient.getHabbo().whisper("Escolha entre as cores: preto, verde, vermelho, azul, ciano ou roxo.");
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
                gameClient.getHabbo().whisper("Cor alterada!");
                result = true;
            }
        }

        return result;
    }
}

