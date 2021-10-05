package com.eu.habbo.phbwheelfix;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.interactions.InteractionColorWheel;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.incoming.MessageHandler;

public class TriggerColorWheelEventOverride extends MessageHandler {
    @Override
    public void handle() throws Exception {
        int itemId = this.packet.readInt();

        Room room = this.client.getHabbo().getHabboInfo().getCurrentRoom();

        if (room == null)
            return;

        HabboItem item = room.getHabboItem(itemId);
        String itemid = String.valueOf(item.getId());

        if (item.getBaseItem().getInteractionType().getType() == InteractionColorWheel.class) {
            if (SimpleCacheManager.getInstance().get(itemid) != null) {
                Integer last_use = Integer.valueOf(SimpleCacheManager.getInstance().get(itemid).toString());
                if (((last_use + 10) - Emulator.getIntUnixTimestamp()) > 1) {
                    client.getHabbo().whisper("Wait "+((last_use + 10) - Emulator.getIntUnixTimestamp())+ " seconds to use this item!");
                    return;
                }
            }
        }

        if (item instanceof InteractionColorWheel) {
            SimpleCacheManager.getInstance().put(itemid, Emulator.getIntUnixTimestamp());
            item.onClick(this.client, room, null);
        }
    }
}
