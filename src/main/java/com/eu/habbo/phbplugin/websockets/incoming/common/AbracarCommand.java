package com.eu.habbo.phbplugin.websockets.incoming.common;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.incoming.IncomingWebMessage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AbracarCommand extends IncomingWebMessage<AbracarCommand.JSONAbracarCommand> {

    public AbracarCommand() {
        super(JSONAbracarCommand.class);
    }

    @Override
    public void handle(WebSocketClient gameClient, JSONAbracarCommand message) throws InterruptedException {

        Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(message.username);
        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();

        if (habbo != null) {

            /// Sistema de desativar comandos no quarto
            if (Emulator.getConfig().getInt("phbplugin.blockcmd.enabled") == 1) {
                if (gameClient.getHabbo().getHabboInfo().getRank().getPermissions().get("acc_override_blockcmd").setting == PermissionSetting.DISALLOWED) {
                    try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                         PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) as total FROM phbplugin_roomblockcmd WHERE room_id = ? AND comando = ?;")) {
                        statement.setInt(1, room.getId());
                        statement.setString(2, "abracar");
                        try (ResultSet set = statement.executeQuery()) {
                            if (set.next()) {
                                Integer total = set.getInt("total");
                                if (total >= 1) {
                                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.command.error"));
                                    return;
                                }
                            }
                        }
                    } catch (SQLException e) {
                        Emulator.getLogging().logSQLException(e);
                    }
                }
            }

            /// Cooldown
            Integer timestamp = Emulator.getIntUnixTimestamp();
            Integer last_cmd = 0;
            // Verifica se usuário pode executar comando
            if(gameClient.getHabbo().getHabboStats().cache.contains("last_hug")) {
                last_cmd = Integer.parseInt(gameClient.getHabbo().getHabboStats().cache.get("last_hug").toString());
                Integer cooldown = Integer.parseInt(Emulator.getConfig().getValue("commands.cooldown.time.hug"));
                ///Bypass
                if (gameClient.getHabbo().getHabboInfo().getRank().getId() >= Integer.valueOf(Emulator.getConfig().getValue("commands.cooldown.minrank")))
                    last_cmd = 0;
                if (timestamp - last_cmd < cooldown) {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.command.cooldown").replace("%segundos%", String.valueOf(((last_cmd + cooldown) - timestamp))));
                    return;
                }
            }
            gameClient.getHabbo().getHabboStats().cache.put("last_hug", timestamp);

            if (habbo != gameClient.getHabbo()) {
                if (habbo.getRoomUnit().getCurrentLocation().distance(gameClient.getHabbo().getRoomUnit().getCurrentLocation()) <= 1.5) {

                    habbo.getRoomUnit().lookAtPoint(gameClient.getHabbo().getRoomUnit().getCurrentLocation());
                    gameClient.getHabbo().getRoomUnit().lookAtPoint(habbo.getRoomUnit().getCurrentLocation());
                    String[] HugEnable = Emulator.getConfig().getValue("fun.cmd_hug.enable").split(";");
                    if (HugEnable.length > 0) {
                        room.giveEffect(gameClient.getHabbo(), Integer.valueOf(HugEnable[Emulator.getRandom().nextInt(HugEnable.length)]), 10);
                        room.giveEffect(habbo, Integer.valueOf(HugEnable[Emulator.getRandom().nextInt(HugEnable.length)]), 10);

                    }
                    gameClient.getHabbo().talk(Emulator.getTexts().getValue("fun.hugmessages.hugger").replace("%hugger%", gameClient.getHabbo().getHabboInfo().getUsername()).replace("%huggedperson%", habbo.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                    habbo.talk(Emulator.getTexts().getValue("fun.hugmessages.huggedperson").replace("%hugger%", gameClient.getHabbo().getHabboInfo().getUsername()).replace("%huggedperson%", habbo.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);

                }
                else {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("fun.hugmessages.tofar").replace("%huggedperson%", habbo.getHabboInfo().getUsername()));
                }
            }
        }
    }

    static class JSONAbracarCommand {
        String username;
    }
}
