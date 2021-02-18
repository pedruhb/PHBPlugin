package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessage;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserTalkComposer;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.users.UserExitRoomEvent;
import com.eu.habbo.plugin.events.users.UserIdleEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AfkCommand extends Command implements EventListener {
    private static final HashMap<Integer, Integer> userAFKMap = new HashMap<Integer, Integer>();
    private static final HashMap<Integer, Integer> requiresUpdate = new HashMap<>();
    private static final boolean started = false;

    public AfkCommand(String permission, String[] keys) {
        super(permission, keys);
        Emulator.getPluginManager().registerEvents(PHBPlugin.INSTANCE, this);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        if (!gameClient.getHabbo().getRoomUnit().isIdle()) {
            afk(gameClient.getHabbo());
        }

        return true;
    }

    private static void afk(Habbo habbo) {

        String[] AfkEnable = Emulator.getConfig().getValue("commands.afk.enable").split(";");
        if (AfkEnable.length > 0) {
            habbo.getRoomUnit().getRoom().giveEffect(habbo, Integer.valueOf(AfkEnable[Emulator.getRandom().nextInt(AfkEnable.length)]), -1);
            habbo.getRoomUnit().getRoom().giveEffect(habbo, Integer.valueOf(AfkEnable[Emulator.getRandom().nextInt(AfkEnable.length)]), -1);

        }

        habbo.getHabboInfo().getCurrentRoom().idle(habbo);
        userAFKMap.put(habbo.getHabboInfo().getId(), Emulator.getIntUnixTimestamp());
        requiresUpdate.put(habbo.getHabboInfo().getId(), Emulator.getIntUnixTimestamp() + 60);
    }

    private static void back(Habbo habbo) {
        if (userAFKMap.containsKey(habbo.getHabboInfo().getId())) {
            int effect = 0;
            habbo.getHabboInfo().getCurrentRoom().giveEffect(habbo, effect, -1);
            //habbo.talk(Emulator.getTexts().getValue("fun.cmd_afk.back").replace("%username%", habbo.getHabboInfo().getUsername()));
            habbo.getHabboInfo().getCurrentRoom().unIdle(habbo);
            userAFKMap.remove(habbo.getHabboInfo().getId());
            requiresUpdate.remove(habbo.getHabboInfo().getId());
        }
    }

    @EventHandler
    public static void onUserExitRoomEvent(UserExitRoomEvent event) {
        userAFKMap.remove(event.habbo.getHabboInfo().getId());
        requiresUpdate.remove(event.habbo.getHabboInfo().getId());
    }

    @EventHandler
    public static void onUserIdleEvent(UserIdleEvent event) {
        if (event.reason == UserIdleEvent.IdleReason.TIMEOUT) {
            afk(event.habbo);
        } else if (!event.idle) {
            back(event.habbo);
        }
    }
}