package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Locale;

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
            gameClient.getHabbo().whisper("Você deve digitar :corprefixo cor");
            gameClient.getHabbo().whisper("Escolha entre as cores: preto, verde, vermelho, amarelo, azul, marrom ou roxo, rainbow ou aleatorio. Você também pode ver mais cores na loja.");
            return false;
        }

       String Cor = strings[1].toLowerCase();
        String CorCodigo = "";

        if(Cor.equals("preto")){
            CorCodigo = "off";
        } else if(Cor.equals("verde")){
            CorCodigo = "#00FF00";
        } else if(Cor.equals("vermelho")){
            CorCodigo = "#FF0000";
        } else if(Cor.equals("amarelo")){
            CorCodigo = "#FFFF01";
        } else if(Cor.equals("azul")){
            CorCodigo = "#0000FF";
        } else if(Cor.equals("marrom")){
            CorCodigo = "#742F25";
        } else if(Cor.equals("roxo")){
            CorCodigo = "#D300FF";
        } else if(Cor.equals("rainbow")){
            CorCodigo = "rainbow";
        } else if(Cor.equals("aleatorio")){
            CorCodigo = "aleatorio";
        } else {
            gameClient.getHabbo().whisper("Escolha entre as cores: preto, verde, vermelho, amarelo, azul, marrom ou roxo, rainbow ou aleatorio.");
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

        gameClient.getHabbo().whisper("Cor alterada!");

        return true;
    }
}

