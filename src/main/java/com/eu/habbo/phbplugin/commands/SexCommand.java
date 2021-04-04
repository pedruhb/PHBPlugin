package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;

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
                                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_sexo.my_disabled"));
                                return true;
                            }


                            /// Verifica se o sexo do user está ativo
                            if (habbo.getHabboStats().cache.get("sex_enabled").equals("false")) {
                                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_sexo.user_disabled"));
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
                                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_sexo.cooldown").replace("%tempo", ""+((last_sex + cooldown) - timestamp)));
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
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk1").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk2").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk3").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk4").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk5").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk6").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk7").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk8").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk9").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk10").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk11").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_m.talk12").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                        }
                        // F & F
                        else if(gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("f") && habbo.getHabboInfo().getGender().toString().toLowerCase().contains("f")) {
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk1").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk2").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk3").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk4").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk5").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk6").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk7").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            gameClient.getHabbo().talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk8").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            habbo.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_f.talk9").replace("%user%", habbo.getHabboInfo().getUsername()).replace("%user2%", gameClient.getHabbo().getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                        }
                        // M & F (F COMEÇA)
                        else if(habbo.getHabboInfo().getGender().toString().toLowerCase().contains("m") && gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("f")) {

                            Habbo macho = habbo;
                            Habbo femea = gameClient.getHabbo();

                            if(gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("m")) {
                                macho = gameClient.getHabbo();
                                femea = habbo;
                            }

                            femea.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_m.talk1").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_m.talk2").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_m.talk3").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_m.talk4").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_m.talk5").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_m.talk6").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_m.talk7").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.f_m.talk8").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                        } else {
                            // M & F (M COMEÇA)
                            Habbo macho = habbo;
                            Habbo femea = gameClient.getHabbo();

                            if(gameClient.getHabbo().getHabboInfo().getGender().toString().toLowerCase().contains("m")) {
                                macho = gameClient.getHabbo();
                                femea = habbo;
                            }

                            macho.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_f.talk1").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_f.talk2").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_f.talk3").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_f.talk4").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_f.talk5").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            macho.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_f.talk6").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                            new Thread().sleep(1000);
                            femea.talk(Emulator.getTexts().getValue("commands.texts.cmd_sexo.m_f.talk7").replace("%f%", femea.getHabboInfo().getUsername()).replace("%m%", macho.getHabboInfo().getUsername()), RoomChatMessageBubbles.HEARTS);
                        }
                    }
                    else {
                        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_sexo.longe"));
                    }
                }
                else gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_sexo.carente"));
            } else gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_sexo.error_user"));
        } else gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_sexo.error_user"));

        return true;
    }
}
