package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.*;

public class LoteriaComprarCommand extends Command
{
    public LoteriaComprarCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        Integer valorloteria = Integer.valueOf(Emulator.getConfig().getValue("commands.option.loteria_valor_diamantes")); // valor em diamantes

        /// Verifica se usuário já comprou um bilhete
        Integer total = 1;
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) as total FROM users_loteria WHERE user_id = ?")) {
            statement.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
            try (ResultSet set = statement.executeQuery()) {
                if (set.next()) {
                    total = set.getInt("total");
                }
            }
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }
        Integer meusdiamantes = gameClient.getHabbo().getHabboInfo().getCurrencies().get(5);

    if(meusdiamantes < valorloteria){
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteriacomprar.errorcredits").replace("%valor%", String.valueOf(valorloteria)));
            return true;
    } else if(total == 0){
        gameClient.getHabbo().givePoints(5, -valorloteria); /// tira os pontos do user
        /// Adiciona na DB
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `users_loteria` (`user_id`, `timestamp`) VALUES (?, ?);", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
            pstmt.setInt(2, Emulator.getIntUnixTimestamp());
            pstmt.execute();
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteriacomprar.buyed"));
    } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteriacomprar.error"));
        }
        
        return true;
    }
}

