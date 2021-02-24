package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.achievements.AchievementManager;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomUnitEffect;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboBadge;
import com.eu.habbo.habbohotel.users.inventory.BadgesComponent;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertKeys;
import com.eu.habbo.messages.outgoing.inventory.InventoryBadgesComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryItemsComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
import com.eu.habbo.messages.outgoing.users.UserBadgesComposer;
import com.eu.habbo.plugin.events.users.UserKickEvent;
import gnu.trove.map.hash.THashMap;
import gnu.trove.map.hash.TIntObjectHashMap;

import java.sql.*;
import java.util.ArrayList;
import java.util.Map;

public class PremiarCommand extends Command {
    public PremiarCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        if (strings.length < 2)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_premiar.lenghterror"));
            return false;
        }
        Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
        if (habbo == null)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_premiar.userinvalido"));
            return false;
        }
        if (habbo.getHabboInfo().getId() == gameClient.getHabbo().getHabboInfo().getId())
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_premiar.autopremio"));
            return false;
        }
        if (habbo != gameClient.getHabbo())
        {
            /// Declaração de variáveis
            Integer userid = habbo.getHabboInfo().getId();
            Integer creditos = 0;
            Integer duckets = 0;
            Integer diamantes = 0;
            Integer gotw = 0;
            String prefixoemblema = Emulator.getConfig().getValue("commands.cmd_premiar.badge.prefix");
            Integer rank = habbo.getHabboInfo().getRank().getId();
            //Integer game_level = 0;

            /// Pega o nível do usuário
            Integer game_level = Integer.valueOf(habbo.getHabboStats().cache.get("game_level").toString());
            /*try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT game_level FROM users WHERE id = ?")) {
                statement.setInt(1, userid);
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        game_level = set.getInt("game_level");
                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }*/

            /// Pega a quantidade de moedas que o usuário irá receber
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT premiar_moedas,premiar_duckets,premiar_diamantes,premiar_gotw FROM permissions WHERE id = ?")) {
                statement.setInt(1, rank);
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        creditos = set.getInt("premiar_moedas");
                        duckets = set.getInt("premiar_duckets");
                        diamantes = set.getInt("premiar_diamantes");
                        gotw = set.getInt("premiar_gotw");
                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }

            /// Dá emblema para usuário
            String NovoEmblema = prefixoemblema + (game_level + 1);
            if((game_level+1) <= Integer.parseInt(Emulator.getConfig().getValue("commands.cmd_premiar.badge.max"))) {

                /// Remove emblema antigo do usuário
                if(Integer.parseInt(Emulator.getConfig().getValue("commands.cmd_premiar.remove.old.badge")) == 1){
                    if(habbo.getInventory().getBadgesComponent().hasBadge(prefixoemblema+game_level)){
                        BadgesComponent.deleteBadge(habbo.getHabboInfo().getUsername(), prefixoemblema+game_level);
                    }
                }

                habbo.addBadge(NovoEmblema);
            }

            /// Dá moedas para o usuário
            habbo.giveCredits(creditos); /// Créditos
            habbo.givePoints(Integer.parseInt(Emulator.getConfig().getValue("commands.cmd_premiar.seasonal.id")),gotw); /// Gotw
            habbo.givePoints(5, diamantes); /// Diamantes
            habbo.givePoints(0,duckets); // Duckets

            /// Adiciona um ponto na conta do usuário
            habbo.getHabboStats().cache.put("game_level", game_level+1);
            habbo.getHabboStats().cache.put("game_total_level", Integer.valueOf(habbo.getHabboStats().cache.get("game_total_level").toString())+1);

            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET game_level = game_level+1,game_total_level = game_total_level+1 WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, userid);
                pstmt.execute();
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }


            /// Manda susurro com informações
            //gameClient.getHabbo().whisper(habbo.getHabboInfo().getUsername()+" ganhou o emblema "+NovoEmblema+", "+creditos+" créditos, "+duckets+" duckets, "+diamantes+" diamantes e "+gotw+" gotw.");

            /// Alerta o usuário
            //habbo.getClient().getHabbo().alert("Parabéns, você  ganhou o emblema "+NovoEmblema+", "+creditos+" créditos, "+duckets+" duckets, "+diamantes+" diamantes e "+gotw+" gotw.");

            /// Kika usuário
            if(rank < 10) {
                UserKickEvent event = new UserKickEvent(gameClient.getHabbo(), habbo);
                Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
                room.kickHabbo(habbo, true);
                AchievementManager.progressAchievement(gameClient.getHabbo(), Emulator.getGameEnvironment().getAchievementManager().getAchievement("SelfModKickSeen"));
            }

            /// Envia mensagem bubble
            THashMap<String, String> keys = new THashMap<>();
            keys.put("display", "BUBBLE");
            keys.put("image", "${image.library.url}notifications/fig/"+habbo.getHabboInfo().getLook()+".png");
            keys.put("message", Emulator.getTexts().getValue("commands.text.cmd_premiar.bubble").replace("%username%", habbo.getHabboInfo().getUsername()));
            Emulator.getGameServer().getGameClientManager().sendBroadcastResponse(new BubbleAlertComposer(BubbleAlertKeys.RECEIVED_BADGE.key, keys));

        }

        return true;
    }
}

