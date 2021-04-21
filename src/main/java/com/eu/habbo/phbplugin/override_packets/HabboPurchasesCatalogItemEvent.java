package com.eu.habbo.phbplugin.override_packets;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogItem;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboBadge;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.users.inventory.BadgesComponent;
import com.eu.habbo.messages.outgoing.inventory.InventoryBadgesComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
import com.eu.habbo.messages.outgoing.users.UserBadgesComposer;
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
                    event.habbo.whisper("A cor do nome foi alterada!");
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
                    event.habbo.whisper("Cor do prefixo alterada!");
                }

                // Websocket
                if(itembuy.getInteractionType().getType() == InteractionWebsocket.class){
                    PHBWebSocket.sendWSForUser(new CatalogWebsocketComposer(itembuy.getId(), itembuy.getName(), itembuy.getFullName(), itembuy.getCustomParams(), event.habbo.getHabboInfo().getId()), event.habbo);
                }

                /// Remove emblema da compra de cores.
                if(itembuy.getInteractionType().getType() == InteractionCorPrefixo.class || itembuy.getInteractionType().getType() == InteractionCorNome.class || itembuy.getInteractionType().getType() == InteractionWebsocket.class){
                    RemoveBadge(itembuy.getName(), event.habbo);
                }

            } else {
                LOGGER.error("Erro ao obter item comprado.");
            }
        }

        /// Compra items
        for (HabboItem habboItem: itemsList) {

            /// Loteria
            if(habboItem.getBaseItem().getInteractionType().getType() == InteractionLoteria.class)
            {
                RemoveFurni(habboItem.getId(), event.habbo); /// Remove o mobi

                Integer valorloteria = Integer.valueOf(Emulator.getConfig().getValue("commands.option.loteria_valor_diamantes")); // valor em diamantes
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
                Integer meusdiamantes = event.habbo.getHabboInfo().getCurrencies().get(5);
                if(meusdiamantes < valorloteria){
                    event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_loteriacomprar.errorcredits").replace("%valor%", String.valueOf(valorloteria)));
                    return;
                } else if(total == 0){
                    event.habbo.givePoints(5, -valorloteria); /// tira os pontos do user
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

        }
    }

    public static void RemoveBadge(String badge, Habbo habbo) throws InterruptedException {
        Emulator.getThreading().run(new Runnable() {
            @Override
            public void run() {
                String username = habbo.getHabboInfo().getUsername();
                Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(username);
                if (habbo != null) {
                    HabboBadge b = habbo.getInventory().getBadgesComponent().removeBadge(badge);
                    if (b != null) {
                        habbo.getClient().sendResponse(new InventoryBadgesComposer(habbo));
                        if (habbo.getHabboInfo().getCurrentRoom() != null) {
                            habbo.getHabboInfo().getCurrentRoom().sendComposer(new UserBadgesComposer(habbo.getInventory().getBadgesComponent().getWearingBadges(), habbo.getHabboInfo().getId()).compose());
                        }
                    }
                }
                BadgesComponent.deleteBadge(username, badge);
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
                        Emulator.getGameEnvironment().getItemManager().deleteItem(itemm);
                        habbo.getInventory().getItemsComponent().removeHabboItem(itemm);
                        habbo.getInventory().getItemsComponent().getItems().remove(item);
                        habbo.getClient().sendResponse(new InventoryRefreshComposer());
                    }
                } else {
                    Emulator.getThreading().run(this, 500);
                }
            }});
    }
}
