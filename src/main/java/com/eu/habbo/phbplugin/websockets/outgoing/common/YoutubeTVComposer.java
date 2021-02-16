package com.eu.habbo.phbplugin.websockets.outgoing.common;

import com.google.gson.JsonPrimitive;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;

public class YoutubeTVComposer extends OutgoingWebMessage {

    public YoutubeTVComposer(int itemId, String videoId) {
        super("youtube_tv");
        this.data.add("itemId", new JsonPrimitive(itemId));
        this.data.add("videoId", new JsonPrimitive(videoId));
    }
}
