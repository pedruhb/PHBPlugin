package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessage;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboInfo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.users.HabboManager;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.rooms.ForwardToRoomComposer;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserWhisperComposer;
import gnu.trove.map.hash.THashMap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

public class MudarDonoDoQuartoCommand extends Command {
    public MudarDonoDoQuartoCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
        String novo_dono = "";
        Integer novo_dono_id = 0;

        if (params.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_mudardono.error.params"));
            return false;
        }

        Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(params[1]);
        if (habbo != null) {
            novo_dono = habbo.getHabboInfo().getUsername();
            novo_dono_id = habbo.getHabboInfo().getId();
        } else {
            HabboInfo habboInfo = HabboManager.getOfflineHabboInfo(params[1]);
            if(habboInfo != null){
                novo_dono = habboInfo.getUsername();
                novo_dono_id = habboInfo.getId();
            } else {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_mudardono.error.user"));
                return true;
            }
        }

        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_mudardono.aguarde"));

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("INSERT INTO phbcommandlogs (user_id, room_id, timestamp, command, params, succes) VALUES (?,?,?,?,?,?);")) {
            statement.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
            statement.setInt(2, room.getId());
            statement.setInt(3, Emulator.getIntUnixTimestamp());
            statement.setString(4, "");
            statement.setString(5, ":mudardono "+params[1]);
            statement.setString(6, "yes");
            statement.executeUpdate();
        } catch (SQLException e) {
            //LOGGER.error("Caught SQL exception", e);
        }

        synchronized (room) {

            for (HabboItem item : room.getFloorItems()) {
                if (item.getUserId() == room.getOwnerId()) {
                    item.setUserId(novo_dono_id);
                    item.needsUpdate(true);
                }
            }

            for (HabboItem item : room.getWallItems()) {
                if (item.getUserId() == room.getOwnerId()) {
                    item.setUserId(novo_dono_id);
                    item.needsUpdate(true);
                }
            }

            room.setOwnerId(novo_dono_id);
            room.setOwnerName(novo_dono);
            room.setNeedsUpdate(true);

            Collection<Habbo> habbos = new ArrayList<>(room.getHabbos());
            Emulator.getGameEnvironment().getRoomManager().unloadRoom(room);
            ServerMessage forwarder = new ForwardToRoomComposer(room.getId()).compose();

            for (Habbo habboss : habbos) {
                GameClient client = habboss.getClient();
                if (client != null) {
                    client.sendResponse(forwarder);
                }
            }

        }
        return true;
    }
}