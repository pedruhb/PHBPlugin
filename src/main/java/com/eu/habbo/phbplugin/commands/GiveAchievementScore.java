package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.users.UserCreditsComposer;

public class GiveAchievementScore extends Command {
    public GiveAchievementScore(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {
        if (params.length == 3) {
            int amount;
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(params[1]);
            if (habbo == null)
            {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.generic.userinvalid"));
                return false;
            }
            try {
                amount = Integer.valueOf(params[2]);
            } catch (Exception e) {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.error.cmd_giveachievement.invalid_amount"), RoomChatMessageBubbles.ALERT);
                return true;
            }
            if (amount != 0) {
                habbo.getHabboStats().addAchievementScore(amount);
                if (habbo.getHabboInfo().getCurrentRoom() != null)
                    habbo.whisper(Emulator.getTexts().getValue("commands.success.cmd_giveachievement.recebido").replace("%amount%", amount + ""), RoomChatMessageBubbles.ALERT);
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.success.cmd_giveachievement.enviado").replace("%amount%", String.valueOf(amount)).replace("%username%", habbo.getHabboInfo().getUsername()));
            }
            return true;
        }
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.error.cmd_giveachievement.invalid_amount"), RoomChatMessageBubbles.ALERT);
        return true;
    }
}
