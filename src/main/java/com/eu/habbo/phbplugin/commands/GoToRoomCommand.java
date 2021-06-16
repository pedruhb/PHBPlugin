package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;

public class GoToRoomCommand extends Command
{
    public GoToRoomCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        if (strings.length >= 2) {

            Room room = Emulator.getGameEnvironment().getRoomManager().getRoom(Integer.valueOf(strings[1]));

            if(room == null){
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_goto.invalido"));
                return true;
            }

            gameClient.getHabbo().goToRoom(room.getId());

        }
        return true;
    }
}