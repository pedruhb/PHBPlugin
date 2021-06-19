package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import gnu.trove.map.hash.THashMap;

import java.util.Collection;
import java.util.Map;

public class GetHotelRandomUser extends Command
{
    public GetHotelRandomUser(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {
       Habbo usersorteado = random(Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values());

        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_roomrandomuser.whisper").replace("%username%", usersorteado.getHabboInfo().getUsername()));

        /// Room Bubble
        THashMap<String, String> notify_keys = new THashMap<>();
        notify_keys.put("display", "BUBBLE");
        notify_keys.put("image", "${image.library.url}notifications/fig/"+usersorteado.getHabboInfo().getLook()+".png");
        notify_keys.put("message",
                Emulator.getTexts().getValue("commands.texts.cmd_roomrandomuser.bubble").replace("%gameclient%", gameClient.getHabbo().getHabboInfo().getUsername()).replace("%username%", usersorteado.getHabboInfo().getUsername()));
        ServerMessage bubblemessage = new BubbleAlertComposer("mentioned", notify_keys).compose();

        for (Map.Entry<Integer, Habbo> set : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
            Habbo habbo = set.getValue();
            GameClient client = habbo.getClient();
            if (client != null) {

                if(client.getHabbo().getHabboStats().cache.get("habboair") == "true"){
                    client.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_roomrandomuser.bubble").replace("%gameclient%", gameClient.getHabbo().getHabboInfo().getUsername()).replace("%username%", usersorteado.getHabboInfo().getUsername()));
                } else {
                    client.sendResponse(bubblemessage);
                }

            }
        }

        return true;
    }

    public static <T> T random(Collection<T> coll) {
        int num = (int) (Math.random() * coll.size());
        for(T t: coll) if (--num < 0) return t;
        throw new AssertionError();
    }

}

