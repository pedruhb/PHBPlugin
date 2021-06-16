package com.eu.habbo.phbplugin.override_packets;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogItem;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboBadge;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.users.inventory.BadgesComponent;
import com.eu.habbo.messages.outgoing.inventory.InventoryBadgesComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
import com.eu.habbo.messages.outgoing.users.UserBadgesComposer;
import com.eu.habbo.messages.outgoing.users.UserDataComposer;
import com.eu.habbo.phbplugin.interactiontypes.*;
import com.eu.habbo.phbplugin.websockets.PHBWebSocket;
import com.eu.habbo.phbplugin.websockets.outgoing.common.CatalogWebsocketComposer;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.users.catalog.UserCatalogItemPurchasedEvent;
import gnu.trove.set.hash.THashSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.List;

public class HabboPurchasesCatalogItemEvent implements EventListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(HabboPurchasesCatalogItemEvent.class);

    @EventHandler
    public static void PurchasesItem(UserCatalogItemPurchasedEvent event) throws Exception
    {
        THashSet<HabboItem> itemsList = event.itemsList;
        CatalogItem items = event.catalogItem;
        List<String> badgesList = event.badges;

        for (Item s : event.catalogItem.getBaseItems()) {
            Item itembuy = Emulator.getGameEnvironment().getItemManager().getItem(s.getId());
            if (itembuy != null) {

                // Cor nome.
                if(itembuy.getInteractionType().getType() == InteractionCorNome.class){
                    event.habbo.getHabboStats().cache.put("nome_cor", "#"+itembuy.getName());
                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET nome_cor = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
                        pstmt.setString(1, "#"+itembuy.getName());
                        pstmt.setInt(2, event.habbo.getHabboInfo().getId());
                        pstmt.execute();
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                    event.habbo.whisper(Emulator.getTexts().getValue("catalogo.interacoes.textos.nomecor"));
                }

                // Cor prefixo.
                if(itembuy.getInteractionType().getType() == InteractionCorPrefixo.class){
                    event.habbo.getHabboStats().cache.put("prefixo_cor", "#"+itembuy.getName());
                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET prefixo_cor = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
                        pstmt.setString(1, "#"+itembuy.getName());
                        pstmt.setInt(2, event.habbo.getHabboInfo().getId());
                        pstmt.execute();
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                    event.habbo.whisper(Emulator.getTexts().getValue("catalogo.interacoes.textos.prefixo"));
                }

                // Websocket
                if(itembuy.getInteractionType().getType() == InteractionWebsocket.class){
                    PHBWebSocket.sendWSForUser(new CatalogWebsocketComposer(itembuy.getId(), itembuy.getName(), itembuy.getFullName(), itembuy.getCustomParams(), event.habbo.getHabboInfo().getId()), event.habbo);
                }

                // VIP Rank
                if(itembuy.getInteractionType().getType() == InteractionVipRank.class){

                    Integer rankId = Integer.valueOf(itembuy.getCustomParams().split(";")[0]);
                    Integer segundosDuracao = Integer.valueOf(itembuy.getCustomParams().split(";")[1]);
                    Integer desativarAutomaticamente = Integer.valueOf(itembuy.getCustomParams().split(";")[2]);
                    Integer timestamp_fim = Emulator.getIntUnixTimestamp()+segundosDuracao;
                    Integer timestamp_inicio = Emulator.getIntUnixTimestamp();

                    /// Verifica se o usuário já tem vip
                    Integer total_count = 0;
                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) AS total FROM phb_hk_vips WHERE user_id = ?")) {
                        statement.setInt(1, event.habbo.getHabboInfo().getId());
                        try (ResultSet set = statement.executeQuery()) {
                            if (set.next()) {
                                total_count = set.getInt("total");
                            }
                        }
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }

                    if(event.habbo.getHabboInfo().getRank().getId() > rankId){
                        event.habbo.alert(Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.rankmenor"));
                        return;
                    }
                    else if(total_count > 0 || event.habbo.getHabboInfo().getRank().getId() == rankId){
                        event.habbo.alert(Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.jatem"));
                        return;
                    } else {

                        /// Insere VIP
                        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                             PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `phb_hk_vips` (`user_id`, `user_rank_antigo`, `expira_time`, `adicionado_time`, `emblema`, `observacoes`, `desativar_automaticamente`) VALUES (?, ?, ?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                            pstmt.setInt(1, event.habbo.getHabboInfo().getId());
                            pstmt.setInt(2, event.habbo.getHabboInfo().getRank().getId());
                            pstmt.setInt(3, timestamp_fim);
                            pstmt.setInt(4, timestamp_inicio);
                            pstmt.setString(5, "");
                            pstmt.setString(6, Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.db.obs"));
                            pstmt.setString(7, desativarAutomaticamente.toString());
                            pstmt.execute();

                            /// Insere Log VIP
                            try (Connection connection2 = Emulator.getDatabase().getDataSource().getConnection();
                                 PreparedStatement pstmt2 = connection.prepareStatement("INSERT INTO `phb_hk_vips_logs` (`staff_id`, `user_id`, `log`, `time`) VALUES ('0', ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                                pstmt2.setInt(1, event.habbo.getHabboInfo().getId());
                                pstmt2.setString(2, Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.logs.texto"));
                                pstmt2.setInt(3, Emulator.getIntUnixTimestamp());
                                pstmt2.execute();
                            } catch (SQLException e) {
                                Emulator.getLogging().logSQLException(e);
                            }

                            /// Dá rank ao usuário
                            Emulator.getGameEnvironment().getHabboManager().setRank(event.habbo.getHabboInfo().getId(), rankId);
                            return;
                        } catch (SQLException e) {
                            Emulator.getLogging().logSQLException(e);
                        }
                    }
                }

                // VIP Rank Remover
                if(itembuy.getInteractionType().getType() == InteractionVipRankRemover.class){

                    /// Verifica se o usuário já tem vip
                    Integer total_count = 0;
                    Integer rank_antigo = 0;
                    String emblema = "";

                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement statement = connection.prepareStatement("SELECT *, COUNT(id) AS total FROM phb_hk_vips WHERE user_id = ?")) {
                        statement.setInt(1, event.habbo.getHabboInfo().getId());
                        try (ResultSet set = statement.executeQuery()) {
                            if (set.next()) {
                                total_count = set.getInt("total");
                                rank_antigo = set.getInt("user_rank_antigo");
                                emblema = set.getString("emblema");
                            }
                        }
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                     if(total_count != 1){
                        event.habbo.alert(Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.naotem"));
                        return;
                    } else {
                         /// Remove da tabela de VIP's
                         try (Connection connection2 = Emulator.getDatabase().getDataSource().getConnection();
                              PreparedStatement pstmt2 = connection2.prepareStatement("DELETE FROM `phb_hk_vips_logs` WHERE `user_id` = ?;", Statement.RETURN_GENERATED_KEYS)) {
                             pstmt2.setInt(1, event.habbo.getHabboInfo().getId());
                             pstmt2.execute();
                         } catch (SQLException e) {
                             Emulator.getLogging().logSQLException(e);
                         }
                         /// Insere Log VIP
                         try (Connection connection2 = Emulator.getDatabase().getDataSource().getConnection();
                                 PreparedStatement pstmt2 = connection2.prepareStatement("INSERT INTO `phb_hk_vips_logs` (`staff_id`, `user_id`, `log`, `time`) VALUES ('0', ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                                pstmt2.setInt(1, event.habbo.getHabboInfo().getId());
                                pstmt2.setString(2, Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.remover.logs.texto"));
                                pstmt2.setInt(3, Emulator.getIntUnixTimestamp());
                                pstmt2.execute();
                            } catch (SQLException e) {
                                Emulator.getLogging().logSQLException(e);
                            }
                            /// Dá rank antigo ao usuário
                            Emulator.getGameEnvironment().getHabboManager().setRank(event.habbo.getHabboInfo().getId(), rank_antigo);

                            /// Remove emblema
                            if(emblema != "" && emblema != null){
                                RemoveBadge(emblema, event.habbo);
                            }
                            return;
                    }
                }

                // Troca de nome.
                if(itembuy.getInteractionType().getType() == InteractionTrocaDeNome.class){
                    event.habbo.getHabboStats().allowNameChange = true;
                    event.habbo.getClient().sendResponse(new UserDataComposer(event.habbo));
                    event.habbo.whisper(Emulator.getTexts().getValue("catalogo.interacoes.textos.trocanome"));
                }

                // Conquistas
                if(itembuy.getInteractionType().getType() == InteractionConquistas.class){
                    int amount;
                    try {
                        amount = Integer.valueOf(Integer.valueOf(itembuy.getCustomParams()));
                    } catch (Exception e) {
                        event.habbo.whisper(Emulator.getTexts().getValue("commands.error.cmd_giveachievement.invalid_amount"), RoomChatMessageBubbles.ALERT);
                        return;
                    }
                    if (amount != 0) {
                        event.habbo.getHabboStats().addAchievementScore(amount);
                        if (event.habbo.getHabboInfo().getCurrentRoom() != null)
                            event.habbo.whisper(Emulator.getTexts().getValue("commands.success.cmd_giveachievement.recebido").replace("%amount%", amount + ""), RoomChatMessageBubbles.ALERT);
                    }
                    return;
                }

                /// Remove emblema.
                        if(itembuy.getInteractionType().getType() == InteractionCorPrefixo.class ||
                        itembuy.getInteractionType().getType() == InteractionCorNome.class ||
                        itembuy.getInteractionType().getType() == InteractionWebsocket.class ||
                        itembuy.getInteractionType().getType() == InteractionVipRank.class ||
                        itembuy.getInteractionType().getType() == InteractionVipRankRemover.class ||
                        itembuy.getInteractionType().getType() == InteractionTrocaDeNome.class ||
                        itembuy.getInteractionType().getType() == InteractionConquistas.class){
                            RemoveBadge(itembuy.getName(), event.habbo);
                            event.badges.clear();
                }

            } else {
                LOGGER.error(Emulator.getTexts().getValue("catalogo.interacoes.erro"));
            }
        }

        /// Compra items
        for (HabboItem habboItem: itemsList) {

            /// Loteria
            if(habboItem.getBaseItem().getInteractionType().getType() == InteractionLoteria.class)
            {
                RemoveFurni(habboItem.getId(), event.habbo); /// Remove o mobi

                /// Verifica se usuário já comprou um bilhete
                Integer total = 1;
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) as total FROM users_loteria WHERE user_id = ?")) {
                    statement.setInt(1, event.habbo.getHabboInfo().getId());
                    try (ResultSet set = statement.executeQuery()) {
                        if (set.next()) {
                            total = set.getInt("total");
                        }
                    }
                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }
                if(total == 0){
                    /// Adiciona na DB
                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `users_loteria` (`user_id`, `timestamp`) VALUES (?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                        pstmt.setInt(1, event.habbo.getHabboInfo().getId());
                        pstmt.setInt(2, Emulator.getIntUnixTimestamp());
                        pstmt.execute();
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                    event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_loteriacomprar.buyed"));
                } else {
                    event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_loteriacomprar.error"));
                }
            }

            /// Prefixo
            if(habboItem.getBaseItem().getInteractionType().getType() == InteractionPrefixo.class)
            {
                RemoveFurni(habboItem.getId(), event.habbo); /// Remove o mobi

                if (habboItem.getExtradata().length() < 2) {
                    event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixo.lengtherror"));
                    return;
                }
                String Prefixo = habboItem.getExtradata().replaceAll("(<.*?>)|(&.*?;)|([ ]{2,})", "");
                if(Prefixo.length() > 11) {
                    event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixo.maxlengtherror"));
                    return;
                }
                if(event.habbo.getHabboInfo().getRank().getId() < 10)
                    if(Prefixo.equals("ADM") || Prefixo.equals("MOD") || Prefixo.equals("EMB") || Prefixo.equals("CEO") || Prefixo.equals("GER") || Prefixo.equals("DEV")) {
                        event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixo.adminprefix"));
                        return;
                    }
                event.habbo.getHabboStats().cache.put("prefixo", Prefixo);
                /// Altera na DB
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement pstmt = connection.prepareStatement("UPDATE users SET prefixo = ? WHERE id = ? LIMIT 1", Statement.RETURN_GENERATED_KEYS)) {
                    pstmt.setString(1, Prefixo);
                    pstmt.setInt(2, event.habbo.getHabboInfo().getId());
                    pstmt.execute();
                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }
                event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_prefixo.ok"));
            }

            // Websocket
            if(habboItem.getBaseItem().getInteractionType().getType() == InteractionWebsocket.class){
                RemoveFurni(habboItem.getId(), event.habbo); /// Remove o mobi
                PHBWebSocket.sendWSForUser(new CatalogWebsocketComposer(habboItem.getBaseItem().getId(), habboItem.getBaseItem().getName(), habboItem.getBaseItem().getFullName(), habboItem.getBaseItem().getCustomParams(), event.habbo.getHabboInfo().getId()), event.habbo);
            }

            // VIP Rank
            if(habboItem.getBaseItem().getInteractionType().getType() == InteractionVipRank.class){

                RemoveFurni(habboItem.getId(), event.habbo); /// Remove o mobi

                Integer rankId = Integer.valueOf(habboItem.getBaseItem().getCustomParams().split(";")[0]);
                Integer segundosDuracao = Integer.valueOf(habboItem.getBaseItem().getCustomParams().split(";")[1]);
                Integer desativarAutomaticamente = Integer.valueOf(habboItem.getBaseItem().getCustomParams().split(";")[2]);

                Integer timestamp_fim = Emulator.getIntUnixTimestamp()+segundosDuracao;
                Integer timestamp_inicio = Emulator.getIntUnixTimestamp();

                /// Verifica se o usuário já tem vip
                Integer total_count = 0;
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) AS total FROM phb_hk_vips WHERE user_id = ?")) {
                    statement.setInt(1, event.habbo.getHabboInfo().getId());
                    try (ResultSet set = statement.executeQuery()) {
                        if (set.next()) {
                            total_count = set.getInt("total");
                        }
                    }
                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }

                if(event.habbo.getHabboInfo().getRank().getId() > rankId){
                    event.habbo.alert(Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.rankmenor"));
                    return;
                }

                else if(total_count > 0 || event.habbo.getHabboInfo().getRank().getId() == rankId){
                    event.habbo.alert(Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.jatem"));
                    return;
                } else {

                    /// Insere VIP
                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `phb_hk_vips` (`user_id`, `user_rank_antigo`, `expira_time`, `adicionado_time`, `emblema`, `observacoes`, `desativar_automaticamente`) VALUES (?, ?, ?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                        pstmt.setInt(1, event.habbo.getHabboInfo().getId());
                        pstmt.setInt(2, event.habbo.getHabboInfo().getRank().getId());
                        pstmt.setInt(3, timestamp_fim);
                        pstmt.setInt(4, timestamp_inicio);
                        pstmt.setString(5, "");
                        pstmt.setString(6, Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.db.obs"));
                        pstmt.setString(7, desativarAutomaticamente.toString());
                        pstmt.execute();

                        /// Insere Log VIP
                        try (Connection connection2 = Emulator.getDatabase().getDataSource().getConnection();
                             PreparedStatement pstmt2 = connection.prepareStatement("INSERT INTO `phb_hk_vips_logs` (`staff_id`, `user_id`, `log`, `time`) VALUES ('0', ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                            pstmt2.setInt(1, event.habbo.getHabboInfo().getId());
                            pstmt2.setString(2, Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.logs.texto"));
                            pstmt2.setInt(3, Emulator.getIntUnixTimestamp());
                            pstmt2.execute();
                        } catch (SQLException e) {
                            Emulator.getLogging().logSQLException(e);
                        }

                        /// Dá rank ao usuário
                        Emulator.getGameEnvironment().getHabboManager().setRank(event.habbo.getHabboInfo().getId(), rankId);
                        return;
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                }
            }

            // VIP Rank Remover
            if(habboItem.getBaseItem().getInteractionType().getType() == InteractionVipRankRemover.class){

                RemoveFurni(habboItem.getId(), event.habbo); /// Remove o mobi

                /// Verifica se o usuário já tem vip
                Integer total_count = 0;
                Integer rank_antigo = 0;
                String emblema = "";

                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement statement = connection.prepareStatement("SELECT *, COUNT(id) AS total FROM phb_hk_vips WHERE user_id = ?")) {
                    statement.setInt(1, event.habbo.getHabboInfo().getId());
                    try (ResultSet set = statement.executeQuery()) {
                        if (set.next()) {
                            total_count = set.getInt("total");
                            rank_antigo = set.getInt("user_rank_antigo");
                            emblema = set.getString("emblema");
                        }
                    }
                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }
                if(total_count != 1){
                    event.habbo.alert(Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.naotem"));
                    return;
                } else {
                    /// Remove da tabela de VIP's
                    try (Connection connection2 = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement pstmt2 = connection2.prepareStatement("DELETE FROM `phb_hk_vips_logs` WHERE `user_id` = ?;", Statement.RETURN_GENERATED_KEYS)) {
                        pstmt2.setInt(1, event.habbo.getHabboInfo().getId());
                        pstmt2.execute();
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                    /// Insere Log VIP
                    try (Connection connection2 = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement pstmt2 = connection2.prepareStatement("INSERT INTO `phb_hk_vips_logs` (`staff_id`, `user_id`, `log`, `time`) VALUES ('0', ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                        pstmt2.setInt(1, event.habbo.getHabboInfo().getId());
                        pstmt2.setString(2, Emulator.getTexts().getValue("catalogo.interacoes.textos.vip.remover.logs.texto"));
                        pstmt2.setInt(3, Emulator.getIntUnixTimestamp());
                        pstmt2.execute();
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                    /// Dá rank antigo ao usuário
                    Emulator.getGameEnvironment().getHabboManager().setRank(event.habbo.getHabboInfo().getId(), rank_antigo);

                    /// Remove emblema
                    if(emblema != "" && emblema != null){
                        RemoveBadge(emblema, event.habbo);
                    }
                    return;
                }
            }

            // Troca de nome.
            if(habboItem.getBaseItem().getInteractionType().getType() == InteractionTrocaDeNome.class){

                RemoveFurni(habboItem.getId(), event.habbo); /// Remove o mobi

                event.habbo.getHabboStats().allowNameChange = true;
                event.habbo.getClient().sendResponse(new UserDataComposer(event.habbo));
                event.habbo.whisper(Emulator.getTexts().getValue("catalogo.interacoes.textos.trocanome"));
            }

            // Conquistas
            if(habboItem.getBaseItem().getInteractionType().getType() == InteractionConquistas.class){

                RemoveFurni(habboItem.getId(), event.habbo); /// Remove o mobi

                int amount;
                try {
                    amount = Integer.valueOf(Integer.valueOf(habboItem.getBaseItem().getCustomParams()));
                } catch (Exception e) {
                    event.habbo.whisper(Emulator.getTexts().getValue("commands.error.cmd_giveachievement.invalid_amount"), RoomChatMessageBubbles.ALERT);
                    return;
                }
                if (amount != 0) {
                    event.habbo.getHabboStats().addAchievementScore(amount);
                    if (event.habbo.getHabboInfo().getCurrentRoom() != null)
                        event.habbo.whisper(Emulator.getTexts().getValue("commands.success.cmd_giveachievement.recebido").replace("%amount%", amount + ""), RoomChatMessageBubbles.ALERT);
                }
                return;
            }


        }

    }

    public static void RemoveBadge(String badge, Habbo habbo) throws InterruptedException {
        Emulator.getThreading().run(new Runnable() {
            @Override
            public void run() {
                Boolean repeat = true;
                while(repeat) {
                    String username = habbo.getHabboInfo().getUsername();
                    Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(username);
                    if (habbo != null) {
                        HabboBadge b = habbo.getInventory().getBadgesComponent().removeBadge(badge);
                        if (b != null) {
                            habbo.getClient().sendResponse(new InventoryBadgesComposer(habbo));
                            if (habbo.getHabboInfo().getCurrentRoom() != null) {
                                habbo.getHabboInfo().getCurrentRoom().sendComposer(new UserBadgesComposer(habbo.getInventory().getBadgesComponent().getWearingBadges(), habbo.getHabboInfo().getId()).compose());
                            } else {
                                repeat = false;
                            }
                        } else {
                            repeat = false;
                        }
                    } else {
                        repeat = false;
                    }
                    BadgesComponent.deleteBadge(username, badge);
                }
            }});
    }

    public static void RemoveFurni(Integer item, Habbo habbo) throws InterruptedException {
        Emulator.getThreading().run(new Runnable() {
            @Override
            public void run() {
                if(habbo.getInventory().getItemsComponent().getItems().containsKey(item)){
                    if (habbo != null) {
                        Emulator.getThreading().run(this).cancel(true);
                        HabboItem itemm = habbo.getInventory().getItemsComponent().getHabboItem(item);
                        if(itemm != null) {
                            Emulator.getGameEnvironment().getItemManager().deleteItem(itemm);
                            habbo.getInventory().getItemsComponent().removeHabboItem(itemm);
                            habbo.getInventory().getItemsComponent().getItems().remove(item);
                            habbo.getClient().sendResponse(new InventoryRefreshComposer());
                        }
                    }
                } else {
                    Emulator.getThreading().run(this, 500);
                }
            }});
    }
}
