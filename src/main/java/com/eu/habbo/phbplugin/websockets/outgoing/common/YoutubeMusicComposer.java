package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class YoutubeMusicComposer extends OutgoingWebMessage {
    public YoutubeMusicComposer(String titulo, String id) {
        super("video_phb");
        this.data.add("titulo", new JsonPrimitive(titulo));
        this.data.add("video_id", new JsonPrimitive(id));
    }
}