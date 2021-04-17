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

public class CoronaVirusCommand extends Command {
    public CoronaVirusCommand(String permission, String[] keys) {
        super(permission, keys);
    }
    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        HttpURLConnection con = null;
        try {
            URL url = new URL(Emulator.getConfig().getValue("phbplugin.cmd_covid.api_url"));
            con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.connect();
            InputStream inStream = con.getInputStream();
            String jsonObtido = new Scanner(inStream, "UTF-8").useDelimiter("\\Z").next();
            JsonObject jsonObject = new Gson().fromJson(jsonObtido, JsonObject.class);
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_covid.title"));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_covid.casos").replace("%valor%", jsonObject.getAsJsonObject("data").get("confirmed").toString()));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_covid.recuperados").replace("%valor%", jsonObject.getAsJsonObject("data").get("recovered").toString()));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_covid.mortes").replace("%valor%", jsonObject.getAsJsonObject("data").get("deaths").toString()));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_covid.fim"));
        } catch (Exception e) {
            e.printStackTrace();
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_covid.api_error"));
            return true;
        } finally {
            if (con != null)
                con.disconnect();
            return true;
        }
    }
}