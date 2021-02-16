package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.events.users.UserExitRoomEvent;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.Emulator;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.habbohotel.commands.Command;

public class FurniDataCommand extends Command implements EventListener
{
    public static String FURNIDATA_KEY;

    public FurniDataCommand(final String permission, final String[] keys) {
        super(permission, keys);
        Emulator.getPluginManager().registerEvents((HabboPlugin) PHBPlugin.INSTANCE, (EventListener)this);
    }

    public boolean handle(final GameClient gameClient, final String[] strings) throws Exception {
        if (gameClient.getHabbo().getHabboStats().cache.containsKey((Object)FurniDataCommand.FURNIDATA_KEY)) {
            gameClient.getHabbo().getHabboStats().cache.remove((Object)FurniDataCommand.FURNIDATA_KEY);
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("furnidata.cmd_furnidata.off"));
        }
        else {
            gameClient.getHabbo().getHabboStats().cache.put(FurniDataCommand.FURNIDATA_KEY, (Object)true);
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("furnidata.cmd_furnidata.on"));
        }
        return true;
    }

    @EventHandler
    public static void onUserExitRoomEvent(final UserExitRoomEvent event) {
        event.habbo.getHabboStats().cache.remove((Object)FurniDataCommand.FURNIDATA_KEY);
    }

    static {
        FurniDataCommand.FURNIDATA_KEY = "furnidata.ison";
    }
}
