package com.eu.habbo.phbplugin.websockets.incoming.common;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.rooms.RoomUnitEffect;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.incoming.IncomingWebMessage;

public class BeijarCommand extends IncomingWebMessage<BeijarCommand.JSONBeijarCommand> {

    public BeijarCommand() {
        super(JSONBeijarCommand.class);
    }

    @Override
    public void handle(WebSocketClient gameClient, JSONBeijarCommand message) throws InterruptedException {

        Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(message.username);

        if (habbo != null) {

            /// Cooldown
            Integer timestamp = Emulator.getIntUnixTimestamp();
            Integer last_cmd = 0;
            // Verifica se usuário pode executar comando
            if(gameClient.getHabbo().getHabboStats().cache.contains("last_beijar")) {
                last_cmd = Integer.parseInt(gameClient.getHabbo().getHabboStats().cache.get("last_beijar").toString());
                Integer cooldown = Integer.parseInt(Emulator.getConfig().getValue("commands.cooldown.time.beijar"));
                ///Bypass
                if (gameClient.getHabbo().getHabboInfo().getRank().getId() >= Integer.valueOf(Emulator.getConfig().getValue("commands.cooldown.minrank")))
                    last_cmd = 0;
                if (timestamp - last_cmd < cooldown) {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.command.cooldown").replace("%segundos%", String.valueOf(((last_cmd + cooldown) - timestamp))));
                    return;
                }
            }
            gameClient.getHabbo().getHabboStats().cache.put("last_beijar", timestamp);

            if (habbo != gameClient.getHabbo()) {
                if (habbo.getRoomUnit().getCurrentLocation().distance(gameClient.getHabbo().getRoomUnit().getCurrentLocation()) <= 1.5) {

                    habbo.getRoomUnit().lookAtPoint(gameClient.getHabbo().getRoomUnit().getCurrentLocation());
                    gameClient.getHabbo().getRoomUnit().lookAtPoint(habbo.getRoomUnit().getCurrentLocation());
                    gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_beijar.1").replace("%username%", habbo.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                }
                else {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_beijar.error"));
                }
            }
        }
    }

    static class JSONBeijarCommand {
        String username;
    }
}
