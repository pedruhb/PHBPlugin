package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;

public class AmarrarCommand extends Command
{
    public AmarrarCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
        if (strings.length >= 2) {
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
            if (habbo != null) {
                if (habbo != gameClient.getHabbo()) {

                        if(habbo.getRoomUnit().canWalk() == true) {
                            habbo.getRoomUnit().setCanWalk(false);

                            if (habbo.getHabboInfo().getRiding() == null)
                                habbo.getHabboInfo().getCurrentRoom().makeSit(gameClient.getHabbo());

                            room.giveEffect(habbo, 995, -1);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_amarrar.amarrando").replace("%username%", habbo.getHabboInfo().getUsername()));
                        }
                        else {
                            habbo.getRoomUnit().setCanWalk(true);

                            if (habbo.getHabboInfo().getRiding() == null)
                                habbo.getHabboInfo().getCurrentRoom().makeStand(gameClient.getHabbo());

                            room.giveEffect(habbo, 0, -1);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_amarrar.desamarrando").replace("%username%", habbo.getHabboInfo().getUsername()));
                        }
                }
            }
        }
        return true;
    }
}