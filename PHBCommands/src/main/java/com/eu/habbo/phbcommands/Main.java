package com.eu.habbo.phbcommands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ICallable;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserRemoveComposer;
import com.eu.habbo.messages.outgoing.users.UserDataComposer;
import com.eu.habbo.phbcommands.composers.FurnitureClickedEvent;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.users.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

import static com.eu.habbo.phbcommands.eventloader.PluginDatabaseRegister.checkPluginDB;
import static com.eu.habbo.phbcommands.eventloader.LoadPermissions.checkDatabase;
import static com.eu.habbo.phbcommands.eventloader.loadAll.loadAll;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public void onEnable() {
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

        LOGGER.info("[PHBCommands] - Plugin Started!");

        final ICallable callable1 = (ICallable)new FurnitureClickedEvent();
        Emulator.getGameServer().getPacketManager().registerCallable(Integer.valueOf(99), callable1);
        Emulator.getGameServer().getPacketManager().registerCallable(Integer.valueOf(210), callable1);

        /// Rosie
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection())
        {
            try (PreparedStatement statement = connection.prepareStatement("UPDATE rooms SET is_forsale = '0' WHERE is_forsale = '1';"))
            {
                statement.execute();
            }
        }
        catch (SQLException e)
        {
            LOGGER.error(e.getMessage());
        }
    }

    public static void UserInvisible(Habbo habbo) throws InterruptedException {
        Emulator.getThreading().run(new Runnable() {
            @Override
            public void run() {
                if(habbo.getHabboInfo().getCurrentRoom() != null){
                    RoomUnit roomUnit = habbo.getRoomUnit();
                    roomUnit.setInvisible(true);
                    habbo.getRoomUnit().getRoom().sendComposer(new RoomUserRemoveComposer(roomUnit).compose());
                    habbo.whisper(Emulator.getTexts().getValue("commands.texts.cmd_invisiblephb.enabled"));
                    Emulator.getThreading().run(this).cancel(true);
                    return;
                } else {
                    Emulator.getThreading().run(this,  500);
                }
            }});
    }

    @EventHandler
    public static void onUserLoginEvent(UserLoginEvent event){
       try ( Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE id = ?")) {
            statement.setInt(1, event.habbo.getHabboInfo().getId());
            try (ResultSet set = statement.executeQuery()) {
                if (set.next()) {
                    event.habbo.getHabboStats().cache.put("game_level", set.getString("game_level"));
                    event.habbo.getHabboStats().cache.put("promo_level", set.getString("promo_level"));
                    event.habbo.getHabboStats().cache.put("game_total_level", set.getString("game_total_level"));
                    event.habbo.getHabboStats().cache.put("loginstaff_pin", set.getString("loginstaff_pin"));
                }
            }
        } catch (SQLException e) {
           LOGGER.error(e.getMessage());
        }
        if(event.habbo.getClient() != null)
         event.habbo.getClient().sendResponse(new UserDataComposer(event.habbo));
    }

    @EventHandler
    public static void UserExecuteCommandEvent(UserExecuteCommandEvent e){
        if(Emulator.getConfig().getInt("phbcommands.blockcmd.enabled") == 1) {
            if (e.habbo.getHabboInfo().getRank().getPermissions().get("acc_override_blockcmd").setting == PermissionSetting.DISALLOWED) {
              try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                   PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) as total FROM phbplugin_roomblockcmd WHERE room_id = ? AND comando = ?;")) {
                  statement.setInt(1, e.habbo.getHabboInfo().getCurrentRoom().getId());
                  statement.setString(2, e.command.permission);
                  try (ResultSet set = statement.executeQuery()) {
                      if (set.next()) {
                          Integer total = set.getInt("total");
                          if (total >= 1) {
                              e.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.command.error"));
                              e.setCancelled(true);
                              return;
                          }
                      }
                  }
              } catch (SQLException err) {
                  LOGGER.error(err.getMessage());
              }
            }
        }
    }

    @EventHandler
    public static void UserTalkEvent(UserTalkEvent event) {
      if (event.chatMessage.getMessage().startsWith(":") && event.habbo.getHabboInfo().getRank().getPermissions().get("cmd_loginstaff").setting == PermissionSetting.ALLOWED) {
            if (event.chatMessage.getMessage().startsWith(":loginstaff") || event.chatMessage.getMessage().startsWith(":pin") || event.chatMessage.getMessage().startsWith(":stafflogin")) {
            } else if (!event.habbo.getHabboStats().cache.containsKey("loginstaff")) {
                event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_loginstaff.error"));
                event.setCancelled(true);
            }
        }
    }

    public static void main(String[] args)
    {
        System.out.println("Don't run this separately");
    }
}