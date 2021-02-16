package com.eu.habbo.phbplugin.websockets.incoming.common;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.websockets.WebSocketManager;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.incoming.IncomingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.MencaoComposer;

public class ResponderUser extends IncomingWebMessage<ResponderUser.JSONResponderUser> {

    public ResponderUser() {
        super(JSONResponderUser.class);
    }

    @Override
    public void handle(WebSocketClient client, JSONResponderUser message) {

        OutgoingWebMessage enviar = new MencaoComposer("@"+message.username+" "+message.text, client.getHabbo().getHabboInfo().getUsername(),client.getHabbo().getRoomUnit().getId());

        Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(message.username);

        if (habbo == null || !habbo.isOnline()) {
            client.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.useroff"));
        } else if (habbo.getHabboInfo().getId() == client.getHabbo().getHabboInfo().getId()) {
            client.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.auto"));
        } else {
            WebSocketClient wsClient = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(habbo.getHabboInfo().getId());
            if(wsClient != null) {
                client.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.responder").replace("%username%", habbo.getHabboInfo().getUsername()));
                wsClient.sendMessage(enviar);
            } else {
                habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.nows").replace("%username%", client.getHabbo().getHabboInfo().getUsername()).replace("%mensagem%", message.text));
            }
        }

    }

    static class JSONResponderUser {
        String username;
        String text;
    }
}
