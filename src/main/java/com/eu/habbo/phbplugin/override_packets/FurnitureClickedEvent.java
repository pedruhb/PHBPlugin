package com.eu.habbo.phbplugin.override_packets;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.wired.WiredTriggerType;
import com.eu.habbo.messages.ICallable;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.commands.FurniDataCommand;
import com.eu.habbo.phbplugin.commands.OndeTaCommand;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.EditarItemComposer;
import com.eu.habbo.phbplugin.websockets.outgoing.common.MencaoComposer;
import com.eu.habbo.phbplugin.wireds.WiredHandler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FurnitureClickedEvent implements ICallable
{
    public void call(final MessageHandler messageHandler) {
        /// Furnidata
        if (messageHandler.client.getHabbo().getHabboStats().cache.containsKey(FurniDataCommand.FURNIDATA_KEY)) {
            messageHandler.isCancelled = true;
            final Room room = messageHandler.client.getHabbo().getHabboInfo().getCurrentRoom();
            if (room != null) {
                final int itemId = messageHandler.packet.readInt();
                final int state = messageHandler.packet.readInt();
                final HabboItem item = room.getHabboItem(itemId);
                String message = "Item: " + item.getBaseItem().getFullName() + "\r\n" +
                        "<b>items_base table</b>\r\n" +
                        "- id: " + item.getBaseItem().getId() + "\r" +
                        "- sprite_id: " + item.getBaseItem().getSpriteId() + "\r" +
                        "- Width:  " + item.getBaseItem().getWidth() + "\r" +
                        "- Length:  " + item.getBaseItem().getWidth() + "\r" +
                        "- Stack height:  " + String.format("%f", item.getBaseItem().getHeight()).replace(',', '.') + "\r" +
                        "- Allow stack:  " + item.getBaseItem().allowStack() + "\r" +
                        "- Allow walk:  " + item.getBaseItem().allowWalk() + "\r" +
                        "- Allow sit:  " + item.getBaseItem().allowSit() + "\r" +
                        "- Allow lay:  " + item.getBaseItem().allowLay() + "\r" +
                        "- Allow recycle:  " + item.getBaseItem().allowRecyle() + "\r" +
                        "- Allow trade:  " + item.getBaseItem().allowTrade() + "\r" +
                        "- Allow marketplace sell:  " + item.getBaseItem().allowMarketplace() + "\r" +
                        "- Allow gift:  " + item.getBaseItem().allowGift() + "\r" +
                        "- Allow inventory stack:  " + item.getBaseItem().allowInventoryStack() + "\r" +
                        "- Interaction type:  " + item.getBaseItem().getInteractionType().getName() + "\r" +
                        "- Interaction count:  " + item.getBaseItem().getStateCount() + "\r" +
                        "- Vending ids:  ";
                for (int i = 0; i < item.getBaseItem().getVendingItems().size(); ++i) {
                    message = message + item.getBaseItem().getVendingItems().get(i) + ", ";
                }
                message = message.substring(0, message.length() - 2);
                message = message + "\r- effect id male:  " + item.getBaseItem().getEffectM() + "\r- effect id female:  " + item.getBaseItem().getEffectF() + "\r- Multi height:  ";
                for (int i = 0; i < item.getBaseItem().getMultiHeights().length; ++i) {
                    message = message + item.getBaseItem().getMultiHeights()[i] + ", ";
                }
                message = message.substring(0, message.length() - 2);
                message = message + "\r\n<b>items/room</b>\r\n- item id: " + item.getId() + "\r- user id: " + item.getUserId() + "\r- x:  " + item.getX() + "\r- y:  " + item.getY() + "\r- z:  " + item.getZ() + "\r- State:  " + state + "\r";
                messageHandler.client.getHabbo().alert(message);

                OutgoingWebMessage enviar = new MencaoComposer("Item: " + item.getBaseItem().getFullName() + "\r\nBaseId: "+item.getBaseItem().getId(),":furnidata",0);
                try {
                    PHBPlugin.sendWSForUser(enviar,messageHandler.client.getHabbo());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        /// Ondeta
        if (messageHandler.client.getHabbo().getHabboStats().cache.containsKey(OndeTaCommand.FURNIDATA_KEY)) {
            messageHandler.isCancelled = true;
            final Room room = messageHandler.client.getHabbo().getHabboInfo().getCurrentRoom();
            if (room != null) {
                final int itemId = messageHandler.packet.readInt();
                final HabboItem item = room.getHabboItem(itemId);

                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement statement = connection.prepareStatement("SELECT page_id,item_ids,(SELECT caption FROM catalog_pages WHERE id = page_id) as pagename FROM catalog_items WHERE item_ids = ?")) {
                     statement.setInt(1, item.getBaseItem().getId());
                    try (ResultSet set = statement.executeQuery()) {
                        while (set.next()) {
                            messageHandler.client.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_ondeta.2").replace("%pagename%", set.getString("pagename")));
                        }
                    }

                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }

            }
        }

        /// Wired
        WiredHandler.handle(WiredTriggerType.STATE_CHANGED_DISTANTE, messageHandler.client.getHabbo().getRoomUnit(), messageHandler.client.getHabbo().getHabboInfo().getCurrentRoom(), null);

        /// Editar Item
        if (messageHandler.client.getHabbo().getHabboStats().cache.containsKey("editaritem")) {
            messageHandler.isCancelled = true;
            final Room room = messageHandler.client.getHabbo().getHabboInfo().getCurrentRoom();
            if (room != null) {
                final int itemId = messageHandler.packet.readInt();
                final HabboItem item = room.getHabboItem(itemId);
                try {
                    PHBPlugin.sendWSForUser(new EditarItemComposer(item.getBaseItem().getId()), messageHandler.client.getHabbo());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                //messageHandler.client.getHabbo().getHabboStats().cache.remove("editaritem");
            }
        }
    }
}


