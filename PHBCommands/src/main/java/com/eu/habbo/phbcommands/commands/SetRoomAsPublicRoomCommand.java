package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SetRoomAsPublicRoomCommand extends Command {

    public SetRoomAsPublicRoomCommand() {
        super("cmd_roompublic", Emulator.getTexts().getValue("commands.cmd_roompublic.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        Room room = Emulator.getGameEnvironment().getRoomManager().getRoom(gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId());

        if (room == null) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.error.cmd_roompublic.room_not_found").replace("%id%", room.getId() + ""), RoomChatMessageBubbles.ALERT);
            return true;
        }

        boolean status = !room.isPublicRoom();

        room.setPublicRoom(status);

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("UPDATE rooms SET is_public = ? WHERE id = ?")) {
            statement.setString(1, status ? "1" : "0");
            statement.setInt(2, room.getId());
            statement.executeUpdate();
        }  catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.success.cmd_roompublic.set").replace("%id%", room.getId() + "").replace("%status%", room.isPublicRoom() + ""), RoomChatMessageBubbles.ALERT);

        return true;
    }

}
