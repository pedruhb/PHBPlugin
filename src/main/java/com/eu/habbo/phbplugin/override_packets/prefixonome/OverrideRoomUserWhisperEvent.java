package com.eu.habbo.phbplugin.override_packets.prefixonome;

import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.modtool.ScripterManager;
import com.eu.habbo.plugin.Event;
import com.eu.habbo.plugin.events.users.UserTalkEvent;
import com.eu.habbo.habbohotel.rooms.RoomChatType;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.RoomChatMessage;
import com.eu.habbo.messages.incoming.MessageHandler;

public class OverrideRoomUserWhisperEvent extends MessageHandler
{
    public void handle() throws Exception {
        final Room room = this.client.getHabbo().getHabboInfo().getCurrentRoom();
        if (room == null) {
            return;
        }
        final RoomChatMessage chatMessage = new RoomChatMessage((MessageHandler)this);
        if (chatMessage.getMessage().length() <= RoomChatMessage.MAXIMUM_LENGTH) {
            if (!this.client.getHabbo().getHabboStats().allowTalk() || chatMessage.getTargetHabbo() == null) {
                return;
            }
            if (Emulator.getPluginManager().fireEvent((Event)new UserTalkEvent(this.client.getHabbo(), chatMessage, RoomChatType.WHISPER)).isCancelled()) {
                return;
            }
            final VipUtils vip = new VipUtils(room);
            vip.talk(this.client.getHabbo(), chatMessage, RoomChatType.WHISPER, false);
            if (RoomChatMessage.SAVE_ROOM_CHATS) {
                Emulator.getThreading().run((Runnable)chatMessage);
            }
        }
        else {
            final String reportMessage = Emulator.getTexts().getValue("scripter.warning.chat.length").replace("%username%", this.client.getHabbo().getHabboInfo().getUsername()).replace("%length%", chatMessage.getMessage().length() + "");
            ScripterManager.scripterDetected(this.client, reportMessage);
            Emulator.getLogging().logUserLine((Object)reportMessage);
        }
    }
}
