package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.outgoing.inventory.AddHabboItemComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryItemsComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
import com.eu.habbo.phbplugin.PHBPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewInventoryCommand extends Command
{
    public ViewInventoryCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }
    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        if(gameClient.getHabbo().getHabboStats().cache.containsKey("ViewInventoryCommand")){

            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_inv.disabled"));

            gameClient.getHabbo().getHabboStats().cache.remove("ViewInventoryCommand");
            gameClient.getHabbo().getHabboStats().setAllowTrade(Boolean.getBoolean(gameClient.getHabbo().getHabboStats().cache.get("ViewInventoryCommandTradeStatus").toString()));
            gameClient.getHabbo().getHabboStats().cache.remove("ViewInventoryCommandTradeStatus");

            /// Carrega os items
            gameClient.getHabbo().getInventory().getItemsComponent().getItems().clear();
            gameClient.getHabbo().getClient().sendResponse(new InventoryRefreshComposer());
            gameClient.getHabbo().getClient().sendResponse(new InventoryItemsComposer(0, 1, gameClient.getHabbo().getInventory().getItemsComponent().getItems()));
            /// Carrega os items
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM items WHERE room_id = '0' AND user_id = ?;")) {
                statement.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
                try (ResultSet set = statement.executeQuery()) {
                    while (set.next()) {
                        try {
                            HabboItem item = Emulator.getGameEnvironment().getItemManager().loadHabboItem(set);
                            if (item != null) {
                                gameClient.getHabbo().getInventory().getItemsComponent().addItem(item);
                                gameClient.getHabbo().getClient().sendResponse(new AddHabboItemComposer(item));
                            } else {
                                LOGGER.error("Failed to load HabboItem: " + set.getInt("id"));
                            }
                        } catch (SQLException e) {
                            LOGGER.error("Caught SQL exception", e);
                        }
                    }
                }
            } catch (SQLException e) {
                LOGGER.error("Caught SQL exception", e);
            }
            gameClient.getHabbo().getClient().sendResponse(new InventoryRefreshComposer());
            ///

            return true;
        }

        if (strings.length >= 2) {
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
            if (habbo != null) {
                if (habbo != gameClient.getHabbo()) {
                        gameClient.getHabbo().getHabboStats().cache.put("ViewInventoryCommandTradeStatus",  gameClient.getHabbo().getHabboStats().allowTrade());
                        gameClient.getHabbo().getHabboStats().setAllowTrade(false);
                        gameClient.getHabbo().getHabboStats().cache.put("ViewInventoryCommand", habbo.getHabboInfo().getId());
                        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_inv.ok"));
                        gameClient.getHabbo().getInventory().getItemsComponent().getItems().clear();
                        gameClient.getHabbo().getClient().sendResponse(new InventoryRefreshComposer());
                        gameClient.getHabbo().getClient().sendResponse(new InventoryItemsComposer(0, 1, habbo.getInventory().getItemsComponent().getItems()));
                        /// Carrega os items
                     try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM items WHERE room_id = '0' AND user_id = ?;")) {
                        statement.setInt(1, habbo.getHabboInfo().getId());
                        try (ResultSet set = statement.executeQuery()) {
                            while (set.next()) {
                                try {
                                    HabboItem item = Emulator.getGameEnvironment().getItemManager().loadHabboItem(set);
                                    if (item != null) {
                                        gameClient.getHabbo().getInventory().getItemsComponent().addItem(item);
                                        gameClient.getHabbo().getClient().sendResponse(new AddHabboItemComposer(item));
                                    } else {
                                        LOGGER.error("Failed to load HabboItem: " + set.getInt("id"));
                                    }
                                } catch (SQLException e) {
                                    LOGGER.error("Caught SQL exception", e);
                                }
                            }
                        }
                    } catch (SQLException e) {
                        LOGGER.error("Caught SQL exception", e);
                    }
                    gameClient.getHabbo().getClient().sendResponse(new InventoryRefreshComposer());
                     return true;
                } else {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_inv.isyou"));
                    return true;
                }
            } else {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_inv.invaliduser"));
                return true;
            }
        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_inv.invalidparams"));
            return true;
        }
    }
}