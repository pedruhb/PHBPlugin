package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class PingComposer extends OutgoingWebMessage {
    public PingComposer(String message) {
        super("ping");
        this.data.add("message", new JsonPrimitive(message));
    }
}
