package com.eu.habbo.phbplugin.override_packets.prefixonome;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.modtool.ScripterManager;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessage;
import com.eu.habbo.habbohotel.rooms.RoomChatType;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.plugin.Event;
import com.eu.habbo.plugin.events.users.UserTalkEvent;

public class OverrideRoomUserTalkEvent extends MessageHandler
{
    public void handle() throws Exception {

        if (this.client.getHabbo() == null) {
            return;
        }

        final Room room = this.client.getHabbo().getHabboInfo().getCurrentRoom();
        if (room == null) {
            return;
        }
        if (!this.client.getHabbo().getHabboStats().allowTalk()) {
            return;
        }
        final RoomChatMessage message = new RoomChatMessage((MessageHandler)this);

        if (message.getMessage().length() <= RoomChatMessage.MAXIMUM_LENGTH) {
            if (Emulator.getPluginManager().fireEvent((Event)new UserTalkEvent(this.client.getHabbo(), message, RoomChatType.TALK)).isCancelled()) {
                return;
            }
            final VipUtils vip = new VipUtils(room);
            vip.talk(this.client.getHabbo(), message, RoomChatType.TALK, false);
            if (!message.isCommand && RoomChatMessage.SAVE_ROOM_CHATS) {
                Emulator.getThreading().run((Runnable)message);
            }
        }
        else {
            final String reportMessage = Emulator.getTexts().getValue("scripter.warning.chat.length").replace("%username%", this.client.getHabbo().getHabboInfo().getUsername()).replace("%length%", message.getMessage().length() + "");
            ScripterManager.scripterDetected(this.client, reportMessage);
            Emulator.getLogging().logUserLine((Object)reportMessage);
        }
    }
}
