package com.eu.habbo.phbsockets;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.ItemInteraction;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ICallable;
import com.eu.habbo.messages.PacketManager;
import com.eu.habbo.messages.incoming.Incoming;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.phbsockets.interactiontypes.*;
import com.eu.habbo.phbsockets.composers.FurnitureClickedEvent;
import com.eu.habbo.phbsockets.composers.HabboPurchasesCatalogItemEvent;
import com.eu.habbo.phbsockets.composers.incoming.*;
import com.eu.habbo.phbsockets.websockets.PHBWebSocket;
import com.eu.habbo.phbsockets.websockets.WebSocketManager;
import com.eu.habbo.phbsockets.websockets.clients.WebSocketClient;
import com.eu.habbo.phbsockets.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbsockets.websockets.outgoing.common.*;
import com.eu.habbo.phbsockets.wireds.effects.*;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadItemsManagerEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.users.*;
import gnu.trove.map.hash.THashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.sql.*;

import static com.eu.habbo.phbsockets.chat.MentionSystem.Mencao;
import static com.eu.habbo.phbsockets.eventloader.PluginDatabaseRegister.checkPluginDB;
import static com.eu.habbo.phbsockets.eventloader.LoadPermissions.checkDatabase;
import static com.eu.habbo.phbsockets.eventloader.loadAll.loadAll;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
        Emulator.getPluginManager().registerEvents(INSTANCE, new HabboPurchasesCatalogItemEvent());

        if (Emulator.isReady) {
            checkDatabase();
            checkPluginDB();
        }
    }

    @Override
    public void onDisable() {
    }

    @Override
    public boolean hasPermission(Habbo habbo, String s) {
        return false;
    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {
        checkDatabase();
        checkPluginDB();
        loadAll();
        LOGGER.info("[PHBCommands ] - Plugin Started!");
    }


    @EventHandler
    public static void onUserLoginEvent(UserLoginEvent event){

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT sex_enabled FROM users WHERE id = ?")) {
            statement.setInt(1, event.habbo.getHabboInfo().getId());
            try (ResultSet set = statement.executeQuery()) {
                if (set.next()) {
                    event.habbo.getHabboStats().cache.put("sex_enabled", set.getString("sex_enabled"));
                }
            }
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        PHBWebSocket.sendWSForUser(new SessionDataComposer(event.habbo.getHabboInfo().getId(), event.habbo.getHabboInfo().getUsername(), event.habbo.getHabboInfo().getCredits(), event.habbo.getHabboInfo().getLook()), event.habbo);
    }

    public static void main(String[] args)
    {
        System.out.println("Don't run this separately");
    }
}