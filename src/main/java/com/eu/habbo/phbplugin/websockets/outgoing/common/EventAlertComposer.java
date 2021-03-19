package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class EventAlertComposer extends OutgoingWebMessage {

    public EventAlertComposer(String titulo, String subtitulo, String evento, String username, Integer roomid, String look) {
        super("event_alert");
        this.data.add("titulo", new JsonPrimitive(titulo));
        this.data.add("subtitulo", new JsonPrimitive(subtitulo));
        this.data.add("evento", new JsonPrimitive(evento));
        this.data.add("usuario", new JsonPrimitive(username));
        this.data.add("roomid", new JsonPrimitive(roomid));
        this.data.add("user_look", new JsonPrimitive(look));
    }
}