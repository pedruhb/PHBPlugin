package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;

public class BeijarCommand extends Command
{
    public BeijarCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
        if (strings.length >= 2) {
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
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
                        return true;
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
        return true;
    }
}

