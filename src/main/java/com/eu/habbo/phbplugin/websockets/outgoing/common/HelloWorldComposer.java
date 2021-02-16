package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class HelloWorldComposer extends OutgoingWebMessage {

    public HelloWorldComposer(Habbo user) {
        super("helloworld");
        this.data.add("phb", new JsonPrimitive("lindo"));
        this.data.add("username", new JsonPrimitive(user.getHabboInfo().getUsername()));
    }
}