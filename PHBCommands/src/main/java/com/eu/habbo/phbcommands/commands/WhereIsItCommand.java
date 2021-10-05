package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbcommands.Main;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.users.UserExitRoomEvent;

public class WhereIsItCommand extends Command implements EventListener
{
    public WhereIsItCommand() {
        super("cmd_whereisit", Emulator.getTexts().getValue("commands.cmd_whereisit.keys").split(";"));
        Emulator.getPluginManager().registerEvents(Main.INSTANCE, this);
    }

    public boolean handle(final GameClient gameClient, final String[] strings) throws Exception {
        if (gameClient.getHabbo().getHabboStats().cache.containsKey("whereisit")) {
            gameClient.getHabbo().getHabboStats().cache.remove("whereisit");
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_whereisit.disabled"));
        }
        else {
            gameClient.getHabbo().getHabboStats().cache.put("whereisit", true);
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_whereisit.how"));
        }
        return true;
    }

    @EventHandler
    public static void onUserExitRoomEvent(final UserExitRoomEvent event) {
        event.habbo.getHabboStats().cache.remove("whereisit");
    }

}
