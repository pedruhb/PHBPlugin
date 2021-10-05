package com.eu.habbo.phbsockets.chat;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.messenger.MessengerBuddy;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.RoomChatType;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbsockets.websockets.PHBWebSocket;
import com.eu.habbo.phbsockets.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbsockets.websockets.outgoing.common.MencaoComposer;

public class MentionSystem {

    public static void Mencao(com.eu.habbo.plugin.events.users.UserTalkEvent event) {

        String fromPlayer = event.habbo.getHabboInfo().getUsername();
        String mensagem = event.chatMessage.getMessage();
        Integer roomid = event.habbo.getHabboInfo().getCurrentRoom().getId();

        /// Respoder menção.
        if (event.habbo.getHabboStats().cache.contains("respondermencao")) {
            Habbo habbo2 = Emulator.getGameEnvironment().getHabboManager().getHabbo(event.habbo.getHabboStats().cache.get("respondermencao").toString());
            if (habbo2 != null) {

                PHBWebSocket.sendWSForUser(new MencaoComposer("@" + habbo2.getHabboInfo().getUsername() + " " + mensagem, fromPlayer, roomid), habbo2);

                event.habbo.whisper(Emulator.getTexts().getValue("phbsockets.mention.replied").replace("%username%", habbo2.getHabboInfo().getUsername()));
                event.setCancelled(true);
                event.habbo.talk("@" + habbo2.getHabboInfo().getUsername() + " " + mensagem, event.chatMessage.getBubble());
                event.habbo.getHabboStats().cache.remove("respondermencao");

            } else {
                event.habbo.whisper(Emulator.getTexts().getValue("phbsockets.mention.invaliduser"));
            }
            event.habbo.getHabboStats().cache.remove("respondermencao");
        }

        /// Sistema de menção
        if (mensagem.length() > 3 && !event.habbo.getHabboStats().cache.contains("respondermencao")) {

            if (mensagem.startsWith("@")) {

                String mensagemCortada = mensagem.substring(1);
                String[] mensagemsplitada = mensagemCortada.split(" ");
                String para = mensagemsplitada[0];
                OutgoingWebMessage enviar = new MencaoComposer(mensagem, fromPlayer, roomid);

                /// @everyone
                if (event.habbo.getHabboInfo().getRank().getPermissions().get("acc_mention_everyone").setting == PermissionSetting.ALLOWED && para.equalsIgnoreCase("everyone")) {
                    PHBWebSocket.sendWSForAll(enviar);
                }

                /// @staff
                else if (event.habbo.getHabboInfo().getRank().getPermissions().get("acc_mention_staff").setting == PermissionSetting.ALLOWED && para.equals("staff") || event.habbo.getHabboInfo().getRank().getPermissions().get("acc_mention_staff").setting == PermissionSetting.ALLOWED && para.equals("sa")) {
                    for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
                        if (habbo.getHabboInfo().getRank().getPermissions().get("acc_mention_staff").setting == PermissionSetting.DISALLOWED)
                            continue;
                        PHBWebSocket.sendWSForUser(enviar, habbo);
                    }
                    event.setCancelled(true);
                }

                // @room
                else if (event.habbo.getHabboInfo().getRank().getPermissions().get("acc_mention_room").setting == PermissionSetting.ALLOWED && para.equalsIgnoreCase("room")) {
                    for (Habbo habbo : event.habbo.getClient().getHabbo().getHabboInfo().getCurrentRoom().getHabbos()) {
                        PHBWebSocket.sendWSForUser(enviar, habbo);
                    }
                }

                // @friends
                else if (event.habbo.getHabboInfo().getRank().getPermissions().get("acc_mention_friends").setting == PermissionSetting.ALLOWED && para.equalsIgnoreCase("friends") || event.habbo.getHabboInfo().getRank().getPermissions().get("acc_mention_friends").setting == PermissionSetting.ALLOWED && para.equalsIgnoreCase("amigos")) {
                    for (MessengerBuddy user : event.habbo.getClient().getHabbo().getMessenger().getFriends().values()) {
                        if(user.getOnline() == 0)
                            continue;
                        Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(user.getUsername());
                        if(habbo == null)
                            continue;
                        PHBWebSocket.sendWSForUser(enviar, habbo);
                    }
                }

                /// @user
                else if (event.habbo.getHabboInfo().getRank().getPermissions().get("acc_mention_user").setting == PermissionSetting.ALLOWED) {
                    Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(para);
                    if (habbo == null || !habbo.isOnline()) {
                        event.habbo.whisper(Emulator.getTexts().getValue("phbsockets.mention.invaliduser"));
                    } else if (habbo.getHabboInfo().getId() == event.habbo.getHabboInfo().getId()) {
                        event.habbo.whisper(Emulator.getTexts().getValue("phbsockets.mention.needy"));
                    } else {
                        PHBWebSocket.sendWSForUser(enviar, habbo);
                    }
                }
            }
        }
    }
}