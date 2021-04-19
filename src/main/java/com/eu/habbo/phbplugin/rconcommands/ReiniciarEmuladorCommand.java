package com.eu.habbo.phbplugin.rconcommands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.RoomState;
import com.eu.habbo.habbohotel.rooms.RoomTrade;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.generic.alerts.HotelWillCloseInMinutesComposer;
import com.eu.habbo.messages.rcon.RCONMessage;
import com.eu.habbo.threading.runnables.ShutdownEmulator;
import com.google.gson.Gson;

import java.io.File;
import java.io.IOException;

public class ReiniciarEmuladorCommand extends RCONMessage<ReiniciarEmuladorCommand.JsonRecebido> {

    public ReiniciarEmuladorCommand() {
        super(JsonRecebido.class);
    }

    @Override
    public void handle(Gson gson, JsonRecebido object) {

        RoomTrade.TRADING_ENABLED = false;
        Emulator.getGameServer().getGameClientManager().sendBroadcastResponse(new HotelWillCloseInMinutesComposer(0).compose());

        try {
            File f = new File("Arcturus.exe");
            Runtime.getRuntime().exec("cmd.exe /c start "+f.getAbsolutePath());

            RoomTrade.TRADING_ENABLED = false;
            Emulator.getThreading().run(new ShutdownEmulator(new HotelWillCloseInMinutesComposer(0).compose()), 0);
            this.message = "ok";
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    static class JsonRecebido {
    }
}