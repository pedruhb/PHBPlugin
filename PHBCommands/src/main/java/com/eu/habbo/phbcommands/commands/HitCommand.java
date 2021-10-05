package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;

public class HitCommand extends Command
{
    public HitCommand() {
        super("cmd_hit", Emulator.getTexts().getValue("commands.cmd_hit.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
        if (strings.length >= 2) {
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
            if (habbo != null) {
                if (habbo != gameClient.getHabbo()) {
                    if (habbo.getRoomUnit().getCurrentLocation().distance(gameClient.getHabbo().getRoomUnit().getCurrentLocation()) <= 1.5) {

                            habbo.talk(Emulator.getTexts().getValue("commands.text.cmd_hit.1").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.text.cmd_hit.2").replace("%username%", habbo.getHabboInfo().getUsername()));

                    }
                    else {
                        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_hit.error"));
                    }
                }
            }
        }

        return true;
    }
}