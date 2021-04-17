package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class ShowOnlinesCommand extends Command {
    public ShowOnlinesCommand(String permission, String[] keys) {
        super(permission, keys);
    }
    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_onlines").replace("%users%", Emulator.getGameEnvironment().getHabboManager().getOnlineCount()+""));
            return true;
    }
}