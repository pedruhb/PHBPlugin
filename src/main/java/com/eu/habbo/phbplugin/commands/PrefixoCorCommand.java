package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class PrefixoCorCommand extends Command
{
    public PrefixoCorCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {
        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.cmd_prefixocor.example"));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.cmd_prefixocor.cores"));
            return false;
        }

        String Cor = strings[1];
        String CorCodigo = "";

        if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.preto"))){
            CorCodigo = "off";
        } else if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.verde"))){
            CorCodigo = "#00FF00";
        } else if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.vermelho"))){
            CorCodigo = "#FF0000";
        } else if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.amarelo"))){
            CorCodigo = "#FFFF01";
        } else if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.azul"))){
            CorCodigo = "#0000FF";
        } else if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.marrom"))){
            CorCodigo = "#742F25";
        } else if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.roxo"))){
            CorCodigo = "#D300FF";
        } else if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.rainbow"))){
            CorCodigo = "rainbow";
        } else if(Cor.equalsIgnoreCase(Emulator.getTexts().getValue("phbplugin.generico.aleatorio"))){
            CorCodigo = "aleatorio";
        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.cmd_prefixocor.cores"));
            return false;
        }


        gameClient.getHabbo().getHabboStats().cache.put("prefixo_cor", CorCodigo);

        /// Altera na DB
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET prefixo_cor = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, CorCodigo);
            pstmt.setInt(2, gameClient.getHabbo().getHabboInfo().getId());
            pstmt.execute();
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.cmd_prefixocor.sucesso"));

        return true;
    }
}

