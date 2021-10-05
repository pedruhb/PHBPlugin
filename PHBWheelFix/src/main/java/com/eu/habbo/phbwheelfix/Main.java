package com.eu.habbo.phbwheelfix;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.PacketManager;
import com.eu.habbo.messages.incoming.Incoming;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import gnu.trove.map.hash.THashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
    }

    @Override
    public boolean hasPermission(Habbo habbo, String s) {
        return false;
    }

    @Override
    public void onDisable() throws Exception {

    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {

        LOGGER.info("[PHBWheelFix] Started!");

        final PacketManager packetManager = Emulator.getGameServer().getPacketManager();
        Field f = null;
        THashMap<Integer, Class<? extends MessageHandler>> incoming = null;
        try {
            f = PacketManager.class.getDeclaredField("incoming");
            f.setAccessible(true);
            incoming = (THashMap<Integer, Class<? extends MessageHandler>>)f.get(packetManager);
            incoming.remove(Incoming.TriggerColorWheelEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.TriggerColorWheelEvent, (Class) TriggerColorWheelEventOverride.class);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args)
    {
        System.out.println("Don't run this separately");
    }
}