package com.eu.habbo.phbplugin.chat;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.RoomChatType;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.MencaoComposer;

public class SistemaMencao  {

    public static void Mencao(com.eu.habbo.plugin.events.users.UserTalkEvent event) {
        String fromPlayer = event.habbo.getHabboInfo().getUsername();
        String mensagem = event.chatMessage.getMessage();
        Integer roomid = event.habbo.getHabboInfo().getCurrentRoom().getId();
        Integer rank = event.habbo.getHabboInfo().getRank().getId();
        Integer rankmencaostaff = Integer.valueOf(Emulator.getConfig().getValue("phbplugin.mencao.staff.minrank"));
        Integer rankmencaoeveryone = Integer.valueOf(Emulator.getConfig().getValue("phbplugin.mencao.everyone.minrank"));

        if (event.habbo.getHabboStats().cache.contains("respondermencao")) {
            Habbo habbo2 = Emulator.getGameEnvironment().getHabboManager().getHabbo(event.habbo.getHabboStats().cache.get("respondermencao").toString());
            if (habbo2 != null) {
                try {
                    PHBPlugin.sendWSForUser(new MencaoComposer("@" + habbo2.getHabboInfo().getUsername() + " " + mensagem, fromPlayer, roomid), habbo2);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                event.habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.responder").replace("%username%", habbo2.getHabboInfo().getUsername()));

               /* if(!event.habbo.getHabboStats().cache.get("texto_cor").equals("black") && !event.habbo.getHabboStats().cache.get("texto_cor").equals("off")) {
                    event.chatMessage.setMessage("@" + event.habbo.getHabboStats().cache.get("texto_cor") + "@  @" + habbo2.getHabboInfo().getUsername() + " " + mensagem);
                }
                else {*/
                    event.chatMessage.setMessage("@" + habbo2.getHabboInfo().getUsername() + " " + mensagem);
                //}
                event.habbo.getHabboStats().cache.remove("respondermencao");
            } else {
                event.habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.useroff"));
            }
            event.habbo.getHabboStats().cache.remove("respondermencao");
        }

        if (mensagem.length() > 3) {
            if (mensagem.startsWith("@")) {
                String mensagemCortada = mensagem.substring(1);
                String[] mensagemsplitada = mensagemCortada.split(" ");
                String para = mensagemsplitada[0];
                OutgoingWebMessage enviar = new MencaoComposer(mensagem, fromPlayer, roomid);
                if (rank > rankmencaoeveryone && para.toLowerCase().equals("everyone")) {
                    PHBPlugin.sendWSForAll(enviar);
                    //// habboair
                    for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
                        if (habbo.getHabboStats().cache.get("habboair").equals("true")) {
                            habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.nows").replace("%username%", fromPlayer).replace("%mensagem%", mensagem));
                        }
                    }
                } else if (rank > rankmencaostaff && para.equals("staff") || rank > rankmencaostaff && para.equals("sa")) {
                    for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
                        Integer rankuser = habbo.getHabboInfo().getRank().getId();
                        if (rankuser > rankmencaostaff) {
                            try {
                                PHBPlugin.sendWSForUser(enviar, habbo);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    event.setCancelled(true);
                } else if (rank > rankmencaostaff && para.toLowerCase().equals("room")) {
                    for (Habbo habbo : event.habbo.getClient().getHabbo().getHabboInfo().getCurrentRoom().getHabbos()) {
                        try {
                            PHBPlugin.sendWSForUser(enviar, habbo);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(para);
                    if (habbo == null || !habbo.isOnline()) {
                        event.habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.useroff"));
                    } else if (habbo.getHabboInfo().getId() == event.habbo.getHabboInfo().getId()) {
                        event.habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.auto"));
                    } else {
                        try {
                            PHBPlugin.sendWSForUser(enviar, habbo);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

        if (!mensagem.startsWith(":")) {
            if(!event.habbo.getHabboStats().cache.get("texto_cor").equals("black") && !event.habbo.getHabboStats().cache.get("texto_cor").equals("off"))
                event.chatMessage.setMessage("@" + event.habbo.getHabboStats().cache.get("texto_cor") + "@" + mensagem);
        }

    }
}