package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomState;

public class CloseRoomCommand extends Command {
    public CloseRoomCommand() {
        super("cmd_closeroom", Emulator.getTexts().getValue("commands.cmd_closeroom.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();

        room.setState(RoomState.LOCKED);
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_closeroom.ok"));

        return true;
    }
}


