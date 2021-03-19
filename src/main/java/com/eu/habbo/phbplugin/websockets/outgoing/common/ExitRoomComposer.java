package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;

public class ExitRoomComposer extends OutgoingWebMessage {
    public ExitRoomComposer() {
        super("exit_room");
    }
}