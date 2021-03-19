package com.eu.habbo.phbplugin.wireds.effects;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.items.interactions.InteractionWiredEffect;
import com.eu.habbo.habbohotel.items.interactions.InteractionWiredTrigger;
import com.eu.habbo.habbohotel.permissions.Permission;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.wired.WiredEffectType;
import com.eu.habbo.messages.ClientMessage;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.inventory.AddHabboItemComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
import com.eu.habbo.phbplugin.wireds.WiredHandler;
import gnu.trove.procedure.TObjectProcedure;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WiredEffectGiveUserFurniOneTime extends InteractionWiredEffect {
    public static final WiredEffectType type = WiredEffectType.SHOW_MESSAGE;

    protected String message = "";

    public WiredEffectGiveUserFurniOneTime(ResultSet set, Item baseItem) throws SQLException {
        super(set, baseItem);
    }

    public WiredEffectGiveUserFurniOneTime(int id, int userId, Item item, String extradata, int limitedStack, int limitedSells) {
        super(id, userId, item, extradata, limitedStack, limitedSells);
    }

    @Override
    public void serializeWiredData(ServerMessage message, Room room) {
        message.appendBoolean(false);
        message.appendInt(0);
        message.appendInt(0);
        message.appendInt(this.getBaseItem().getSpriteId());
        message.appendInt(this.getId());
        message.appendString(this.message);
        message.appendInt(0);
        message.appendInt(0);
        message.appendInt(type.code);
        message.appendInt(this.getDelay());

        if (this.requiresTriggeringUser()) {
            List<Integer> invalidTriggers = new ArrayList<>();
            room.getRoomSpecialTypes().getTriggers(this.getX(), this.getY()).forEach(new TObjectProcedure<InteractionWiredTrigger>() {
                @Override
                public boolean execute(InteractionWiredTrigger object) {
                    if (!object.isTriggeredByRoomUnit()) {
                        invalidTriggers.add(object.getBaseItem().getSpriteId());
                    }
                    return true;
                }
            });
            message.appendInt(invalidTriggers.size());
            for (Integer i : invalidTriggers) {
                message.appendInt(i);
            }
        } else {
            message.appendInt(0);
        }
    }

    @Override
    public boolean saveData(ClientMessage packet, GameClient gameClient)  {
        packet.readInt();

        String message = packet.readString();

        if(gameClient.getHabbo() == null || !gameClient.getHabbo().hasPermission(Permission.ACC_SUPERWIRED)) {
            message = Emulator.getGameEnvironment().getWordFilter().filter(message, null);
            message = message.substring(0, Math.min(message.length(), Emulator.getConfig().getInt("hotel.wired.message.max_length", 100)));
        }

        packet.readInt();

        int delay = packet.readInt();

        if(delay > Emulator.getConfig().getInt("hotel.wired.max_delay", 20))
            System.out.println("Delay too long");

        this.message = message;
        this.setDelay(delay);
        return true;
    }

    @Override
    public boolean execute(RoomUnit roomUnit, Room room, Object[] stuff) {
        if (this.message.length() > 0) {
            if (roomUnit != null) {
                Habbo habbo = room.getHabbo(roomUnit);
                if (habbo != null) {

                    Integer itemId = Integer.valueOf(message);
                    Item baseItem = Emulator.getGameEnvironment().getItemManager().getItem(itemId);

                    if (baseItem == null) {
                        habbo.whisper(Emulator.getTexts().getValue("phbplugin.wireds.givefurni.error").replace("%itemid%", itemId.toString()));
                        return true;
                    } else {

                        Integer total = 0;
                        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                             PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) as total FROM phbplugin_wired_givefurni WHERE room_id = ? AND user_id = ? AND wired_id = ?")) {
                                statement.setInt(1, room.getId());
                                statement.setInt(2, habbo.getHabboInfo().getId());
                                statement.setInt(3, this.getId());
                            try (ResultSet set = statement.executeQuery()) {
                                if (set.next()) {
                                    total = set.getInt("total");
                                }
                            }
                        } catch (SQLException e) {
                            Emulator.getLogging().logSQLException(e);
                        }

                        if(total > 0){
                            habbo.whisper(Emulator.getTexts().getValue("phbplugin.wired.givefurnione.error"));
                            return true;
                        }

                        HabboItem newItem = Emulator.getGameEnvironment().getItemManager().createItem(habbo.getHabboInfo().getId(), baseItem, 0, 0, "");
                        habbo.getInventory().getItemsComponent().addItem(newItem);
                        habbo.getClient().sendResponse(new AddHabboItemComposer(newItem));
                        habbo.getClient().sendResponse(new InventoryRefreshComposer());
                        habbo.whisper(Emulator.getTexts().getValue("phbplugin.wireds.givefurni.success").replace("%itemid%", itemId.toString()));

                        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                             PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `phbplugin_wired_givefurni` (`user_id`, `room_id`, `item_id`, `wired_id`, `timestamp`) VALUES (?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
                            pstmt.setInt(1, habbo.getHabboInfo().getId());
                            pstmt.setInt(2, room.getId());
                            pstmt.setInt(3, itemId);
                            pstmt.setInt(4, this.getId());
                            pstmt.setString(5, Emulator.getUnixTimestamp());
                            pstmt.execute();
                        } catch (SQLException e) {
                            Emulator.getLogging().logSQLException(e);
                        }


                    }
                }
            }
        }
        return false;
    }

    @Override
    public String getWiredData() {
        return WiredHandler.getGsonBuilder().create().toJson(new JsonData(this.message, this.getDelay()));
    }

    @Override
    public void loadWiredData(ResultSet set, Room room) throws SQLException {
        String wiredData = set.getString("wired_data");

        if(wiredData.startsWith("{")) {
            JsonData data = WiredHandler.getGsonBuilder().create().fromJson(wiredData, JsonData.class);
            this.setDelay(data.delay);
            this.message = data.message;
        }
        else {
            this.message = "";

            if (wiredData.split("\t").length >= 2) {
                super.setDelay(Integer.valueOf(wiredData.split("\t")[0]));
                this.message = wiredData.split("\t")[1];
            }

            this.needsUpdate(true);
        }
    }

    @Override
    public void onPickUp() {
        this.message = "";
        this.setDelay(0);
    }

    @Override
    public WiredEffectType getType() {
        return type;
    }

    @Override
    public boolean requiresTriggeringUser() {
        return true;
    }

    static class JsonData {
        String message;
        int delay;

        public JsonData(String message, int delay) {
            this.message = message;
            this.delay = delay;
        }
    }
}
