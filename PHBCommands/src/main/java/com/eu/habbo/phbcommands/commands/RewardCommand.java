package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.achievements.AchievementManager;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.inventory.BadgesComponent;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.plugin.events.users.UserKickEvent;
import gnu.trove.map.hash.THashMap;

import java.sql.*;
import java.util.Map;

public class RewardCommand extends Command {
    public RewardCommand() {
        super("cmd_reward", Emulator.getTexts().getValue("commands.cmd_reward.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        if (strings.length < 2)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_reward.params"));
            return false;
        }
        Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
        if (habbo == null)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_reward.invalid"));
            return false;
        }
        if (habbo.getHabboInfo().getId() == gameClient.getHabbo().getHabboInfo().getId())
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_reward.self"));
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
            Integer conquistas = 0;
            String prefixoemblema = Emulator.getConfig().getValue("commands.cmd_reward.badge.prefix");
            Integer rank = habbo.getHabboInfo().getRank().getId();

            /// Pega o nível do usuário
            Integer game_level = Integer.valueOf(habbo.getHabboStats().cache.get("game_level").toString());

            /// Pega a quantidade de moedas que o usuário irá receber
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT premiar_moedas,premiar_duckets,premiar_diamantes,premiar_gotw,premiar_conquistas FROM permissions WHERE id = ?")) {
                statement.setInt(1, rank);
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        creditos = set.getInt("cmd_reward_credits");
                        duckets = set.getInt("cmd_reward_duckets");
                        diamantes = set.getInt("cmd_reward_diamonds");
                        gotw = set.getInt("cmd_reward_gotw");
                        conquistas = set.getInt("cmd_reward_achievement");
                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }

            /// Dá emblema para usuário
            String NovoEmblema = prefixoemblema + (game_level + 1);
            if((game_level+1) <= Integer.parseInt(Emulator.getConfig().getValue("commands.cmd_reward.badge.max"))) {

                /// Remove emblema antigo do usuário
                if(Integer.parseInt(Emulator.getConfig().getValue("commands.cmd_reward.remove.old.badge")) == 1){
                    if(habbo.getInventory().getBadgesComponent().hasBadge(prefixoemblema+game_level)){
                        BadgesComponent.deleteBadge(habbo.getHabboInfo().getUsername(), prefixoemblema+game_level);
                    }
                }

                habbo.addBadge(NovoEmblema);
            }

            /// Dá moedas para o usuário
            habbo.giveCredits(creditos); /// Créditos
            habbo.givePoints(Integer.parseInt(Emulator.getConfig().getValue("commands.cmd_reward.seasonal.id")), gotw); /// Gotw
            habbo.givePoints(5, diamantes); /// Diamantes
            habbo.givePoints(0,duckets); // Duckets

            habbo.getHabboStats().addAchievementScore(conquistas);

            habbo.getHabboStats().cache.put("game_level", game_level+1);
            habbo.getHabboStats().cache.put("game_total_level", Integer.valueOf(habbo.getHabboStats().cache.get("game_total_level").toString())+1);

            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET game_level = game_level+1,game_total_level = game_total_level+1 WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, userid);
                pstmt.execute();
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }

            if(rank < Emulator.getConfig().getInt("commands.cmd_reward.bypass.kick.rank")) {
                new UserKickEvent(gameClient.getHabbo(), habbo);
                Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
                room.kickHabbo(habbo, true);
                AchievementManager.progressAchievement(gameClient.getHabbo(), Emulator.getGameEnvironment().getAchievementManager().getAchievement("SelfModKickSeen"));
            }

            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_reward.success").replace("%username%", habbo.getHabboInfo().getUsername()));

            THashMap<String, String> keys = new THashMap<>();
            keys.put("display", "BUBBLE");
            keys.put("image", "${image.library.url}notifications/fig/"+habbo.getHabboInfo().getLook()+".png");
            keys.put("message", Emulator.getTexts().getValue("commands.text.cmd_reward.success").replace("%username%", habbo.getHabboInfo().getUsername()));
            final ServerMessage bubble = new BubbleAlertComposer("bubblelogin", (THashMap)keys).compose();

            /// need refactor
            for (Map.Entry<Integer, Habbo> set : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
                Habbo habbo2 = set.getValue();
                habbo2.getClient().sendResponse(bubble);
            }

        }

        return true;
    }
}

