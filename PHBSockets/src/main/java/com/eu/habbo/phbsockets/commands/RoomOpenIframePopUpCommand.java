package com.eu.habbo.phbsockets.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbsockets.websockets.PHBWebSocket;
import com.eu.habbo.phbsockets.websockets.outgoing.common.OpenUrlComposer;

public class RoomOpenIframePopUpCommand extends Command {
    public RoomOpenIframePopUpCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_roomiframe.error"));
            return false;
        }

        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();

        if(!room.hasRights(gameClient.getHabbo())) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_roomiframe.owner"));
            return false;
        }

        if (strings[1].contains("https://") || strings[1].contains("https://")) {
            for (Habbo habbo : gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbos()) {
                PHBWebSocket.sendWSForUser(new OpenUrlComposer(strings[1], "popup"), habbo);
            }
        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_roomiframe.error"));
        }
        return true;

    }
}