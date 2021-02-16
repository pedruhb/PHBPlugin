package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class ExitRoomComposer extends OutgoingWebMessage {

    public ExitRoomComposer() {
        super("exit_room");
    }
}