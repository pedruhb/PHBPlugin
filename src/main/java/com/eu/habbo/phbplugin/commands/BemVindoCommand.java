package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.websockets.WebSocketManager;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.MencaoComposer;

public class BemVindoCommand extends Command
{
    public BemVindoCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
        if (strings.length >= 2) {
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
            if (habbo != null) {
                if (habbo != gameClient.getHabbo()) {
                   gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.text.cmd_bemvindo").replace("%username%", habbo.getHabboInfo().getUsername()));
                    OutgoingWebMessage enviar = new MencaoComposer(Emulator.getTexts().getValue("commands.text.cmd_bemvindo").replace("%username%", habbo.getHabboInfo().getUsername()),gameClient.getHabbo().getHabboInfo().getUsername(),gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId());
                    PHBPlugin.sendWSForUser(enviar,habbo);
                }
            }
        }
        return true;
    }
}