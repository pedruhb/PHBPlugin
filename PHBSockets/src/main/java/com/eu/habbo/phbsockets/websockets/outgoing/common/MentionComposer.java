package com.eu.habbo.phbsockets.websockets.outgoing.common;

import com.eu.habbo.phbsockets.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class MentionComposer extends OutgoingWebMessage {
    public MentionComposer(String mensagem, String remetente, Integer quarto) {
        super("mencao");
        this.data.add("mensagem", new JsonPrimitive(mensagem));
        this.data.add("remetente", new JsonPrimitive(remetente));
        this.data.add("quarto", new JsonPrimitive(quarto));
    }
}