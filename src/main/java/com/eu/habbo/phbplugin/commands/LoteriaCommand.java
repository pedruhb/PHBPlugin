package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertKeys;
import gnu.trove.map.hash.THashMap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoteriaCommand extends Command
{
    public LoteriaCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteria.error"));
            return true;
        }

        String opcao = strings[1];

        if(opcao.contains(Emulator.getConfig().getValue("commands.option.cmd_loteria.contar"))) {
            Integer total = 0;
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) as total FROM users_loteria")) {
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        total = set.getInt("total");
                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteria.total").replace("%total%", String.valueOf(total)));
        } else if(opcao.contains(Emulator.getConfig().getValue("commands.option.cmd_loteria.premiar"))) {
            Integer vencedor_id = 0;
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT user_id FROM users_loteria ORDER BY rand() LIMIT 1")) {
                try (ResultSet set = statement.executeQuery()) {
                    while(set.next()) {
                        vencedor_id += set.getInt("user_id");
                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
            Habbo ganhador = Emulator.getGameEnvironment().getHabboManager().getHabbo(vencedor_id);

            if(ganhador == null){
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteria.error_search_user").replace("%id", String.valueOf(vencedor_id)));
                return true;
            }

            THashMap<String, String> keys = new THashMap<>();
            keys.put("display", "BUBBLE");
            keys.put("image", "${image.library.url}notifications/fig/" + ganhador.getHabboInfo().getLook() + ".png");
            keys.put("message", Emulator.getTexts().getValue("commands.text.cmd_loteria.bubble").replace("%username%", ganhador.getHabboInfo().getUsername()));
            Emulator.getGameServer().getGameClientManager().sendBroadcastResponse(new BubbleAlertComposer(BubbleAlertKeys.RECEIVED_BADGE.key, keys));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteria.bubble").replace("%username%", ganhador.getHabboInfo().getUsername()));

            /// Limpa tabela loteria
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection())
            {
                try (PreparedStatement statement = connection.prepareStatement("DELETE FROM users_loteria;"))
                {
                    statement.execute();
                    return true;
                }
            }
            catch (SQLException e)
            {
                Emulator.getLogging().logSQLException(e);
            }
        }
        else if(opcao.contains(Emulator.getConfig().getValue("commands.option.cmd_loteria.lista"))) {

            StringBuilder message = new StringBuilder(Emulator.getTexts().getValue("commands.text.cmd_loteria.list")).append("\r");

            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT user_id FROM users_loteria ORDER BY id DESC")) {
                try (ResultSet set = statement.executeQuery()) {
                    while (set.next()) {
                        message.append(Emulator.getGameEnvironment().getHabboManager().getHabboInfo(set.getInt("user_id")).getUsername()).append("\r");
                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
            gameClient.getHabbo().alert(new String[]{message.toString()});
        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteria.error"));
            return true;
        }

        return true;
    }
}

