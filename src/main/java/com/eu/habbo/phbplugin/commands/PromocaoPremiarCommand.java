package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertKeys;
import gnu.trove.map.hash.THashMap;

import java.sql.*;
import java.util.Map;

public class PromocaoPremiarCommand extends Command {
    public PromocaoPremiarCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {
        if (strings.length < 2)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_pontopromo.params"));
            return false;
        }

        Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);

        /// Se o habbo estiver offline, puxa da db.
        if(habbo == null) {
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE username = ? LIMIT 1")) {
                statement.setString(1, strings[1]);
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        habbo = new Habbo(set);
                    }
                }
            } catch (SQLException e) {
                System.out.println("Caught SQL exception: "+e);
            }
        }
        if (habbo == null)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_pontopromo.usererror"));
            return false;
        }
        if (habbo.getHabboInfo().getId() == gameClient.getHabbo().getHabboInfo().getId())
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_pontopromo.autopremio"));
            return false;
        }
        if (habbo != gameClient.getHabbo())
        {
            /// Declaração de variáveis
            Integer conquistas = 0;

            /// Pega a quantidade de conquistas que o usuário irá receber
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT promo_conquistas FROM permissions WHERE id = ?")) {
                statement.setInt(1, habbo.getHabboInfo().getRank().getId());
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        conquistas = set.getInt("promo_conquistas");
                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }

            /// Dá conquista para o usuário
            habbo.getHabboStats().addAchievementScore(conquistas);

            /// Adiciona um ponto de promoção na conta do usuário.
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET promo_level = promo_level+1 WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, habbo.getHabboInfo().getId());
                pstmt.execute();
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }

            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_pontopromo.whisper").replace("%username%", habbo.getHabboInfo().getUsername()));

            /// Envia mensagem bubble
            THashMap<String, String> keys = new THashMap<>();
            keys.put("display", "BUBBLE");
            keys.put("image", "${image.library.url}notifications/fig/"+habbo.getHabboInfo().getLook()+".png");
            keys.put("message", Emulator.getTexts().getValue("commands.texts.cmd_pontopromo.bubble").replace("%username%", habbo.getHabboInfo().getUsername()));
            final ServerMessage bubble = new BubbleAlertComposer("bubblelogin", (THashMap)keys).compose();

            for (Map.Entry<Integer, Habbo> set : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
                Habbo habbo2 = set.getValue();
                if(habbo2.getHabboStats().cache.get("habboair") == "true"){
                    habbo2.whisper(Emulator.getTexts().getValue("commands.text.cmd_premiar.bubble").replace("%username%", habbo.getHabboInfo().getUsername()));
                } else {
                    habbo2.getClient().sendResponse(bubble);
                }
            }

        }

        return true;
    }
}

