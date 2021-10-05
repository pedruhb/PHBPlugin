package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;

public class GoToRoomCommand extends Command
{
    public GoToRoomCommand() {
        super("cmd_goto", Emulator.getTexts().getValue("commands.cmd_goto.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        if (strings.length >= 2) {

            Room room = Emulator.getGameEnvironment().getRoomManager().getRoom(Integer.valueOf(strings[1]));

            if(room == null){
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_goto.invalid"));
                return true;
            }

            gameClient.getHabbo().goToRoom(room.getId());

        }
        return true;
    }
}