package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomState;

public class CloseRoomCommand extends Command {
    public CloseRoomCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();

        room.setState(RoomState.LOCKED);
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_fecharquarto.ok"));

        return true;
    }
}


