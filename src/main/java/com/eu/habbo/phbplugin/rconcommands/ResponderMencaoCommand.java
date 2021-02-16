package com.eu.habbo.phbplugin.rconcommands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.rcon.RCONMessage;
import com.google.gson.Gson;

public class ResponderMencaoCommand extends RCONMessage<ResponderMencaoCommand.JSONResponderMencao> {

    public  ResponderMencaoCommand() {
        super(JSONResponderMencao.class);
    }

    @Override
    public void handle(Gson gson, JSONResponderMencao object) {

        Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(object.user_id);


        if (habbo != null) {
            if (habbo != null) {
                habbo.getHabboStats().cache.put("respondermencao", object.user_responder);
                habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.responder.ok").replace("%username%", object.user_responder));
            } else {
                habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.responder.error").replace("%username%", object.user_responder));
            }
        }

        this.message = "ok";
    }

    static class JSONResponderMencao {
        int user_id;
        String user_responder;
    }
}