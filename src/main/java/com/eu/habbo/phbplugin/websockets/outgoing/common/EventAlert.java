package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.google.gson.JsonPrimitive;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;

public class EventAlert extends OutgoingWebMessage {

    public EventAlert(String titulo, String subtitulo, String evento, String username, Integer roomid) {
        super("event_alert");

        this.data.add("titulo", new JsonPrimitive(titulo));
        this.data.add("subtitulo", new JsonPrimitive(subtitulo));
        this.data.add("evento", new JsonPrimitive(evento));
        this.data.add("usuario", new JsonPrimitive(username));
        this.data.add("roomid", new JsonPrimitive(roomid));

    }
}