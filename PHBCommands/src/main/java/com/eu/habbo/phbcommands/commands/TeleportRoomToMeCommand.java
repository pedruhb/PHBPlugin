package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomTile;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUnitOnRollerComposer;

public class TeleportRoomToMeCommand extends Command {
    public TeleportRoomToMeCommand() {
        super("cmd_tproom", Emulator.getTexts().getValue("commands.cmd_tproom.keys").split(";"));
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
                        gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.text.cmd_tproom.success"));
                    }
                }
                return true;
            }
}
