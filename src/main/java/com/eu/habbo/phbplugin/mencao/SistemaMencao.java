package com.eu.habbo.phbplugin.mencao;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.websockets.WebSocketManager;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.HelloWorldComposer;
import com.eu.habbo.phbplugin.websockets.outgoing.common.MencaoComposer;
import com.google.gson.JsonObject;

public class SistemaMencao  {

    public static void Mencao(com.eu.habbo.plugin.events.users.UserTalkEvent event) {
        /// Variáveis
        String fromPlayer = event.habbo.getHabboInfo().getUsername();
        String mensagem = event.chatMessage.getMessage();
        Integer roomid = event.habbo.getHabboInfo().getCurrentRoom().getId();
        Integer rank = event.habbo.getHabboInfo().getRank().getId();
        Integer rankmencaostaff = Integer.valueOf(Emulator.getConfig().getValue("phbplugin.mencao.staff.minrank"));
        Integer rankmencaoeveryone = Integer.valueOf(Emulator.getConfig().getValue("phbplugin.mencao.everyone.minrank"));

        /// Sistema de resposta de menção
        if(event.habbo.getHabboStats().cache.contains("respondermencao")){

            Habbo habbo2 = Emulator.getGameEnvironment().getHabboManager().getHabbo(event.habbo.getHabboStats().cache.get("respondermencao").toString());

            if (habbo2 != null) {

                /*
                JsonObject CreateJson = new JsonObject();
                CreateJson.addProperty("tipo", "mencao");
                CreateJson.addProperty("mensagem", "@"+habbo2.getHabboInfo().getUsername()+" "+mensagem);
                CreateJson.addProperty("remetente", fromPlayer);
                CreateJson.addProperty("quarto", roomid);
                String json = CreateJson.toString();

                PHBPlugin.sendJsonForUser(json,habbo2.getHabboInfo().getId());
                 */


                /// Envia menção
                try {
                    PHBPlugin.sendWSForUser(new MencaoComposer("@"+habbo2.getHabboInfo().getUsername()+" "+mensagem,fromPlayer,roomid), habbo2);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                /*WebSocketClient wsClient = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(habbo2.getHabboInfo().getId());
                if(wsClient != null) {
                    wsClient.sendMessage(new MencaoComposer("@"+habbo2.getHabboInfo().getUsername()+" "+mensagem,fromPlayer,roomid));
                }*/

                event.habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.responder").replace("%username%", habbo2.getHabboInfo().getUsername()));
                event.setCancelled(true);
                event.habbo.talk("@"+habbo2.getHabboInfo().getUsername()+" "+mensagem);

            } else {
                event.habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.useroff"));
            }

            event.habbo.getHabboStats().cache.remove("respondermencao");
        }


        /// Sistema de menção
        if(mensagem.length() > 3)
            if(mensagem.startsWith("@")) {

                /// Pega o destinatário da menção
                String mensagemCortada = mensagem.substring(1);
                String[] mensagemsplitada = mensagemCortada.split(" ");
                String para = mensagemsplitada[0];

                OutgoingWebMessage enviar = new MencaoComposer(mensagem,fromPlayer,roomid);

                /*
                JsonObject CreateJson = new JsonObject();
                CreateJson.addProperty("tipo", "mencao");
                CreateJson.addProperty("mensagem", mensagem);
                CreateJson.addProperty("remetente", fromPlayer);
                CreateJson.addProperty("quarto", roomid);
                String json = CreateJson.toString();
                */

                if (rank > rankmencaoeveryone && para.toLowerCase().equals("everyone")) {
                    //PHBPlugin.sendJsonForAll(json);
                    //WebSocketManager.getInstance().getClientManager().broadcastMessage(enviar);
                    PHBPlugin.sendWSForAll(enviar);
                    //// habboair
                    for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
                        if(habbo.getHabboStats().cache.get("habboair").equals("true")){
                            habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.nows").replace("%username%", fromPlayer).replace("%mensagem%", mensagem));
                        }
                    }
                } else if (rank > rankmencaostaff && para.equals("staff") || rank > rankmencaostaff && para.equals("sa")) {
                    for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
                        Integer rankuser = habbo.getHabboInfo().getRank().getId();
                        if(rankuser > 10) {
                          /*  WebSocketClient wsClient = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(habbo.getHabboInfo().getId());
                            if(wsClient != null) {
                                wsClient.sendMessage(enviar);
                            } else {
                                habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.nows").replace("%username%", fromPlayer).replace("%mensagem%", mensagem));
                            }*/
                            try {
                                PHBPlugin.sendWSForUser(enviar, habbo);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    event.setCancelled(true);
                } else if (rank > rankmencaostaff && para.toLowerCase().equals("room")) {
                    //PHBPlugin.sendJsonForUser(json,habbo.getHabboInfo().getId());
                    /*WebSocketClient wsClient = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(habbo.getHabboInfo().getId());
                        if(wsClient != null) {
                            wsClient.sendMessage(enviar);
                        } else {
                            habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.nows").replace("%username%", fromPlayer).replace("%mensagem%", mensagem));
                        }*/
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

                        /*
                        //Integer userId = habbo.getHabboInfo().getId();
                        WebSocketClient wsClient = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(habbo.getHabboInfo().getId());
                        if(wsClient != null) {
                            wsClient.sendMessage(enviar);
                        } else {
                            habbo.whisper(Emulator.getTexts().getValue("phbplugin.text.mencao.nows").replace("%username%", fromPlayer).replace("%mensagem%", mensagem));
                        }
                        //PHBPlugin.sendWSForUser(json,userId);
                        */

                    }
                }
            }
    }
}
