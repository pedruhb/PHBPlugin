package com.eu.habbo.phbrconcommands.rconcommands;

import com.eu.habbo.Emulator;
import com.eu.habbo.messages.rcon.RCONMessage;
import com.eu.habbo.phbrconcommands.PHBPlugin;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import java.util.concurrent.TimeUnit;

public class ObtemInformacoesCommand extends RCONMessage<ObtemInformacoesCommand.JsonRecebido> {

    public ObtemInformacoesCommand() {
        super(JsonRecebido.class);
    }

    @Override
    public void handle(Gson gson, JsonRecebido object) {

        int seconds = Emulator.getIntUnixTimestamp() - Emulator.getTimeStarted();
        int day = (int) TimeUnit.SECONDS.toDays(seconds);
        long hours = TimeUnit.SECONDS.toHours(seconds) - (day * 24);
        long minute = TimeUnit.SECONDS.toMinutes(seconds) - (TimeUnit.SECONDS.toHours(seconds) * 60);
        long second = TimeUnit.SECONDS.toSeconds(seconds) - (TimeUnit.SECONDS.toMinutes(seconds) * 60);
        String uptime = day + (day > 1 ? " " +
                " " + Emulator.getTexts().getValue("rconcommands.uptime.day") + "s " : " " + "") + hours + (hours > 1 ? " " +
                " " + Emulator.getTexts().getValue("rconcommands.uptime.hour") + "s " : "" +
                " " + Emulator.getTexts().getValue("rconcommands.uptime.hour") + ", ") + minute + (minute > 1 ? " " +
                " " + Emulator.getTexts().getValue("rconcommands.uptime.minute") + "s, " : "" +
                " " + Emulator.getTexts().getValue("rconcommands.uptime.minute") + ", ") + second + (second > 1 ? "" +
                " " + Emulator.getTexts().getValue("rconcommands.uptime.second") + "s!" : "" +
                " " + Emulator.getTexts().getValue("rconcommands.uptime.second"));

        JsonObject result = new JsonObject();
        result.add("onlines", new JsonPrimitive(Emulator.getGameEnvironment().getHabboManager().getOnlineCount()));
        result.add("versaoEmu", new JsonPrimitive(Emulator.version));
        result.add("uptime", new JsonPrimitive(uptime));

        this.message = result.toString();
    }

    static class JsonRecebido {
    }
}