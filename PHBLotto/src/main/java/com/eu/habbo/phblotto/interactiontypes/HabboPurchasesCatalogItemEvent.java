package com.eu.habbo.phblotto.interactiontypes;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogItem;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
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

        }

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
