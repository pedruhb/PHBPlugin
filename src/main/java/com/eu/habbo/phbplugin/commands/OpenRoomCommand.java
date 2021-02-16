package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.RoomState;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.google.gson.JsonObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class OpenRoomCommand extends Command {
    public OpenRoomCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();

        room.setState(RoomState.OPEN);
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_abrirquarto.ok"));

        return true;
    }
}


