package com.eu.habbo.phbsockets.websockets.outgoing.common;

import com.eu.habbo.phbsockets.websockets.outgoing.OutgoingWebMessage;
import com.google.gson.JsonPrimitive;

public class YoutubeMusicComposer extends OutgoingWebMessage {
    public YoutubeMusicComposer(String titulo, String id) {
        super("youtube_music");
        this.data.add("titulo", new JsonPrimitive(titulo));
        this.data.add("video_id", new JsonPrimitive(id));
    }
}