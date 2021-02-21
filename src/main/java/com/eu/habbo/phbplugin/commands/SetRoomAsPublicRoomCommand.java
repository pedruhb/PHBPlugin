package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SetRoomAsPublicRoomCommand extends Command {

    public SetRoomAsPublicRoomCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {
        int roomId = 0;

        if (params.length == 2) {
            try {
                roomId = Integer.valueOf(params[1]);
                if (roomId < 1) {
                    roomId = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId();
                }
            } catch (Exception e) {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.error.cmd_roompublic.no_roomid"), RoomChatMessageBubbles.ALERT);
                return true;
            }
        }

        Room room = Emulator.getGameEnvironment().getRoomManager().getRoom(roomId);

        if (room == null) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.error.cmd_roompublic.room_not_found").replace("%id%", roomId + ""), RoomChatMessageBubbles.ALERT);
            return true;
        }

        boolean status = !room.isPublicRoom();

        room.setPublicRoom(status);

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("UPDATE rooms SET is_public = ? WHERE id = ?")) {
            statement.setString(1, status ? "1" : "0");
            statement.setInt(2, roomId);
            statement.executeUpdate();
        }  catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.success.cmd_roompublic.set").replace("%id%", roomId + "").replace("%status%", room.isPublicRoom() + ""), RoomChatMessageBubbles.ALERT);

        return true;
    }

}
