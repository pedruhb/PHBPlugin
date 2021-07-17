package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertKeys;
import gnu.trove.map.hash.THashMap;

import java.util.Map;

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

        THashMap<String, String> keys = new THashMap<>();

        if(params[1].equals(gameClient.getHabbo().getHabboStats().cache.get("loginstaff_pin"))) {
            gameClient.getHabbo().getHabboStats().cache.put("loginstaff", "phb");
            keys.put("display", "BUBBLE");
            keys.put("image", Emulator.getConfig().getValue("phbplugin.cmd_dj.image_url").replace("%look%", gameClient.getHabbo().getHabboInfo().getLook()));
            keys.put("message", Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.bubble").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.bubble").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
        } else {
            keys.put("display", "BUBBLE");
            keys.put("image", Emulator.getConfig().getValue("phbplugin.cmd_dj.image_url").replace("%look%", gameClient.getHabbo().getHabboInfo().getLook()));
            keys.put("message", Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.bubbleErro").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_loginstaff.bubbleErro").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
        }

        /// Send bubble alert
        final ServerMessage bubble = new BubbleAlertComposer("received.badge", (THashMap)keys).compose();
        for (Map.Entry<Integer, Habbo> set : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
            Habbo habbo2 = set.getValue();
            if(habbo2.getHabboInfo().getRank().getPermissions().get("cmd_loginstaff").setting == PermissionSetting.ALLOWED)
                habbo2.getClient().sendResponse(bubble);
        }

        return true;
    }
}