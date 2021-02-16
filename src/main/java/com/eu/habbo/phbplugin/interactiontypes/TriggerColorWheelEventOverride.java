package com.eu.habbo.phbplugin.interactiontypes;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.interactions.InteractionColorWheel;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.phbplugin.utils.SimpleCacheManager;

public class TriggerColorWheelEventOverride extends MessageHandler {
    @Override
    public void handle() throws Exception {
        int itemId = this.packet.readInt();

        Room room = this.client.getHabbo().getHabboInfo().getCurrentRoom();

        if (room == null)
            return;

        HabboItem item = room.getHabboItem(itemId);
        String itemid = String.valueOf(item.getId());

        /*
        /// User wheel cooldown
        if(client.getHabbo().getHabboInfo().getRank().getId() < 10) {
            if (item.getBaseItem().getInteractionType().getType() == InteractionColorWheel.class) {
                if (client.getHabbo().getHabboStats().cache.containsKey(itemid)) {
                    Integer last_use = Integer.valueOf(client.getHabbo().getHabboStats().cache.get(itemid).toString());
                    if (((last_use + 10) - Emulator.getIntUnixTimestamp()) > 1) {
                        Integer faltam = (last_use + 10) - Emulator.getIntUnixTimestamp();
                        client.getHabbo().whisper("Você deve esperar " + faltam + " segundos antes de usar esse item novamente.");
                        return;
                    }
                }
            }
        }*/

        /// Item Wheel cooldown
        if(client.getHabbo().getHabboInfo().getRank().getId() < 10) {
            if (item.getBaseItem().getInteractionType().getType() == InteractionColorWheel.class) {
                if (SimpleCacheManager.getInstance().get(itemid) != null) {
                    Integer last_use = Integer.valueOf(SimpleCacheManager.getInstance().get(itemid).toString());
                    if (((last_use + 10) - Emulator.getIntUnixTimestamp()) > 1) {
                        Integer faltam = (last_use + 10) - Emulator.getIntUnixTimestamp();
                        client.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.wheel.cooldown").replace("%segundos%", String.valueOf(faltam)));
                        return;
                    }
                }
            }
        }

        if (item instanceof InteractionColorWheel) {
            SimpleCacheManager.getInstance().put(itemid, Emulator.getIntUnixTimestamp()); // Set last use *cooldown*
            //client.getHabbo().talk("*Usando a roleta*");
            item.onClick(this.client, room, null);
        }
    }
}
