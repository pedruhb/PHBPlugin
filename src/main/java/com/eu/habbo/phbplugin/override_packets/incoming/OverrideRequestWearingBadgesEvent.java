package com.eu.habbo.phbplugin.override_packets.incoming;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.inventory.BadgesComponent;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.messages.outgoing.users.UserBadgesComposer;
import com.eu.habbo.phbplugin.websockets.PHBWebSocket;
import com.eu.habbo.phbplugin.websockets.outgoing.common.UserClickEvent;

public class OverrideRequestWearingBadgesEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        int userId = this.packet.readInt();
        Habbo habbo = Emulator.getGameServer().getGameClientManager().getHabbo(userId);

        if (habbo == null || habbo.getHabboInfo() == null || habbo.getInventory() == null || habbo.getInventory().getBadgesComponent() == null)
            this.client.sendResponse(new UserBadgesComposer(BadgesComponent.getBadgesOfflineHabbo(userId), userId));
        else {
            this.client.sendResponse(new UserBadgesComposer(habbo.getInventory().getBadgesComponent().getWearingBadges(), habbo.getHabboInfo().getId()));

            if(habbo.getHabboInfo().getCurrentRoom() == null)
                return;

            if(this.client.getHabbo() == null)
                return;

            if(this.client.getHabbo().getHabboInfo().getCurrentRoom() == null)
                return;

            if(habbo.getHabboInfo().getCurrentRoom().getId() == this.client.getHabbo().getHabboInfo().getCurrentRoom().getId()) {
                Boolean isme = false;
                if (this.client.getHabbo().getHabboInfo().getId() == habbo.getHabboInfo().getId())
                    isme = true;
                PHBWebSocket.sendWSForUser(new UserClickEvent(habbo.getHabboInfo().getUsername(), habbo.getHabboInfo().getGender().toString(), isme), this.client.getHabbo());
            }
        }
    }
}
