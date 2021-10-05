package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;

public class BuilderCommand extends Command {
    public BuilderCommand() {
        super("cmd_builder", Emulator.getTexts().getValue("commands.cmd_builder.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        if (gameClient.getHabbo().getHabboInfo().getRiding() == null)
            if (gameClient.getHabbo().getRoomUnit().cmdTeleport) {
                gameClient.getHabbo().getRoomUnit().cmdTeleport = false;
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.succes.cmd_teleport.disabled"), RoomChatMessageBubbles.ALERT);
                return true;
            } else {
                gameClient.getHabbo().getRoomUnit().cmdTeleport = true;
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.succes.cmd_teleport.enabled"), RoomChatMessageBubbles.ALERT);
                return true;
            }
        return true;
    }
}


