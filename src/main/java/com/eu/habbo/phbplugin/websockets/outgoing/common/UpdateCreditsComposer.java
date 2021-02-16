package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.google.gson.JsonPrimitive;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;

public class UpdateCreditsComposer extends OutgoingWebMessage {
    public UpdateCreditsComposer(int credits) {
        super("update_credits");
        this.data.add("credits", new JsonPrimitive(credits));
    }
}
