package com.eu.habbo.phbplugin.override_packets.incoming;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.interactions.InteractionPostIt;
import com.eu.habbo.habbohotel.permissions.Permission;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.incoming.MessageHandler;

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
