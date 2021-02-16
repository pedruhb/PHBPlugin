package com.eu.habbo.phbplugin.websockets.incoming.common;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomTile;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.rooms.ForwardToRoomComposer;
import com.eu.habbo.messages.outgoing.rooms.HideDoorbellComposer;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.incoming.IncomingWebMessage;

public class IrQuartoEvent extends IncomingWebMessage<IrQuartoEvent.JSONIrQuarto> {

    public IrQuartoEvent() {
        super(JSONIrQuarto.class);
    }

    @Override
    public void handle(WebSocketClient client, JSONIrQuarto message) {

        Room room = Emulator.getGameEnvironment().getRoomManager().loadRoom(message.roomid);

        /*f (room != null) {
            if (client.getHabbo().getHabboInfo().getCurrentRoom() != null) {
                Emulator.getGameEnvironment().getRoomManager().leaveRoom(client.getHabbo(), client.getHabbo().getHabboInfo().getCurrentRoom());
            }

            client.getHabbo().getClient().sendResponse(new ForwardToRoomComposer(message.roomid));
            Emulator.getGameEnvironment().getRoomManager().enterRoom(client.getHabbo(), message.roomid, "", true);

        } else {
            return;
        }
        */

        client.getHabbo().goToRoom(room.getId());

       // client.getHabbo().getClient().sendResponse(new ForwardToRoomComposer(room.getId()));
        //Emulator.getGameEnvironment().getRoomManager().enterRoom(client.getHabbo(), room.getId(), "", true);

    }

    static class JSONIrQuarto {
        Integer roomid;
    }
}
