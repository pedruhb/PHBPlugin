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

public class SexCommand extends IncomingWebMessage<SexCommand.JSONSexCommand> {

    public SexCommand() {
        super(JSONSexCommand.class);
    }

    @Override
    public void handle(WebSocketClient gameClient, JSONSexCommand message) throws InterruptedException {

        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();

            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(message.username);
            if (habbo != null) {

                /// Sistema de desativar comandos no quarto
                if (Emulator.getConfig().getInt("phbplugin.blockcmd.enabled") == 1) {
                    if (gameClient.getHabbo().getHabboInfo().getRank().getPermissions().get("acc_override_blockcmd").setting == PermissionSetting.DISALLOWED) {
                        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                             PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) as total FROM phbplugin_roomblockcmd WHERE room_id = ? AND comando = ?;")) {
                            statement.setInt(1, gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId());
                            statement.setString(2, "sexo");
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

                if (habbo != gameClient.getHabbo()) {
                    if (habbo.getRoomUnit().getCurrentLocation().distance(gameClient.getHabbo().getRoomUnit().getCurrentLocation()) <= 1.5) {

                        habbo.getRoomUnit().lookAtPoint(gameClient.getHabbo().getRoomUnit().getCurrentLocation());
                        gameClient.getHabbo().getRoomUnit().lookAtPoint(habbo.getRoomUnit().getCurrentLocation());

                        /// Cooldown
                        Integer timestamp = Emulator.getIntUnixTimestamp();
                        Integer last_sex = 0;

                        if (gameClient.getHabbo().getHabboInfo().getRank().getPermissions().get("acc_override_sex").setting == PermissionSetting.DISALLOWED) {

                            /// Verifica se o próprio sexo tá ativo
                            if (gameClient.getHabbo().getHabboStats().cache.get("sex_enabled").equals("false")) {
                                gameClient.getHabbo().whisper("Você não pode usar esse comando se estiver com o sexo desativado! use o comando :disablesex");
                                return;
                            }


                            /// Verifica se o sexo do user está ativo
                            if (habbo.getHabboStats().cache.get("sex_enabled").equals("false")) {
                                gameClient.getHabbo().whisper("O usuário está com o sexo desativado.");
                                return;
                            }

                        }

                        // Verifica se usuário pode executar comando
                        if(gameClient.getHabbo().getHabboStats().cache.contains("last_sex")) {

                            last_sex = Integer.parseInt(gameClient.getHabbo().getHabboStats().cache.get("last_sex").toString());
                            Integer cooldown = Integer.parseInt(Emulator.getConfig().getValue("commands.cooldown.time.sexo"));

                            ///Bypass
                            if (gameClient.getHabbo().getHabboInfo().getRank().getId() >= Integer.valueOf(Emulator.getConfig().getValue("commands.cooldown.minrank")))
                                last_sex = 0;

                            if (timestamp - last_sex < cooldown) {
                                gameClient.getHabbo().whisper("Você precisa esperar " + ((last_sex + cooldown) - timestamp) + " segundos para transar novamente.");
                                return;
                            }
                        }


                        /// Adiciona o last sex na variável
                        gameClient.getHabbo().getHabboStats().cache.put("last_sex", timestamp);


                        /// Bota o efeito nos usuários
                        room.giveEffect(gameClient.getHabbo(), 507, 11);
                        room.giveEffect(habbo, 507, 11);

                        /// Realiza as falas de acordo com o gênero
                        // M & M
                        if(gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("m") && habbo.getHabboInfo().getGender().toString().toLowerCase().contains("m")) {
                            gameClient.getHabbo().talk("*Botando com força no buraco do "+habbo.getHabboInfo().getUsername()+"*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk("*Empurro com força no "+habbo.getHabboInfo().getUsername()+"*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Ohaaaaaaaaaaaaaar*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Que pau de jegue "+gameClient.getHabbo().getHabboInfo().getUsername()+"*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Não enfia tudo, tá doendo*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk("*Aiiii pai paraaaaaa*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Não bota tudõo que eu piro aloka*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk("*Eu to pro crime hoje*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Ain que pauzinho gostoso*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Aahhhhhhhhhhhhhhr*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Mete gostosinho no meu cuzinho vai dlç*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk("*Gozei litros dentro de você*", RoomChatMessageBubbles.HEARTS);
                        }
                        // F & F
                        else if(gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("f") && habbo.getHabboInfo().getGender().toString().toLowerCase().contains("f")) {
                            gameClient.getHabbo().talk("*Colando velcro com a "+habbo.getHabboInfo().getUsername()+"*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk("*Puxa delicadamente para não raspar os pelos da "+habbo.getHabboInfo().getUsername()+"*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk("*nheeeeeeeeeeeec*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*ohaaaaaaaaaaaaaaaaar*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Esfrega vai, esfregaa*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Esfrega mais rápido*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk("*Faz aquela posição que eu piro*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk("*Sentindo prazer*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk("*Corta as unhas e faz o dj em mim amor*", RoomChatMessageBubbles.HEARTS);;
                        }
                        // M & F / F & M
                        else {

                            Habbo macho = habbo;
                            Habbo femea = gameClient.getHabbo();

                            if(gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("m")) {
                                macho = gameClient.getHabbo();
                                femea = habbo;
                            }

                            macho.talk("*Botando na xavasca da "+femea.getHabboInfo().getUsername()+"*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk("*AAAAAAIN QUE DELÍÍÍCIA, FODE ESSA BUCETAAA!*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk("*Empurrando com força na "+femea.getHabboInfo().getUsername()+", vou esfolar o seu cabaço*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk("*Ain pai paraaa, vai devagar, seu gostoso!*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk("*Empurra rapidamente o cano do fuzil*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk("*Retirando a jeba da prexeca da "+femea.getHabboInfo().getUsername()+", ahhh quase gozei dentro*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk("*Que gostoso seu pirocudo, fode mais, vai*", RoomChatMessageBubbles.HEARTS);
                        }

                    }
                    else {
                        gameClient.getHabbo().whisper("Esse usuário está longe demais para transar, chegue mais perto e tente novamente.");
                    }
                }
                else gameClient.getHabbo().whisper("Você não pode transar com você mesmo, tá carente, é?");
            } else gameClient.getHabbo().whisper("Usuário não encontrado..");
        return;
    }

    static class JSONSexCommand {
        String username;
    }
}
