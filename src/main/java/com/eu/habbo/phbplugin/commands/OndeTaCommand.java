package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.users.UserExitRoomEvent;

public class OndeTaCommand extends Command implements EventListener
{
    public OndeTaCommand(final String permission, final String[] keys) {
        super(permission, keys);
        Emulator.getPluginManager().registerEvents(PHBPlugin.INSTANCE, this);
    }

    public boolean handle(final GameClient gameClient, final String[] strings) throws Exception {
        if (gameClient.getHabbo().getHabboStats().cache.containsKey("ondeta_cmd")) {
            gameClient.getHabbo().getHabboStats().cache.remove("ondeta_cmd");
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_ondeta.disabled"));
        }
        else {
            gameClient.getHabbo().getHabboStats().cache.put("ondeta_cmd", true);
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_ondeta.1"));
        }
        return true;
    }

    @EventHandler
    public static void onUserExitRoomEvent(final UserExitRoomEvent event) {
        event.habbo.getHabboStats().cache.remove("ondeta_cmd");
    }

}
