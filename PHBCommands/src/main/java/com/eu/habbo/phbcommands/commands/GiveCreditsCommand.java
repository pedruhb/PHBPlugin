package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.users.UserCreditsComposer;

public class GiveCreditsCommand extends Command {
    public GiveCreditsCommand() {
        super("cmd_givecredits", Emulator.getTexts().getValue("commands.cmd_givecredits.keys").split(";"));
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
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.error.cmd_masscredits.invalid_amount"), RoomChatMessageBubbles.ALERT);
                return true;
            }

            if (amount != 0) {
                    habbo.giveCredits(amount);
                    habbo.getClient().sendResponse(new UserCreditsComposer(habbo));

                    if (habbo.getHabboInfo().getCurrentRoom() != null)
                        habbo.whisper(Emulator.getTexts().getValue("commands.generic.cmd_credits.received").replace("%amount%", amount + ""), RoomChatMessageBubbles.ALERT);

                        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_givecredits").replace("%moedas%", String.valueOf(amount)).replace("%username", habbo.getHabboInfo().getUsername()));


            }
            return true;
        }
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.error.cmd_masscredits.invalid_amount"), RoomChatMessageBubbles.ALERT);
        return true;
    }
}
