package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;

public class RankAlertCommand extends Command
{
    public RankAlertCommand() {
        super("cmd_rankalert", Emulator.getTexts().getValue("commands.cmd_rankalert.keys").split(";"));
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

            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_rankalert.success").replace("%count%", count.toString()));

        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_rankalert.error"));
        }
        return true;
    }
}