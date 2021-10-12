package com.eu.habbo.phbcommands.composers;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.ICallable;
import com.eu.habbo.messages.incoming.MessageHandler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FurnitureClickedEvent implements ICallable
{
    public void call(final MessageHandler messageHandler) {
        if (messageHandler.client.getHabbo().getHabboStats().cache.containsKey("whereisit")) {
            final int itemId = messageHandler.packet.readInt();
            final Room room = messageHandler.client.getHabbo().getHabboInfo().getCurrentRoom();
            final HabboItem item = room.getHabboItem(itemId);
            messageHandler.isCancelled = true;
            if (room != null) {
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement statement = connection.prepareStatement("SELECT page_id,item_ids,(SELECT caption FROM catalog_pages WHERE id = page_id) as pagename FROM catalog_items WHERE item_ids = ?")) {
                     statement.setInt(1, item.getBaseItem().getId());
                    try (ResultSet set = statement.executeQuery()) {
                        while (set.next()) {
                            if(set.getString("pagename") != null) {
                                messageHandler.client.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_whereisit.message").replace("%pagename%", set.getString("pagename")));
                            } else {
                                messageHandler.client.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_whereisit.unknow"));
                            }
                        }
                    }
                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }
            }
        }
    }
}