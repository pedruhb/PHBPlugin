package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertKeys;
import gnu.trove.map.hash.THashMap;

public class DjCommand extends Command
{
    public DjCommand() {
        super("cmd_dj", Emulator.getTexts().getValue("commands.cmd_dj.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        String mensagem = gameClient.getHabbo().getHabboInfo().getUsername();

        if (params.length > 1) {
            StringBuilder message = new StringBuilder();
            for (int i = 1; i < params.length; i++) {
                message.append(params[i]).append(" ");
            }
            mensagem = message.toString();
        }

        /// Envia mensagem bubble
        THashMap<String, String> keys = new THashMap<>();
        keys.put("display", "BUBBLE");
        keys.put("image", Emulator.getConfig().getValue("phbplugin.cmd_dj.image_url").replace("%look%", gameClient.getHabbo().getHabboInfo().getLook()));
        keys.put("message", Emulator.getTexts().getValue("commands.text.cmd_dj.bubble").replace("%msg%", mensagem));
        Emulator.getGameServer().getGameClientManager().sendBroadcastResponse(new BubbleAlertComposer(BubbleAlertKeys.RECEIVED_BADGE.key, keys));


        return true;

    }
}
