package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;

public class ToTieCommand extends Command
{
    public ToTieCommand() {
        super("cmd_tie", Emulator.getTexts().getValue("commands.cmd_tie.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
        if (strings.length >= 2) {
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
            if (habbo != null) {

                        if(habbo.getRoomUnit().canWalk() == true) {
                            habbo.getRoomUnit().setCanWalk(false);

                            if (habbo.getHabboInfo().getRiding() == null)
                                habbo.getHabboInfo().getCurrentRoom().makeSit(habbo);

                            room.giveEffect(habbo, Emulator.getConfig().getInt("phbplugin.cmd_tie.enable", 995), -1);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.text.cmd_tie.tying").replace("%username%", habbo.getHabboInfo().getUsername()));
                        }
                        else {
                            habbo.getRoomUnit().setCanWalk(true);

                            if (habbo.getHabboInfo().getRiding() == null)
                                habbo.getHabboInfo().getCurrentRoom().makeStand(habbo);

                            room.giveEffect(habbo, 0, -1);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.text.cmd_tie.untying").replace("%username%", habbo.getHabboInfo().getUsername()));
                        }
            }
        }
        return true;
    }
}