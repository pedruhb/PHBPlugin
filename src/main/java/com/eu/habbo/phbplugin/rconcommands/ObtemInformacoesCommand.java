package com.eu.habbo.phbplugin.rconcommands;

import com.eu.habbo.Emulator;
import com.eu.habbo.messages.rcon.RCONMessage;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import java.util.HashMap;
import java.util.Map;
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
        String uptime = day + (day > 1 ? " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.dia")+"s " : " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.dia")+" ") + hours + (hours > 1 ? " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.hora")+"s " : " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.hora")+", ") + minute + (minute > 1 ? " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.minuto")+"s, " : " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.minuto")+", ") + second + (second > 1 ? " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.segundo")+"s!" : " "+Emulator.getTexts().getValue("commands.text.cmd_about.uptime.segundo"));

        JsonObject result = new JsonObject();
        result.add("onlines", new JsonPrimitive(Emulator.getGameEnvironment().getHabboManager().getOnlineCount()));
        result.add("pico", new JsonPrimitive(PHBPlugin.INSTANCE.MaxUsersOn));
        result.add("versaoEmu", new JsonPrimitive(Emulator.version));
        result.add("versaoPlugin", new JsonPrimitive(PHBPlugin.INSTANCE.PHBPluginVersion));
        result.add("uptime", new JsonPrimitive(uptime));

        this.message = result.toString();
    }

    static class JsonRecebido {
    }
}