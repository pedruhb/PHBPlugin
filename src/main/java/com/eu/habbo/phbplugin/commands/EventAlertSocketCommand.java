package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomState;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.websockets.outgoing.common.EventAlertComposer;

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

        /// Nitro Command
        Integer users_nitro = 0;
        for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
        if (habbo.getHabboInfo().getRank().getPermissions().get("cmd_nitro").setting == PermissionSetting.ALLOWED) {
            String nitroEnabled = habbo.getHabboStats().cache.get("nitro_enabled").toString();
            if(nitroEnabled.equals("true") || nitroEnabled.contains("true")) {
                Room room = Emulator.getGameEnvironment().getRoomManager().loadRoom(roomid);
                if(habbo.getHabboInfo().getCurrentRoom() != null) {
                    if (habbo.getHabboInfo().getCurrentRoom().getId() == room.getId()) {
                        //habbo.whisper("Você já está neste quarto.");
                    } else {
                        if(habbo.getHabboInfo().getCurrentRoom() != null) {
                            users_nitro++;
                            habbo.goToRoom(room.getId());
                            habbo.whisper("NITROOOO!");
                        }
                    }
                }
            }
         }
        }

        if(users_nitro > 0){
            gameClient.getHabbo().whisper(users_nitro+" usuários neste quarto estão usando o nitro.");
        }

        /// Envia o alerta
        PHBPlugin.sendWSForAllEvent(new EventAlertComposer(Emulator.getTexts().getValue("commands.text.cmd_eventalert.titulo"),
                Emulator.getTexts().getValue("commands.text.cmd_eventalert.subtitulo"),
                roomName.replace("\"", "'"),
                usuario,
                roomid,
                gameClient.getHabbo().getHabboInfo().getLook()));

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