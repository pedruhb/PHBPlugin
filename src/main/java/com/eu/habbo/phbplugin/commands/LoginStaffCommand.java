package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertKeys;
import gnu.trove.map.hash.THashMap;

public class LoginStaffCommand extends Command
{
    public LoginStaffCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        if (params.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.erroComando"));
            return true;
        }

        if(params[1].equals(gameClient.getHabbo().getHabboStats().cache.get("loginstaff_pin"))) {
            gameClient.getHabbo().getHabboStats().cache.put("loginstaff", "phb");
            /// Envia mensagem bubble
            THashMap<String, String> keys = new THashMap<>();
            keys.put("display", "BUBBLE");
            keys.put("image", Emulator.getConfig().getValue("phbplugin.cmd_dj.image_url").replace("%look%", gameClient.getHabbo().getHabboInfo().getLook()));
            keys.put("message", Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.bubble").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
            Emulator.getGameServer().getGameClientManager().sendBroadcastResponse(new BubbleAlertComposer(BubbleAlertKeys.RECEIVED_BADGE.key, keys));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.bubble").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
        } else {
            /// Envia mensagem bubble
            THashMap<String, String> keys = new THashMap<>();
            keys.put("display", "BUBBLE");
            keys.put("image", Emulator.getConfig().getValue("phbplugin.cmd_dj.image_url").replace("%look%", gameClient.getHabbo().getHabboInfo().getLook()));
            keys.put("message", Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.bubbleErro").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
            Emulator.getGameServer().getGameClientManager().sendBroadcastResponse(new BubbleAlertComposer(BubbleAlertKeys.RECEIVED_BADGE.key, keys));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.bubbleErro").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
        }
        return true;
    }
}