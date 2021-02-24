package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.websockets.outgoing.common.VideoComposer;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class CholaMaisCommand extends Command {
    public CholaMaisCommand() {
        super(null, Emulator.getTexts().getValue("commands.keys.cmd_cholamais").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {
        String videosId[] = {"peA6xbaBMBk","sAVzp24d-w8", "iqhJWX72Y5U"};
        int randomIndex = (int)(Math.random()*videosId.length);
        String randomElement = videosId[randomIndex];
        PHBPlugin.sendWSForUser(new VideoComposer("youtube", randomElement), gameClient.getHabbo());
        return true;
    }
}
