package com.eu.habbo.phbplugin.composers.incoming;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.interactions.InteractionPostIt;
import com.eu.habbo.habbohotel.permissions.Permission;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.incoming.MessageHandler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OverrideRoomPickupItemEvent extends MessageHandler {
    public void handle() throws Exception {
        int unknown = this.packet.readInt();
        int itemId = this.packet.readInt();

        Room room = this.client.getHabbo().getHabboInfo().getCurrentRoom();

        if (room == null)
            return;

        HabboItem item = room.getHabboItem(itemId);

        if (item == null)
            return;

        if (item instanceof InteractionPostIt)
            return;


        /// Check Login Staff
        if (this.client.getHabbo().getHabboInfo().getRank().getPermissions().get("cmd_loginstaff").setting == PermissionSetting.ALLOWED) {
            if(!this.client.getHabbo().getHabboStats().cache.containsKey("loginstaff")) {
                this.client.getHabbo().whisper("Login Staff????");
                return;
            }
        }

        if(this.client.getHabbo().getHabboStats().cache.containsKey("ViewInventoryCommand")){
            this.client.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_inv.onpickitem"));
            return;
        }

        if (item.getUserId() == this.client.getHabbo().getHabboInfo().getId()) {
            room.pickUpItem(item, this.client.getHabbo());
        } else {

            if (room.hasRights(this.client.getHabbo())) {
                if (this.client.getHabbo().hasPermission(Permission.ACC_ANYROOMOWNER) ) {
                    if (this.client.getHabbo().getHabboInfo().getRank().getPermissions().get("acc_removermobis").setting == PermissionSetting.ALLOWED) {

                        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("INSERT INTO `phbplugin_pegarmobis_logs` (`user_id`, `item_id`, `dono_item_id`, `quarto_id`, `time`) VALUES (?, ?, ?, ?, ?);")) {
                            statement.setInt(1, this.client.getHabbo().getHabboInfo().getId());
                            statement.setInt(2, item.getId());
                            statement.setInt(3, item.getUserId());
                            statement.setInt(4, room.getId());
                            statement.setInt(5, Emulator.getIntUnixTimestamp());
                            statement.executeUpdate();
                        } catch (SQLException e) {
                        }

                        item.setUserId(this.client.getHabbo().getHabboInfo().getId());

                    } else {
                        this.client.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.acc_removermobis.error"));
                        return;
                    }
                }
                room.ejectUserItem(item);
            }
        }
    }
}
