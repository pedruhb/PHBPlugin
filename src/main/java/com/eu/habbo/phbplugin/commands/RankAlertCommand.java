package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertKeys;
import gnu.trove.map.hash.THashMap;

public class RankAlertCommand extends Command
{
    public RankAlertCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        String mensagem = "";
        Integer count = 0;

        if (params.length > 2) {
            StringBuilder message = new StringBuilder();
            for (int i = 2; i < params.length; i++) {
                message.append(params[i]).append(" ");
            }
            mensagem = message.toString();
            Integer rank = Integer.valueOf(params[1]);


            for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
               if(habbo.getHabboInfo().getRank().getId() == rank) {
                   habbo.alert(Emulator.getTexts().getValue("commands.generic.cmd_staffalert.title") + "\r\n" + mensagem+ "\r\n"+ "De: "+gameClient.getHabbo().getHabboInfo().getUsername());
                   count++;
               }
            }

            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_rankalert.success").replace("%count%", count.toString()));

        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_rankalert.error"));
        }
        return true;
    }
}