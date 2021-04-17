package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.websockets.PHBWebSocket;
import com.eu.habbo.phbplugin.websockets.outgoing.common.ImageComposer;

public class HotelImageSocketCommand extends Command {
    public HotelImageSocketCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.description.cmd_roomimage.error"));
            return false;
        }
        String imageLink = strings[1].replace("http://", "https://");
        PHBWebSocket.sendWSForAll(new ImageComposer(imageLink));
        return true;
    }
}


