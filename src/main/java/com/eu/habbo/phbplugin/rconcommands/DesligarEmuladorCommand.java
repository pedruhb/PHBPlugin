package com.eu.habbo.phbplugin.rconcommands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.RoomTrade;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.generic.alerts.HotelWillCloseInMinutesComposer;
import com.eu.habbo.messages.rcon.RCONMessage;
import com.eu.habbo.threading.runnables.ShutdownEmulator;
import com.google.gson.Gson;

public class DesligarEmuladorCommand extends RCONMessage<DesligarEmuladorCommand.JsonRecebido> {

    public DesligarEmuladorCommand() {
        super(JsonRecebido.class);
    }

    @Override
    public void handle(Gson gson, JsonRecebido object) {
        RoomTrade.TRADING_ENABLED = false;
        Emulator.getThreading().run(new ShutdownEmulator(new HotelWillCloseInMinutesComposer(0).compose()), 5000);
        this.message = "ok";
    }

    static class JsonRecebido {
    }
}