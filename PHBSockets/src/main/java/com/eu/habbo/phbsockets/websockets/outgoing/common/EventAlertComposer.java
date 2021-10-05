package com.eu.habbo.phbsockets.websockets.outgoing.common;

import com.eu.habbo.phbsockets.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class EventAlertComposer extends OutgoingWebMessage {

    public EventAlertComposer(String roomName, String userName, String userLook, Integer roomId) {
        super("event_alert");
        this.data.add("evento", new JsonPrimitive(roomName));
        this.data.add("usuario", new JsonPrimitive(userName));
        this.data.add("roomid", new JsonPrimitive(roomId));
        this.data.add("user_look", new JsonPrimitive(userLook));
    }
}