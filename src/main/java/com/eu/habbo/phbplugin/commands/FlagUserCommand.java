package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.users.UserDataComposer;

public class FlagUserCommand extends Command
{
    public FlagUserCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        if (strings.length >= 2) {
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
            if (habbo != null) {
                if (habbo != gameClient.getHabbo()) {
                    habbo.getHabboStats().allowNameChange = !habbo.getHabboStats().allowNameChange;
                    habbo.getClient().sendResponse(new UserDataComposer(habbo));
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_flaguser.ok.client"));
                    habbo.whisper(Emulator.getTexts().getValue("commands.texts.cmd_flaguser.ok.target"));
                    return true;
                } else {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_flaguser.error.isyou"));
                }
            } else {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_flaguser.error.user"));
            }
        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_flaguser.error.params"));
        }
        return true;
    }
}