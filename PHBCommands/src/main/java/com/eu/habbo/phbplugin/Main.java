package com.eu.habbo.phbplugin;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ICallable;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserRemoveComposer;
import com.eu.habbo.messages.outgoing.users.UserDataComposer;
import com.eu.habbo.phbplugin.composers.FurnitureClickedEvent;
import com.eu.habbo.phbplugin.utils.RoomCacheManager;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.furniture.FurniturePlacedEvent;
import com.eu.habbo.plugin.events.rooms.RoomLoadedEvent;
import com.eu.habbo.plugin.events.users.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

import static com.eu.habbo.phbplugin.eventloader.PluginDatabaseRegister.checkPluginDB;
import static com.eu.habbo.phbplugin.eventloader.LoadPermissions.checkDatabase;
import static com.eu.habbo.phbplugin.eventloader.loadAll.loadAll;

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

    @EventHandler
    public void onUserTalk(com.eu.habbo.plugin.events.users.UserTalkEvent event) {
        if (event.habbo.getHabboInfo().getRank().getPermissions().get("acc_override_roomcooldown").setting == PermissionSetting.DISALLOWED) {
            if (event.habbo.getHabboStats().cache.get("ultima_mensagem") != null) {
                Integer roomid = event.habbo.getHabboInfo().getCurrentRoom().getId();
                if (RoomCacheManager.getInstance().get(roomid.toString()) != null) {
                    Integer roomcooldown = Integer.valueOf(RoomCacheManager.getInstance().get(roomid.toString()).toString());
                    Integer ultimamensagem = Integer.valueOf(event.habbo.getHabboStats().cache.get("ultima_mensagem").toString());
                    if (roomcooldown > 0) {
                        if ((ultimamensagem + roomcooldown) > Emulator.getIntUnixTimestamp()) {
                            event.setCancelled(true);
                            event.habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_roomcooldown.whisper").replace("%cooldown%", String.valueOf(Emulator.getIntUnixTimestamp() - (ultimamensagem + roomcooldown)).replace("-", "") ));
                            return;
                        }
                    }
                }
            }
        }
        event.habbo.getHabboStats().cache.put("ultima_mensagem", Emulator.getIntUnixTimestamp());
    }

    @EventHandler
    public void RoomLoadedEvent(RoomLoadedEvent e){
        Integer roomid = e.room.getId();
        try ( Connection connection = Emulator.getDatabase().getDataSource().getConnection();
              PreparedStatement statement = connection.prepareStatement("SELECT phbplugin_cooldown FROM rooms WHERE id = ?")) {
            statement.setInt(1, e.room.getId());
            try (ResultSet set = statement.executeQuery()) {
                if (set.next()) {
                    RoomCacheManager.getInstance().put(roomid.toString(), set.getInt("phbplugin_cooldown"));
                }
            }
        } catch (SQLException error) {
            LOGGER.error(error.toString());
        }
    }

    @EventHandler
    public void FurniturePlacedEvent(FurniturePlacedEvent event) {
        if(event.habbo.getHabboStats().cache.containsKey("ViewInventoryCommand")){
            event.habbo.whisper(Emulator.getTexts().getValue("commands.texts.cmd_inv.onplaceitem"));
            event.setCancelled(true);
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

        // Furnidata command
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
        {}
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
                    event.habbo.getHabboStats().cache.put("prefixo", set.getString("prefixo"));
                    event.habbo.getHabboStats().cache.put("prefixo_cor", set.getString("prefixo_cor"));
                    event.habbo.getHabboStats().cache.put("nome_cor", set.getString("nome_cor"));
                    event.habbo.getHabboStats().cache.put("event_alert", set.getString("event_alert"));
                    event.habbo.getHabboStats().cache.put("sex_enabled", set.getString("sex_enabled"));
                    event.habbo.getHabboStats().cache.put("texto_cor", set.getString("texto_cor"));
                    event.habbo.getHabboStats().cache.put("game_level", set.getString("game_level"));
                    event.habbo.getHabboStats().cache.put("promo_level", set.getString("promo_level"));
                    event.habbo.getHabboStats().cache.put("game_total_level", set.getString("game_total_level"));
                    event.habbo.getHabboStats().cache.put("nitro_enabled", set.getString("nitro_enabled"));
                    event.habbo.getHabboStats().cache.put("loginstaff_pin", set.getString("loginstaff_pin"));
                }
            }
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }
        if(event.habbo.getClient() != null)
         event.habbo.getClient().sendResponse(new UserDataComposer(event.habbo));
    }

    @EventHandler
    public static void UserExecuteCommandEvent(UserExecuteCommandEvent e){
        if(Emulator.getConfig().getInt("phbplugin.blockcmd.enabled") == 1) {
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
                  System.out.println(err);
              }
            }
        }
    }

    public static void main(String[] args)
    {
        System.out.println("Don't run this separately");
    }
}