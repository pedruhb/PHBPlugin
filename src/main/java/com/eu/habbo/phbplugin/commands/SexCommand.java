package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;

import java.sql.*;

public class SexCommand extends Command
{
    public SexCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {
        final Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();
        if (strings.length >= 2) {
            Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
            if (habbo != null) {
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
                                return true;
                            }


                            /// Verifica se o sexo do user está ativo
                            if (habbo.getHabboStats().cache.get("sex_enabled").equals("false")) {
                                gameClient.getHabbo().whisper("O usuário está com o sexo desativado.");
                                return true;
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
                                return true;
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
                            habbo.talk("*Corta as unhas e faz o dj em mim amor*", RoomChatMessageBubbles.HEARTS);
                        }
                        // M & F (F COMEÇA)
                        else if(habbo.getHabboInfo().getGender().toString().toLowerCase().contains("m") && gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("f")) {

                            Habbo macho = habbo;
                            Habbo femea = gameClient.getHabbo();

                            if(gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("m")) {
                                macho = gameClient.getHabbo();
                                femea = habbo;
                            }

                            femea.talk("*Seduzindo o "+macho.getHabboInfo().getUsername()+", VEM E EMPURRA TUDO NA MINHA XOXOTA*", RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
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
                        } else {
                            // M & F (M COMEÇA)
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
        } else gameClient.getHabbo().whisper("Usuário não encontrado..");

        return true;
    }
}
