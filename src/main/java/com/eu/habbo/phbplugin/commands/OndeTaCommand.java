package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.users.UserExitRoomEvent;

public class OndeTaCommand extends Command implements EventListener
{
    public static String FURNIDATA_KEY;

    public OndeTaCommand(final String permission, final String[] keys) {
        super(permission, keys);
        Emulator.getPluginManager().registerEvents((HabboPlugin) PHBPlugin.INSTANCE, (EventListener)this);
    }

    public boolean handle(final GameClient gameClient, final String[] strings) throws Exception {
        if (gameClient.getHabbo().getHabboStats().cache.containsKey((Object) OndeTaCommand.FURNIDATA_KEY)) {
            gameClient.getHabbo().getHabboStats().cache.remove((Object) OndeTaCommand.FURNIDATA_KEY);
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_ondeta.disabled"));
        }
        else {
            gameClient.getHabbo().getHabboStats().cache.put(OndeTaCommand.FURNIDATA_KEY, (Object)true);
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_ondeta.1"));
        }
        return true;
    }

    @EventHandler
    public static void onUserExitRoomEvent(final UserExitRoomEvent event) {
        event.habbo.getHabboStats().cache.remove((Object) OndeTaCommand.FURNIDATA_KEY);
    }

    static {
        OndeTaCommand.FURNIDATA_KEY = "ondeta.ison";
    }
}
