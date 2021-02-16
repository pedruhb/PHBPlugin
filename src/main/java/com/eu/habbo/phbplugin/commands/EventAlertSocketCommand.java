package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.RoomState;
import com.eu.habbo.habbohotel.users.HabboBadge;
import com.eu.habbo.habbohotel.users.inventory.BadgesComponent;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryBadgesComposer;
import com.eu.habbo.messages.outgoing.users.UserBadgesComposer;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.websockets.WebSocketManager;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.outgoing.common.EventAlert;
import com.eu.habbo.phbplugin.websockets.outgoing.common.YoutubeTVComposer;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import gnu.trove.map.hash.THashMap;

import java.sql.*;
import java.util.Iterator;
import java.util.Map;

public class EventAlertSocketCommand extends Command
{
    public EventAlertSocketCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        String roomName = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getName();
        String usuario = gameClient.getHabbo().getHabboInfo().getUsername();
        Integer roomid = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId();

        if (params.length > 1) {
            StringBuilder message = new StringBuilder();

            for (int i = 1; i < params.length; i++) {
                message.append(params[i]).append(" ");
            }

            roomName = message.toString();
        }

        /// Abre o quarto
        if(Integer.valueOf(Emulator.getConfig().getValue("phbplugin.eventalert.abrirquarto.enabled")) == 1) {
            gameClient.getHabbo().getHabboInfo().getCurrentRoom().setState(RoomState.OPEN);
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_abrirquarto.ok"));
        }

        /// Envia o alerta
        PHBPlugin.sendWSForAllEvent(new EventAlert(Emulator.getTexts().getValue("commands.text.cmd_eventalert.titulo"),
                Emulator.getTexts().getValue("commands.text.cmd_eventalert.subtitulo"),
                roomName.replace("\"", "'"),
                usuario,
                roomid));


      /* WebSocketManager.getInstance().getClientManager().broadcastEventAlert(new EventAlert(Emulator.getTexts().getValue("commands.text.cmd_eventalert.titulo"),
                    Emulator.getTexts().getValue("commands.text.cmd_eventalert.subtitulo"),
                    roomName.replace("\"", "'"),
                    usuario,
                    roomid));
                    */

        //// habboair
        for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
            if(habbo.getHabboStats().cache.get("habboair").equals("true")){
                habbo.whisper( Emulator.getTexts().getValue("commands.text.cmd_eventalert.habboair"));
            }
        }


        /// Fecha quarto
        if(Integer.valueOf(Emulator.getConfig().getValue("phbplugin.eventalert.fecharquarto.enabled")) == 1) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_eventalert.roomclose"));
            FechaQuarto(gameClient.getHabbo());
        }

        /*
        /// Sistema antigo de fakesocket
        JsonObject CreateJson = new JsonObject();
        CreateJson.addProperty("tipo", "eventalert");
        CreateJson.addProperty("titulo", Emulator.getTexts().getValue("commands.text.cmd_eventalert.titulo"));
        CreateJson.addProperty("subtitulo", Emulator.getTexts().getValue("commands.text.cmd_eventalert.subtitulo"));
        CreateJson.addProperty("evento", roomName.replace("\"", "'"));
        CreateJson.addProperty("usuario", usuario);
        CreateJson.addProperty("roomid", roomid);
        String json = CreateJson.toString();

        PHBPlugin.sendJsonForAll(json);
         */

        return true;
    }

    public static void FechaQuarto(Habbo user) throws InterruptedException {
        Emulator.getThreading().run(new Runnable() {
            Boolean runtask = false;
            @Override
            public void run() {
                    if(runtask == true) {
                        runtask = false;
                        user.getHabboInfo().getCurrentRoom().setState(RoomState.LOCKED);
                        user.whisper(Emulator.getTexts().getValue("commands.text.cmd_fecharquarto.ok"));
                        Emulator.getThreading().run(this).cancel(true);
                        return;
                    } else {
                        runtask = true;
                        Emulator.getThreading().run(this, Integer.valueOf(Emulator.getConfig().getValue("phbplugin.eventalert.fecharquarto.tempo")) * 1000);
                    }
            }});
    }
}
