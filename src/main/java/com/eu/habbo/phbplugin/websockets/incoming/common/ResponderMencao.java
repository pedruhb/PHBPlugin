package com.eu.habbo.phbplugin.websockets.incoming.common;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.incoming.IncomingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.YoutubeTVComposer;

public class ResponderMencao extends IncomingWebMessage<ResponderMencao.JSONResponderMencao> {

    public ResponderMencao() {
        super(JSONResponderMencao.class);
    }

    @Override
    public void handle(WebSocketClient client, JSONResponderMencao message) {
        if(!client.getHabbo().getRoomUnit().getRoom().hasRights(client.getHabbo()))
            return;

        Habbo habbo2 = Emulator.getGameEnvironment().getHabboManager().getHabbo(message.user);
        if (client.getHabbo() != null) {
            client.getHabbo().getHabboStats().cache.put("respondermencao", message.user);
            client.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.responder.ok").replace("%username%",  message.user));
        } else {
            client.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.responder.error").replace("%username%",  message.user));
        }

    }

    static class JSONResponderMencao {
        String user;
    }
}
