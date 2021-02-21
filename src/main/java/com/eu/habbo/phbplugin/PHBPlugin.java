package com.eu.habbo.phbplugin;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.ItemInteraction;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.ICallable;
import com.eu.habbo.messages.PacketManager;
import com.eu.habbo.messages.incoming.Incoming;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbplugin.override_packets.FurnitureClickedEvent;
import com.eu.habbo.phbplugin.override_packets.HabboPurchasesCatalogItemEvent;
import com.eu.habbo.phbplugin.override_packets.incoming.OverrideRoomPickupItemEvent;
import com.eu.habbo.phbplugin.interactiontypes.*;
import com.eu.habbo.phbplugin.interactiontypes.botem.InteractionBotemHead;
import com.eu.habbo.phbplugin.interactiontypes.botem.InteractionBotemLegs;
import com.eu.habbo.phbplugin.interactiontypes.botem.InteractionBotemPlanet;
import com.eu.habbo.phbplugin.override_packets.incoming.OverrideRequestMarketplaceConfigEvent;
import com.eu.habbo.phbplugin.override_packets.incoming.OverrideRequestUserProfileEvent;
import com.eu.habbo.phbplugin.override_packets.incoming.OverrideRequestWearingBadgesEvent;
import com.eu.habbo.phbplugin.override_packets.incoming.OverrideYoutubeRequestPlaylists;
import com.eu.habbo.phbplugin.override_packets.incoming.marketplace.OverrideBuyItemEvent;
import com.eu.habbo.phbplugin.override_packets.incoming.marketplace.OverrideSellItemEvent;
import com.eu.habbo.phbplugin.override_packets.prefixonome.OverrideRoomUserShoutEvent;
import com.eu.habbo.phbplugin.override_packets.prefixonome.OverrideRoomUserTalkEvent;
import com.eu.habbo.phbplugin.override_packets.prefixonome.OverrideRoomUserWhisperEvent;
import com.eu.habbo.phbplugin.room.RoomLoaded;
import com.eu.habbo.phbplugin.utils.SimpleCacheManager;
import com.eu.habbo.phbplugin.websockets.WebSocketManager;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.*;
import com.eu.habbo.phbplugin.wireds.effects.*;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadItemsManagerEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.users.*;
import com.eu.habbo.messages.incoming.MessageHandler;
import java.lang.reflect.Field;
import java.sql.*;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import com.eu.habbo.plugin.events.users.catalog.UserCatalogItemPurchasedEvent;
import gnu.trove.map.hash.THashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static com.eu.habbo.phbplugin.eventloader.loadAll.loadAll;
import static com.eu.habbo.phbplugin.eventloader.RegisterCommandsPermissions.checkDatabase;
import static com.eu.habbo.phbplugin.chat.SistemaMencao.Mencao;

public class PHBPlugin extends HabboPlugin implements EventListener {
    public static PHBPlugin INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    public Integer UsersPeak = 0;
    public Integer RoomsPeak = 0;
    public Integer Last_UsersPeak = 0;
    public Integer Last_RoomsPeak = 0;

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
        Emulator.getPluginManager().registerEvents(this.INSTANCE, new HabboPurchasesCatalogItemEvent());
        Emulator.getPluginManager().registerEvents(this.INSTANCE, new RoomLoaded());

        if (Emulator.isReady) {
            //AfkCommand.startBackgroundThread();
            checkDatabase();

            /// Furnidata command
            final ICallable callable1 = (ICallable)new FurnitureClickedEvent();
            Emulator.getGameServer().getPacketManager().registerCallable(Integer.valueOf(99), callable1);
            Emulator.getGameServer().getPacketManager().registerCallable(Integer.valueOf(210), callable1);
        }
    }

    /// Replace incoming
    public static void IncomingReplaces() {
        final PacketManager packetManager = Emulator.getGameServer().getPacketManager();
        Field f = null;
        THashMap<Integer, Class<? extends MessageHandler>> incoming = null;
        try {
            f = PacketManager.class.getDeclaredField("incoming");
            f.setAccessible(true);
            incoming = (THashMap<Integer, Class<? extends MessageHandler>>)f.get(packetManager);

            /// Prefixo e cor de nome
            incoming.remove((Object)1314);
            incoming.remove((Object)2085);
            incoming.remove((Object)1543);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(1314), (Class) OverrideRoomUserTalkEvent.class);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(2085), (Class) OverrideRoomUserShoutEvent.class);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(1543), (Class) OverrideRoomUserWhisperEvent.class);

            /// OverrideRoomPickupItemEvent
            incoming.remove((Object)3456);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(3456), (Class) OverrideRoomPickupItemEvent.class);

            // TriggerColorWheelEventOverride
            incoming.remove((Object)2144);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(2144), (Class) TriggerColorWheelEventOverride.class);

            // OverrideRequestWearingBadgesEvent
            incoming.remove((Object)2091);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(2091), (Class) OverrideRequestWearingBadgesEvent.class);

            /// OverrideRequestMarketplaceConfigEvent
            incoming.remove((Object)2597);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(2597), (Class) OverrideRequestMarketplaceConfigEvent.class);

            // RequestUserProfileEvent;
            incoming.remove((Object)3265);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(3265), (Class) OverrideRequestUserProfileEvent.class);

            // BuyItemEvent;
            incoming.remove((Object)1603);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(1603), (Class) OverrideBuyItemEvent.class);

            // SellItemEvent;
            incoming.remove((Object)3447);
            Emulator.getGameServer().getPacketManager().registerHandler(Integer.valueOf(3447), (Class) OverrideSellItemEvent.class);

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @EventHandler
    public void onUserTalk(com.eu.habbo.plugin.events.users.UserTalkEvent event) {
        Mencao(event);
    }

    @Override
    public void onDisable() {
        Emulator.getGameServer().getPacketManager().unregisterCallables(Integer.valueOf(99));
        Emulator.getGameServer().getPacketManager().unregisterCallables(Integer.valueOf(210));
        WebSocketManager.getInstance().stop();
        WebSocketManager.getInstance().Dispose();
    }

    @Override
    public boolean hasPermission(Habbo habbo, String s) {
        return false;
    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {
        checkDatabase();
        //AfkCommand.startBackgroundThread();
        loadAll();
        IncomingReplaces();
        LOGGER.info("[PHB Plugin] - O plugin foi iniciado!");

        /// Furnidata command
        final ICallable callable1 = (ICallable)new FurnitureClickedEvent();
        Emulator.getGameServer().getPacketManager().registerCallable(Integer.valueOf(99), callable1);
        Emulator.getGameServer().getPacketManager().registerCallable(Integer.valueOf(210), callable1);

        /// Peak System
        if(Integer.valueOf(Emulator.getConfig().getValue("phbplugin.peak.enabled")) == 1) {
            Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                public void run() {
                    PHBPlugin.Peak();
                }
            }, 0, Integer.valueOf(Emulator.getConfig().getValue("phbplugin.peak.time")) * 1000);
        }

        /// Websocket
        //add missing db entries
        Emulator.getConfig().register("ws.host", "127.0.0.1");
        Emulator.getConfig().register("ws.port", "8443");
        Emulator.getConfig().register("ws.cert.pass", "MUDEISSO");

        WebSocketManager.Init();
        WebSocketManager.getInstance().initializePipeline();
        WebSocketManager.getInstance().connect();

        Emulator.getLogging ().logStart ( "Servidor Websocket iniciado em " +
                (WebSocketManager.getInstance().isSSL() ? "wss" : "ws") + "://" +
                WebSocketManager.getInstance().getHost() + ":" + WebSocketManager.getInstance().getPort());

        //replacing youtube tv packet
        PacketManager packetManager = Emulator.getGameServer().getPacketManager();
        Field f = PacketManager.class.getDeclaredField("incoming");
        f.setAccessible(true);
        THashMap<Integer, Class<? extends MessageHandler>> incoming = (THashMap<Integer, Class<? extends MessageHandler>>)f.get(packetManager);
        incoming.remove(Incoming.YoutubeRequestPlaylists);
        Emulator.getGameServer().getPacketManager().registerHandler(Incoming.YoutubeRequestPlaylists, OverrideYoutubeRequestPlaylists.class);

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

    @EventHandler
    public void onUserCreditsEvent(UserCreditsEvent e) throws InterruptedException {
        PHBPlugin.sendWSForUser(new UpdateCreditsComposer(e.credits), e.habbo);
    }

    @EventHandler
    public void UserEnterRoomEvent(UserEnterRoomEvent event) throws InterruptedException {
        PHBPlugin.sendWSForUser(new EntryRoomComposer(event.room.getId()), event.habbo);
    }

    @EventHandler
    public void UserExitRoomEvent(UserExitRoomEvent event) throws InterruptedException {
        PHBPlugin.sendWSForUser(new ExitRoomComposer(), event.habbo);
    }

    @EventHandler
    public void onLoadItemsManager(EmulatorLoadItemsManagerEvent e) throws IllegalAccessException, NoSuchFieldException {
        LOGGER.info("[PHB Plugin] - Carregando interacoes de mobis...");

        /// Mobis
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("arcas", InteractionArcas.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("namecolor", InteractionCorNome.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("prefixcolor", InteractionCorPrefixo.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("loteria", InteractionLoteria.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("prefixname", InteractionPrefixo.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("televisao", InteractionAlternativeYoutubeTV.class));

        /// Wireds
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_moveusertofurni_phb", WiredEffectUserWalkToFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_sendusertoroom_phb", WiredEffectSendUserToRoom.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userdance_phb", WiredEffectGiveUserDance.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_usereffect_phb", WiredEffectGiveUserEffect.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userhanditem_phb", WiredEffectGiveUserHanditem.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userfreeze_phb", WiredEffectFreezeUserEffect.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_senduservideoimagesocket_phb", WiredEffectSendUserVideoImage.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_closedices_phb", WiredEffectCloseDices.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givebadge_phb", WiredEffectGiveUserBadge.class)); // nao testado
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givefurni_phb", WiredEffectGiveUserFurni.class)); // nao testado
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givecredits_phb", WiredEffectGiveUserCredits.class)); // nao testado
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_giveduckets_phb", WiredEffectGiveUserDuckets.class)); // nao testado
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givediamonds_phb", WiredEffectGiveUserDiamonds.class)); // nao testado
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givepoints_phb", WiredEffectGiveUserPoints.class)); // nao testado

        /// Botem
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_leg", InteractionBotemPlanet.class)); // nao testado
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_head", InteractionBotemHead.class)); // nao testado
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_planet", InteractionBotemLegs.class)); // nao testado

    }

    public static void sendWSForAll(OutgoingWebMessage enviar) {
        for (Map.Entry<Integer, Habbo> set : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
            Habbo habbo2 = set.getValue();
            if (habbo2.isOnline()) {
                try {
                    sendWSForUser(enviar, habbo2);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void sendWSForAllEvent(OutgoingWebMessage enviar)  {
        for (Map.Entry<Integer, Habbo> set : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
            Habbo habbo2 = set.getValue();
            if (habbo2.isOnline()) {
                if (habbo2.getHabboStats().cache.get("event_alert").toString().equals("false")) {
                    habbo2.whisper(Emulator.getTexts().getValue("commands.text.cmd_eventalert.disabledtext"));
                } else {
                    try {
                        sendWSForUser(enviar, habbo2);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public static void sendWSForUser(OutgoingWebMessage enviar, Habbo user) throws InterruptedException {

        Boolean enviado = false;
        Integer tentativa = 0;
        Boolean tentardnv = true;

        while(tentardnv){
            if(tentativa >= 10) {
                tentardnv = false;
                return;
            }
            if(enviado == false) {
                WebSocketClient wsClient = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(user.getHabboInfo().getId());
                if (wsClient != null) {
                    wsClient.sendMessage(enviar);
                    enviado = true;
                    tentardnv = false;
                } else {
                    enviado = false;
                    tentardnv = true;
                    tentativa = tentativa + 1;
                    new Thread().sleep(300);
                }
            } else {
                tentardnv = false;
                return;
            }
        }
    }

    public static void Peak(){

        if(INSTANCE.Last_RoomsPeak != INSTANCE.RoomsPeak && INSTANCE.Last_UsersPeak != INSTANCE.UsersPeak) {
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `graficos_phbplugin` (`onlines`, `quartos`, `timestamp`) VALUES (?,?,?);", Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, INSTANCE.UsersPeak);
                pstmt.setInt(2, INSTANCE.RoomsPeak);
                pstmt.setInt(3, Emulator.getIntUnixTimestamp());
                pstmt.execute();
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
            INSTANCE.Last_RoomsPeak = INSTANCE.RoomsPeak;
            INSTANCE.Last_UsersPeak = INSTANCE.UsersPeak;
        }
    }

    @EventHandler
    public void onUserDisconnectEvent(UserDisconnectEvent e) {

        SimpleCacheManager.getInstance().put("respect-" + e.habbo.getHabboInfo().getId(), e.habbo.getHabboStats().respectPointsToGive);
        SimpleCacheManager.getInstance().put("respectPet-" + e.habbo.getHabboInfo().getId(), e.habbo.getHabboStats().petRespectPointsToGive);

        WebSocketClient conn = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(e.habbo.getHabboInfo().getId());
        if(conn != null) {
            WebSocketManager.getInstance().getClientManager().disposeClient(conn);
        }
    }

    @EventHandler
    public static void onUserLoginEvent(UserLoginEvent event){

        if(Integer.valueOf(Emulator.getConfig().getValue("phbplugin.habboair.alertaincompativel.enabled")) == 1) {
              if (event.habbo.getHabboInfo().getSso().contains(Emulator.getConfig().getValue("phbplugin.habboair.prefixsso"))) {
                    event.habbo.getHabboStats().cache.put("habboair", "true");
              } else {
                    event.habbo.getHabboStats().cache.put("habboair", "false");
              }
        } else {
                    event.habbo.getHabboStats().cache.put("habboair", "false");
        }

        WebSocketClient conn = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(event.habbo.getHabboInfo().getId());
        if(conn != null) {
            conn.sendMessage(new SessionDataComposer(event.habbo.getHabboInfo().getId(), event.habbo.getHabboInfo().getUsername(), event.habbo.getHabboInfo().getCredits(), event.habbo.getHabboInfo().getLook()));
        }

        /// Sistema de Peak
        if(Emulator.getGameEnvironment().getHabboManager().getOnlineCount() > INSTANCE.UsersPeak) {
            INSTANCE.UsersPeak = Emulator.getGameEnvironment().getHabboManager().getOnlineCount();
        }
        if(Emulator.getGameEnvironment().getRoomManager().loadedRoomsCount() > INSTANCE.RoomsPeak) {
            INSTANCE.RoomsPeak = Emulator.getGameEnvironment().getRoomManager().loadedRoomsCount();
        }

        /// Carrega variáveis em cachê
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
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
                }
            }
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }

        /// Respeitos

        /*
        ALTER TABLE `permissions`
	    ADD COLUMN `respects` INT(11) NOT NULL DEFAULT '3' AFTER `level`,
	    ADD COLUMN `respectspet` INT(11) NOT NULL DEFAULT '3' AFTER `respects`;
         */


        if(SimpleCacheManager.getInstance().get("respect-"+event.habbo.getHabboInfo().getId()) == null) {
            SimpleCacheManager.getInstance().put("respect-" + event.habbo.getHabboInfo().getId(), event.habbo.getHabboInfo().getRank().getVariables().get("respects"));
            SimpleCacheManager.getInstance().put("respectPet-" + event.habbo.getHabboInfo().getId(), event.habbo.getHabboInfo().getRank().getVariables().get("respectspet"));
            event.habbo.getHabboStats().respectPointsToGive = Integer.valueOf(event.habbo.getHabboInfo().getRank().getVariables().get("respects"));
            event.habbo.getHabboStats().petRespectPointsToGive = Integer.valueOf(event.habbo.getHabboInfo().getRank().getVariables().get("respectspet"));
        } else {
            event.habbo.getHabboStats().respectPointsToGive = Integer.valueOf(SimpleCacheManager.getInstance().get("respect-"+event.habbo.getHabboInfo().getId()).toString());
            event.habbo.getHabboStats().petRespectPointsToGive = Integer.valueOf(SimpleCacheManager.getInstance().get("respectPet-"+event.habbo.getHabboInfo().getId()).toString());
        }


    }

    @EventHandler
    public static void onFurnitureBought(final UserCatalogItemPurchasedEvent event)
    {
        if(Integer.valueOf(Emulator.getConfig().getValue("phbplugin.comprasltd.alert.enabled")) == 1) {

            if (event.catalogItem.getBaseItems().size() == 1) {
                if (!event.catalogItem.isLimited())
                    return;

                if (event.habbo.getHabboInfo().getRank().getPermissions().get("acc_hotel.alert.ltd.buy").setting == PermissionSetting.DISALLOWED)
                    return;

                HabboItem firstItem = (HabboItem) event.itemsList.toArray()[0];
                THashMap<String, String> points_keys = new THashMap<String, String>();
                points_keys.put("display", "BUBBLE");
                points_keys.put("image", Emulator.getConfig().getValue("path.furniture.icons") + "" + firstItem.getBaseItem().getFullName() + "_icon.png");
                points_keys.put("message", Emulator.getTexts().getValue("generic.furniture.bought")
                        .replace("%is_limited%", event.catalogItem.isLimited() ? " LTD " : " ")
                        .replace("%limited_display%", event.catalogItem.isLimited() ? " " + firstItem.getLimitedSells() + "/" + event.catalogItem.getLimitedStack() : "")
                        .replace("%itemname%", event.catalogItem.getName())
                        .replace("%username%", event.habbo.getHabboInfo().getUsername())
                        .replace("%amount%", event.itemsList.size() == 1 ? "o" : event.itemsList.size() + ""));
                Emulator.getGameServer().getGameClientManager().sendBroadcastResponse((new BubbleAlertComposer("boughtfurniture", points_keys)));
            }
        }
    }

    @EventHandler
    public static void onStaffCommands(UserCommandEvent event) {

        /*
        CREATE TABLE `phbcommandlogs` (
	`user_id` INT(11) NOT NULL,
	`room_id` INT(11) NOT NULL,
	`timestamp` INT(11) NOT NULL,
	`command` VARCHAR(256) NOT NULL DEFAULT '' COLLATE 'latin1_swedish_ci',
	`params` VARCHAR(256) NOT NULL DEFAULT '' COLLATE 'latin1_swedish_ci',
	`succes` ENUM('no','yes') NOT NULL DEFAULT 'yes' COLLATE 'latin1_swedish_ci',
	INDEX `user_id` (`user_id`) USING BTREE,
	INDEX `user_data` (`user_id`, `timestamp`) USING BTREE,
	INDEX `command` (`command`) USING BTREE
    )
    COLLATE='latin1_swedish_ci'
    ENGINE=MyISAM
    ROW_FORMAT=DYNAMIC
       ;
         */

        String message = "";
        for (String s : event.args) {
            message += s + " ";
        }

        Integer roomid = 0;
        if(event.habbo.getHabboInfo().getCurrentRoom() != null)
            roomid = event.habbo.getHabboInfo().getCurrentRoom().getId();

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("INSERT INTO phbcommandlogs (user_id, room_id, timestamp, command, params, succes) VALUES (?,?,?,?,?,?);")) {
            statement.setInt(1, event.habbo.getHabboInfo().getId());
            statement.setInt(2, roomid);
            statement.setInt(3, Emulator.getIntUnixTimestamp());
            statement.setString(4, "");
            statement.setString(5, message);
            statement.setString(6, event.succes ? "yes" : "no");
            statement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }
    }


    public static void main(String[] args)
    {
        System.out.println("Don't run this separately");
    }
}