package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessage;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.rooms.RoomTile;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboGender;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUnitOnRollerComposer;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserTalkComposer;
import com.eu.habbo.phbplugin.PHBPlugin;

public class TeleportRoomToMeCommand extends Command {
    public TeleportRoomToMeCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
                Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
                if (room != null) {
                    RoomTile tile = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getLayout().getTileInFront(gameClient.getHabbo().getRoomUnit().getCurrentLocation(), gameClient.getHabbo().getRoomUnit().getBodyRotation().getValue());
                    if (tile != null && tile.isWalkable()) {

                        for (Habbo roomuser : gameClient.getHabbo().getClient().getHabbo().getHabboInfo().getCurrentRoom().getHabbos()) {
                           if(roomuser != gameClient.getHabbo()){
                               room.giveEffect(roomuser, 0, -1);
                               roomuser.getHabboInfo().getCurrentRoom().sendComposer(new RoomUnitOnRollerComposer(roomuser.getRoomUnit(), tile, roomuser.getHabboInfo().getCurrentRoom()).compose());
                           }
                        }
                        gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_tproom.success"));
                    }
                }
                return true;
            }
}
