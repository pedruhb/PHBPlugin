package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.permissions.Permission;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.outgoing.inventory.AddHabboItemComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryItemsComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
import com.eu.habbo.phbcommands.Main;
import com.eu.habbo.threading.runnables.QueryDeleteHabboItems;
import gnu.trove.map.TIntIntMap;
import gnu.trove.map.hash.TIntIntHashMap;
import gnu.trove.map.hash.TIntObjectHashMap;
import gnu.trove.procedure.TIntIntProcedure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;

public class EmptyInventoryPHBCommand extends Command {

    public EmptyInventoryPHBCommand() {
        super("cmd_emptyphb", Emulator.getTexts().getValue("commands.cmd_emptyphb.keys").split(";"));
    }

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {
        if (params.length == 1 || (params.length == 2 && !params[1].equals(Emulator.getTexts().getValue("generic.yes")))) {
            if (gameClient.getHabbo().getHabboInfo().getCurrentRoom() != null) {
                if (gameClient.getHabbo().getHabboInfo().getCurrentRoom().getUserCount() > 10) {
                    gameClient.getHabbo().alert(Emulator.getTexts().getValue("commands.succes.cmd_empty.verify").replace("%generic.yes%", Emulator.getTexts().getValue("generic.yes")));
                } else {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.succes.cmd_empty.verify").replace("%generic.yes%", Emulator.getTexts().getValue("generic.yes")), RoomChatMessageBubbles.ALERT);
                }
            }

            return true;
        }

        if (params.length >= 2 && params[1].equalsIgnoreCase(Emulator.getTexts().getValue("generic.yes"))) {

            Habbo habbo = (params.length == 3 && gameClient.getHabbo().hasPermission(Permission.ACC_EMPTY_OTHERS)) ? Emulator.getGameEnvironment().getHabboManager().getHabbo(params[2]) : gameClient.getHabbo();

            if (habbo != null) {

                /// Gera mobis geráveis
                ArrayList<HabboItem> items = new ArrayList<>();
                int credits = 0;
                int pixels = 0;
                TIntIntMap points = new TIntIntHashMap();
                for (HabboItem item : gameClient.getHabbo().getInventory().getItemsComponent().getItemsAsValueCollection()) {
                    if (item.getBaseItem().getName().startsWith("CF_") || item.getBaseItem().getName().startsWith("CFC_") || item.getBaseItem().getName().startsWith("DF_") || item.getBaseItem().getName().startsWith("PF_")) {
                        if (item.getUserId() == gameClient.getHabbo().getHabboInfo().getId()) {
                            items.add(item);
                            if ((item.getBaseItem().getName().startsWith("CF_") || item.getBaseItem().getName().startsWith("CFC_")) && !item.getBaseItem().getName().contains("_diamond_")) {
                                try {
                                    credits += Integer.valueOf(item.getBaseItem().getName().split("_")[1]);
                                } catch (Exception e) {
                                }

                            } else if (item.getBaseItem().getName().startsWith("PF_")) {
                                try {
                                    pixels += Integer.valueOf(item.getBaseItem().getName().split("_")[1]);
                                } catch (Exception e) {
                                }
                            } else if (item.getBaseItem().getName().startsWith("DF_")) {
                                int pointsType;
                                int pointsAmount;

                                pointsType = Integer.valueOf(item.getBaseItem().getName().split("_")[1]);
                                pointsAmount = Integer.valueOf(item.getBaseItem().getName().split("_")[2]);

                                points.adjustOrPutValue(pointsType, pointsAmount, pointsAmount);
                            }
                        }
                    }
                }
                TIntObjectHashMap<HabboItem> deleted = new TIntObjectHashMap<>();
                for (HabboItem item : items) {
                    gameClient.getHabbo().getInventory().getItemsComponent().removeHabboItem(item);
                    deleted.put(item.getId(), item);
                }
                Emulator.getThreading().run(new QueryDeleteHabboItems(deleted));
                gameClient.sendResponse(new InventoryRefreshComposer());
                gameClient.getHabbo().giveCredits(credits);
                gameClient.getHabbo().givePixels(pixels);
                final String[] message = {Emulator.getTexts().getValue("generic.redeemed")};
                message[0] += Emulator.getTexts().getValue("generic.credits");
                message[0] += ": " + credits;

                if(credits > 0){
                    /// Add Reedem Log
                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `phbplugin_redeem_logs` (`user_id`, `item_id`, `base_item_id`, `type`, `amount`, `date`) VALUES (?, ?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                        pstmt.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
                        pstmt.setInt(2, 0);
                        pstmt.setInt(3, 0);
                        pstmt.setInt(4, -1);
                        pstmt.setInt(5, credits);
                        pstmt.setInt(6, Emulator.getIntUnixTimestamp());
                        pstmt.execute();
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                }

                if (pixels > 0) {

                    /// Add Reedem Log
                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `phbplugin_redeem_logs` (`user_id`, `item_id`, `base_item_id`, `type`, `amount`, `date`) VALUES (?, ?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                        pstmt.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
                        pstmt.setInt(2, 0);
                        pstmt.setInt(3, 0);
                        pstmt.setInt(4, 0);
                        pstmt.setInt(5, pixels);
                        pstmt.setInt(6, Emulator.getIntUnixTimestamp());
                        pstmt.execute();
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }

                    message[0] += ", " + Emulator.getTexts().getValue("generic.pixels");
                    message[0] += ": " + pixels + "";
                }
                if (!points.isEmpty()) {
                    points.forEachEntry(new TIntIntProcedure() {
                        @Override
                        public boolean execute(int a, int b) {

                            /// Add Reedem Log
                            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                                 PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `phbplugin_redeem_logs` (`user_id`, `item_id`, `base_item_id`, `type`, `amount`, `date`) VALUES (?, ?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                                pstmt.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
                                pstmt.setInt(2, 0);
                                pstmt.setInt(3, 0);
                                pstmt.setInt(4, a);
                                pstmt.setInt(5, b);
                                pstmt.setInt(6, Emulator.getIntUnixTimestamp());
                                pstmt.execute();
                            } catch (SQLException e) {
                                Emulator.getLogging().logSQLException(e);
                            }


                            gameClient.getHabbo().givePoints(a, b);
                            message[0] += " ," + Emulator.getTexts().getValue("seasonal.name." + a) + ": " + b;
                            return true;
                        }
                    });
                }

                gameClient.getHabbo().whisper(message[0], RoomChatMessageBubbles.ALERT);

                /// Limpa o inventário
                habbo.getInventory().getItemsComponent().getItems().clear();

                /// Apaga items na db
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     //PreparedStatement pstmt = connection.prepareStatement("DELETE FROM items WHERE user_id = ? AND room_id = '0' AND limited_data = '0:0' AND item_id != 9503 AND item_id != 1425622593 AND item_id != 1425622594 AND item_id != 1425623097 AND item_id != 35211237 AND item_id != 13011269 AND item_id != 1425622804 AND item_id != 1425622604;", Statement.RETURN_GENERATED_KEYS)) {
                     PreparedStatement pstmt = connection.prepareStatement("DELETE FROM items WHERE user_id = ? AND room_id = '0' AND limited_data = '0:0';", Statement.RETURN_GENERATED_KEYS)) {
                    pstmt.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
                    pstmt.execute();
                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }

                /// Atualiza o inventário
                habbo.getClient().sendResponse(new InventoryRefreshComposer());
                habbo.getClient().sendResponse(new InventoryItemsComposer(0, 1, gameClient.getHabbo().getInventory().getItemsComponent().getItems()));

                /// Carrega os items
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement statement = connection.prepareStatement("SELECT * FROM items WHERE room_id = '0' AND user_id = ?;")) {
                    statement.setInt(1, habbo.getHabboInfo().getId());
                    try (ResultSet set = statement.executeQuery()) {
                        while (set.next()) {
                            try {
                                HabboItem item = Emulator.getGameEnvironment().getItemManager().loadHabboItem(set);
                                if (item != null) {
                                    habbo.getInventory().getItemsComponent().addItem(item);
                                    habbo.getClient().sendResponse(new AddHabboItemComposer(item));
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
                habbo.getClient().sendResponse(new InventoryRefreshComposer());
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.succes.cmd_empty.cleared").replace("%username%", habbo.getHabboInfo().getUsername()), RoomChatMessageBubbles.ALERT);
            } else {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.error.cmd_empty"), RoomChatMessageBubbles.ALERT);
            }
        }

        return true;
    }
}