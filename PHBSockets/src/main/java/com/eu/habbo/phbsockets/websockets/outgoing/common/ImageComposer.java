package com.eu.habbo.phbsockets.websockets.outgoing.common;

import com.eu.habbo.phbsockets.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class ImageComposer extends OutgoingWebMessage {
    public ImageComposer(String link) {
        super("image_phb");
        this.data.add("link", new JsonPrimitive(link));
    }
}