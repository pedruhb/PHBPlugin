package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomState;

public class OpenRoomCommand extends Command {
    public OpenRoomCommand() {
        super("cmd_openroom", Emulator.getTexts().getValue("commands.cmd_openroom.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();

        room.setState(RoomState.OPEN);
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_openroom.ok"));

        return true;
    }
}


