package com.eu.habbo.phbplugin.composers.outgoing;

import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.MessageComposer;
import com.eu.habbo.phbplugin.PHBPlugin;

public class RoomUserNameChangedComposerPlugin extends MessageComposer
{
    private final int userId;
    private final int roomId;
    private final String name;
    
    public RoomUserNameChangedComposerPlugin(final Habbo habbo) {
        this(habbo, false);
    }
    
    public RoomUserNameChangedComposerPlugin(final Habbo habbo, final boolean includePrefix) {
        this.userId = habbo.getHabboInfo().getId();
        this.roomId = habbo.getRoomUnit().getId();
        this.name = PHBPlugin.obterNick(habbo, includePrefix);
    }
    
    public RoomUserNameChangedComposerPlugin(final int userId, final int roomId, final String name) {
        this.userId = userId;
        this.roomId = roomId;
        this.name = name;
    }
    
    protected ServerMessage composeInternal() {
        this.response.init(2182);
        this.response.appendInt(Integer.valueOf(this.userId));
        this.response.appendInt(Integer.valueOf(this.roomId));
        this.response.appendString(this.name);
        return this.response;
    }
}