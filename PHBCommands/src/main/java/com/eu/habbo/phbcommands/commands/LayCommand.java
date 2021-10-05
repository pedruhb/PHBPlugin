package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomTile;
import com.eu.habbo.habbohotel.rooms.RoomUnitStatus;
import com.eu.habbo.habbohotel.rooms.RoomUserRotation;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserStatusComposer;

public class LayCommand extends Command {

    public LayCommand() {
        super("cmd_layphb", Emulator.getTexts().getValue("commands.cmd_layphb.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {
        if (gameClient.getHabbo().getRoomUnit() == null || !gameClient.getHabbo().getRoomUnit().canForcePosture())
            return true;

        gameClient.getHabbo().getRoomUnit().cmdLay = true;
        gameClient.getHabbo().getHabboInfo().getCurrentRoom().updateHabbo(gameClient.getHabbo());
        gameClient.getHabbo().getRoomUnit().cmdSit = true;
        gameClient.getHabbo().getRoomUnit().setBodyRotation(RoomUserRotation.values()[gameClient.getHabbo().getRoomUnit().getBodyRotation().getValue() - gameClient.getHabbo().getRoomUnit().getBodyRotation().getValue() % 2]);

        RoomTile tile = gameClient.getHabbo().getRoomUnit().getCurrentLocation();
        if (tile == null) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_layphb.error"));
            return true;
        }

        for (int i = 0; i < 3; i++) {
            RoomTile t = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getLayout().getTileInFront(tile, gameClient.getHabbo().getRoomUnit().getBodyRotation().getValue(), i);
            if (t == null || !t.isWalkable()) {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_layphb.error"));
                return true;
            }
        }

        gameClient.getHabbo().getRoomUnit().setStatus(RoomUnitStatus.LAY, 0.5 + "");
        gameClient.getHabbo().getHabboInfo().getCurrentRoom().sendComposer(new RoomUserStatusComposer(gameClient.getHabbo().getRoomUnit()).compose());
        return true;
    }
}