package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.websockets.outgoing.common.ImageComposer;

public class BuilderCommand extends Command {
    public BuilderCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
        
        if(!room.isOwner(gameClient.getHabbo())) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_builder.room"));
            return false;
        }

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


