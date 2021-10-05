package com.eu.habbo.phbrconcommands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.eu.habbo.phbrconcommands.eventloader.loadAll.loadAll;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);

        if (Emulator.isReady) {
            loadAll();
        }
    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {
       loadAll();
    }

    @Override
    public void onDisable() throws Exception {

    }

    @Override
    public boolean hasPermission(Habbo habbo, String s) {
        return false;
    }


    public static void main(String[] args) {
        System.out.println("Don't run this separately");
    }
}