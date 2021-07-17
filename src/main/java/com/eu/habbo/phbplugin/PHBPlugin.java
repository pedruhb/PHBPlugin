package com.eu.habbo.phbplugin;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.ItemInteraction;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.wired.WiredTriggerType;
import com.eu.habbo.messages.ICallable;
import com.eu.habbo.messages.PacketManager;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.incoming.Incoming;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.messages.outgoing.generic.alerts.BubbleAlertComposer;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserRemoveComposer;
import com.eu.habbo.messages.outgoing.users.UserDataComposer;
import com.eu.habbo.phbplugin.composers.outgoing.RoomUserNameChangedComposerPlugin;
import com.eu.habbo.phbplugin.interactiontypes.*;
import com.eu.habbo.phbplugin.interactiontypes.botem.InteractionBotemHead;
import com.eu.habbo.phbplugin.interactiontypes.botem.InteractionBotemLegs;
import com.eu.habbo.phbplugin.interactiontypes.botem.InteractionBotemPlanet;
import com.eu.habbo.phbplugin.composers.FurnitureClickedEvent;
import com.eu.habbo.phbplugin.composers.HabboPurchasesCatalogItemEvent;
import com.eu.habbo.phbplugin.composers.incoming.*;
import com.eu.habbo.phbplugin.composers.incoming.marketplace.OverrideBuyItemEvent;
import com.eu.habbo.phbplugin.composers.incoming.marketplace.OverrideSellItemEvent;
import com.eu.habbo.phbplugin.room.RoomLoaded;
import com.eu.habbo.phbplugin.utils.RespectThread;
import com.eu.habbo.phbplugin.utils.RoomCacheManager;
import com.eu.habbo.phbplugin.websockets.PHBWebSocket;
import com.eu.habbo.phbplugin.websockets.WebSocketManager;
import com.eu.habbo.phbplugin.websockets.clients.WebSocketClient;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.*;
import com.eu.habbo.phbplugin.wireds.WiredHandler;
import com.eu.habbo.phbplugin.wireds.ativadores.*;
import com.eu.habbo.phbplugin.wireds.condicoes.*;
import com.eu.habbo.phbplugin.wireds.efeitos.*;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadItemsManagerEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.furniture.FurnitureDiceRolledEvent;
import com.eu.habbo.plugin.events.furniture.FurniturePlacedEvent;
import com.eu.habbo.plugin.events.marketplace.MarketPlaceItemSoldEvent;
import com.eu.habbo.plugin.events.navigator.NavigatorRoomDeletedEvent;
import com.eu.habbo.plugin.events.rooms.RoomLoadedEvent;
import com.eu.habbo.plugin.events.rooms.UserVoteRoomEvent;
import com.eu.habbo.plugin.events.users.*;
import com.eu.habbo.plugin.events.users.catalog.UserCatalogItemPurchasedEvent;
import gnu.trove.map.hash.THashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import static com.eu.habbo.phbplugin.chat.SistemaMencao.Mencao;
import static com.eu.habbo.phbplugin.eventloader.PluginDatabaseRegister.checkPluginDB;
import static com.eu.habbo.phbplugin.eventloader.LoadPermissions.checkDatabase;
import static com.eu.habbo.phbplugin.eventloader.loadAll.loadAll;

public class PHBPlugin extends HabboPlugin implements EventListener {
    public static PHBPlugin INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    public String PHBPluginVersion = "1.7";

    public Integer UsersPeak = 0;
    public Integer UsersPeakLastInsert = 0;
    public String PeakDate = new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime());
    public Integer MaxUsersOn = 0;

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
        Emulator.getPluginManager().registerEvents(INSTANCE, new HabboPurchasesCatalogItemEvent());
        Emulator.getPluginManager().registerEvents(INSTANCE, new RoomLoaded());

        if (Emulator.isReady) {
            checkDatabase();
            checkPluginDB();
            new RespectThread();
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

            incoming.remove(Incoming.RoomPickupItemEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.RoomPickupItemEvent, (Class) OverrideRoomPickupItemEvent.class);
            incoming.remove(Incoming.TriggerColorWheelEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.TriggerColorWheelEvent, (Class) TriggerColorWheelEventOverride.class);
            incoming.remove(Incoming.RequestWearingBadgesEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.RequestWearingBadgesEvent, (Class) OverrideRequestWearingBadgesEvent.class);
            incoming.remove(Incoming.GetMarketplaceConfigEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.GetMarketplaceConfigEvent, (Class) OverrideRequestMarketplaceConfigEvent.class);
            incoming.remove(Incoming.RequestUserProfileEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.RequestUserProfileEvent, (Class) OverrideRequestUserProfileEvent.class);
            incoming.remove(Incoming.BuyItemEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.BuyItemEvent, (Class) OverrideBuyItemEvent.class);
            incoming.remove(Incoming.SellItemEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.SellItemEvent, (Class) OverrideSellItemEvent.class);
            incoming.remove(Incoming.TradeStartEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.TradeStartEvent, (Class) OverrideTradeStartEvent.class);
            incoming.remove(Incoming.RedeemItemEvent);
            Emulator.getGameServer().getPacketManager().registerHandler(Incoming.RedeemItemEvent, (Class) OverrideRedeemItemEvent.class);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @EventHandler
    public void UserVoteRoomEvent(UserVoteRoomEvent evento){
        WiredHandler.handle(WiredTriggerType.USER_ROOMVOTE, evento.habbo.getRoomUnit(), evento.habbo.getHabboInfo().getCurrentRoom(), null);
    }

    @EventHandler
    public void onUserTalk(com.eu.habbo.plugin.events.users.UserTalkEvent event) {

        /// Room Cooldown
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

        Mencao(event);

        event.habbo.getHabboStats().cache.put("ultima_mensagem", Emulator.getIntUnixTimestamp());

        WiredHandler.handle(WiredTriggerType.USER_TALK, event.habbo.getRoomUnit(), event.habbo.getHabboInfo().getCurrentRoom(), null);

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

        WiredHandler.handle(WiredTriggerType.ROOM_LOADED, null, e.room, null);

    }

    @EventHandler
    public void FurniturePlacedEvent(FurniturePlacedEvent event) {
        if(event.habbo.getHabboStats().cache.containsKey("ViewInventoryCommand")){
            event.habbo.whisper(Emulator.getTexts().getValue("commands.texts.cmd_inv.onplaceitem"));
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void FurnitureDiceRolledEvent(FurnitureDiceRolledEvent event){
        WiredHandler.handle(WiredTriggerType.DICE_ROLLED, event.habbo.getRoomUnit(), event.habbo.getHabboInfo().getCurrentRoom(), null);
    }

    @Override
    public void onDisable() {
        Emulator.getGameServer().getPacketManager().unregisterCallables(Integer.valueOf(99));
        Emulator.getGameServer().getPacketManager().unregisterCallables(Integer.valueOf(210));
        WebSocketManager.getInstance().stop();
        WebSocketManager.getInstance().Dispose();
    }

    @EventHandler
    public void UserTriggerWordFilterEvent(UserTriggerWordFilterEvent event) {
        if (Emulator.getConfig().getInt("phbplugin.wordfilter.alert.enabled") == 1) {
            OutgoingWebMessage enviar = new MencaoComposer(Emulator.getTexts().getValue("phbplugin.wordfilter.alert.text").replace("%username%", event.habbo.getHabboInfo().getUsername()).replace("%palavra%", event.word.key), "WordFilter", event.habbo.getHabboInfo().getCurrentRoom().getId());
            for (Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
                if (habbo.getHabboInfo().getRank().getId() < Emulator.getConfig().getInt("phbplugin.wordfilter.alert.minrank"))
                    continue;

                PHBWebSocket.sendWSForUser(enviar, habbo);
            }
        }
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
        IncomingReplaces();
        new RespectThread();
        LOGGER.info("[PHB Plugin] - O plugin foi iniciado!");

        // Furnidata command
        final ICallable callable1 = (ICallable)new FurnitureClickedEvent();
        Emulator.getGameServer().getPacketManager().registerCallable(Integer.valueOf(99), callable1);
        Emulator.getGameServer().getPacketManager().registerCallable(Integer.valueOf(210), callable1);

        /// Websocket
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

        /// Peak System
        if(Emulator.getConfig().getInt("phbplugin.peak.enabled") == 1) {
            Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                public void run() {
                    PHBPlugin.Peak();
                }
            }, 0, Emulator.getConfig().getInt("phbplugin.peak.time") * 1000);
        }

        /// BlockCMD
        /*
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM phbplugin_roomblockcmd")) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    ///... refactoring
                }
            }
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }*/

    }

    @EventHandler
    public void onUserCreditsEvent(UserCreditsEvent e) throws InterruptedException {
        PHBWebSocket.sendWSForUser(new UpdateCreditsComposer(e.credits), e.habbo);
    }

    @EventHandler
    public void UserEnterRoomEvent(UserEnterRoomEvent event) throws InterruptedException {
        PHBWebSocket.sendWSForUser(new EntryRoomComposer(event.room.getId()), event.habbo);

        if(event.habbo.getHabboStats().cache.containsKey("invisible")){
            UserInvisible(event.habbo);
        }


    if(Emulator.getConfig().getInt("phbplugin.cassinos.alert") == 1) {
        if (event.room.getName().toLowerCase().contains("cassino") || event.room.getName().toLowerCase().contains("casino") || event.room.getName().toLowerCase().contains("cartel") ||
                event.room.getName().toLowerCase().contains("aposta") || event.room.getName().toLowerCase().contains("dices") ||
                event.room.getName().toLowerCase().contains("roleta")) {
            if (event.room == null)
                return;
            if (!event.room.isPublicRoom()) {
                event.habbo.alert(Emulator.getTexts().getValue("phbplugin.cassinos.alerta"));
            }
        }
    }

    }

    @EventHandler
    public void MarketPlaceItemSoldEvent(MarketPlaceItemSoldEvent event) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `phbplugin_marketplace_logs` (`item_id`, `base_item_id`, `vendedor`, `comprador`, `limited_sells`, `limited_stack`, `time`) VALUES (?, ?, ?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, event.item.getId());
            pstmt.setInt(2, event.item.getBaseItem().getId());
            pstmt.setInt(3, event.seller.getHabboInfo().getId());
            pstmt.setInt(4, event.purchaser.getHabboInfo().getId());
            pstmt.setInt(5, event.item.getLimitedSells());
            pstmt.setInt(6, event.item.getLimitedSells());
            pstmt.setInt(7, Emulator.getIntUnixTimestamp());
            pstmt.execute();
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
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
    public void UserExitRoomEvent(UserExitRoomEvent event) throws InterruptedException {

        boolean cancelado = false;
        if(Emulator.getConfig().getInt("phbplugin.idlekick.allusers.enabled") == 1) {
            if ((event.reason == UserExitRoomEvent.UserExitRoomReason.KICKED_IDLE || (event.reason == UserExitRoomEvent.UserExitRoomReason.KICKED_HABBO && event.habbo.getRoomUnit().getIdleTimer() >= Emulator.getConfig().getInt("hotel.roomuser.idle.cycles.kick", Integer.valueOf(480))))) {
                event.setCancelled(true);
                cancelado = true;
            }
        }
        if(Emulator.getConfig().getInt("phbplugin.idlekick.roomowner.enabled") == 1) {
            if (event.habbo.getHabboInfo().getCurrentRoom().isOwner(event.habbo) && (event.reason == UserExitRoomEvent.UserExitRoomReason.KICKED_IDLE || (event.reason == UserExitRoomEvent.UserExitRoomReason.KICKED_HABBO && event.habbo.getRoomUnit().getIdleTimer() >= Emulator.getConfig().getInt("hotel.roomuser.idle.cycles.kick", Integer.valueOf(480))))) {
                event.setCancelled(true);
                cancelado = true;
            }
        }

        if(cancelado == false){
            PHBWebSocket.sendWSForUser(new ExitRoomComposer(), event.habbo);
            WiredHandler.handle(WiredTriggerType.EXIT_ROOM, event.habbo.getRoomUnit(), event.habbo.getHabboInfo().getCurrentRoom(), null);
        }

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
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("trocadenome", InteractionTrocaDeNome.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("conquistas", InteractionConquistas.class));

        /// Websocket
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("websocket", InteractionWebsocket.class));

        /// Rank
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("phbplugin_vip", InteractionVipRank.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("phbplugin_vip_remover", InteractionVipRankRemover.class));

        /// Efeitos Wired
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_moveusertofurni_phb", WiredEffectUserWalkToFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_sendusertoroom_phb", WiredEffectSendUserToRoom.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userdance_phb", WiredEffectGiveUserDance.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_usereffect_phb", WiredEffectGiveUserEffect.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userhanditem_phb", WiredEffectGiveUserHanditem.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userfreeze_phb", WiredEffectFreezeUserEffect.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_senduservideoimagesocket_phb", WiredEffectSendUserVideoImage.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_closedices_phb", WiredEffectCloseDices.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givebadge_phb", WiredEffectGiveUserBadge.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givefurni_phb", WiredEffectGiveUserFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givecredits_phb", WiredEffectGiveUserCredits.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_giveduckets_phb", WiredEffectGiveUserDuckets.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givediamonds_phb", WiredEffectGiveUserDiamonds.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givepoints_phb", WiredEffectGiveUserPoints.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givefurni_umavez_phb", WiredEffectGiveUserFurniOneTime.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_show_message_phb", PHBWiredEffectWhisper.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userfreezeunfreeze_phb", WiredEffectFreezeUnfreezeUserEffect.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_lowerfurni", WiredEffectLowerFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_raisefurni", WiredEffectRaiseFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_openhabbopages", WiredEffectOpenHabboPages.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_removebadge", WiredEffectRemoveBadge.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_removeinventoryfurni", WiredEffectRemoveInventoryFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_showbubblealert", WiredEffectShowBubbleAlert.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_togglemoodlight", WiredEffectToggleMoodlight.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_give_achievement_points", WiredEffectGiveUserAchievement.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_set_body_rotation", WiredEffectSetBodyRotation.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_send_alert", WiredEffectSendAlert.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_roller_speed", WiredEffectRollerSpeed.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_show_message_room", WiredEffectWhisperRoom.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_fastwalk", WiredEffectUserFastwalk.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_give_respects", WiredEffectGiveRespects.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_iframe_popup", WiredEffectOpenIframe.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_newtab", WiredEffectOpenNewTab.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givediamonds_onetime", WiredEffectGiveDiamondsOneTime.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_unfreeze", WiredEffectUnFreezeUserEffect.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_sit", WiredEffectUserSit.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_lay", WiredEffectUserLay.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_mute", WiredEffectUserMute.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_unmute", WiredEffectUserUnMute.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_givepoints", WiredEffectGiveScore.class));

        /// Condições Wireds
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habboisafk", WiredConditionHabboIsAFK.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonotisafk", WiredConditionHabboIsNotAFK.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habboisdancing", WiredConditionHabboIsDancing.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonotisdancing", WiredConditionNotHabboIsDancing.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbomottocontains", WiredConditionMottoContains.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonotmottocontains", WiredConditionNotMottoContains.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_banzaigameactive", WiredConditionBattleBanzaiGameActive.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_notbanzaigameactive", WiredConditionNotBattleBanzaiGameActive.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_freezegameactive", WiredConditionFreezeGameActive.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_notfreezegameactive", WiredConditionNotFreezeGameActive.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbohascredits", WiredConditionHabboHasCredits.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonothascredits", WiredConditionNotHabboHasCredits.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbohasdiamonds", WiredConditionHabboHasDiamonds.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonothasdiamonds", WiredConditionNotHabboHasDiamonds.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbohasduckets", WiredConditionHabboHasDuckets.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonothasduckets", WiredConditionNotHabboHasDuckets.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbohasrank", WiredConditionHabboHasRank.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonothasrank", WiredConditionHabboNotRank.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonotownsfurni", WiredConditionHabboNotOwnsFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habboownsfurni", WiredConditionHabboOwnsFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habbonotownsbadge", WiredConditionNotHabboOwnsBadge.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cdn_habboownsbadge", WiredConditionHabboOwnsBadge.class));

        /// Ativadores Wired
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_trg_habbosaidoquarto", WiredTriggerHabboExitsRoom.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_trg_usertalk", WiredTriggerUserTalk.class)); /// NOT TESTED
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_trg_roomvote", WiredTriggerUserRoomVote.class)); /// NOT TESTED
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_trg_roomloaded", WiredTriggerRoomLoaded.class)); /// NOT TESTED
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_trg_dicerolled", WiredTriggerDiceRolled.class)); /// NOT TESTED

        /// Botem
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_leg", InteractionBotemPlanet.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_head", InteractionBotemHead.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_planet", InteractionBotemLegs.class));
    }

    public static void Peak(){
        if(INSTANCE.UsersPeakLastInsert != INSTANCE.UsersPeak) {
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `graficos_phbplugin` (`onlines`, `timestamp`) VALUES (?,?);", Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, INSTANCE.UsersPeak);
                pstmt.setInt(2, Emulator.getIntUnixTimestamp());
                pstmt.execute();
                INSTANCE.UsersPeakLastInsert = INSTANCE.UsersPeak;
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
        }
    }

    @EventHandler
    public void NavigatorRoomDeletedEvent(NavigatorRoomDeletedEvent e){
        if(e.habbo.getHabboInfo().getId() != e.room.getOwnerId() && e.habbo.getHabboInfo().getRank().getPermissions().get("acc_delete_any_room").setting == PermissionSetting.DISALLOWED) {
            e.habbo.whisper(Emulator.getTexts().getValue("phbplugin.deleteroom.permission.error"));
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onUserDisconnectEvent(UserDisconnectEvent e) {
        WebSocketClient conn = WebSocketManager.getInstance().getClientManager().getWebSocketClientForHabbo(e.habbo.getHabboInfo().getId());
        if(conn != null) {
            WebSocketManager.getInstance().getClientManager().disposeClient(conn);
        }
    }

    @EventHandler
    public static void onUserLoginEvent(UserLoginEvent event){

        /// zera o peak se mudar de dia
        if(INSTANCE.PeakDate != new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime())){
            INSTANCE.UsersPeak = 0;
            INSTANCE.PeakDate = new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime());
        }

        /// Verifica se o valor do peak é maior que a quantidade de users online atualmente
        if(Emulator.getGameEnvironment().getHabboManager().getOnlineCount() > INSTANCE.UsersPeak) {
            INSTANCE.UsersPeak = Emulator.getGameEnvironment().getHabboManager().getOnlineCount();
        }

        if(Emulator.getGameEnvironment().getHabboManager().getOnlineCount() > INSTANCE.MaxUsersOn)
            INSTANCE.MaxUsersOn = Emulator.getGameEnvironment().getHabboManager().getOnlineCount();

        if(Integer.valueOf(Emulator.getConfig().getValue("phbplugin.habboair.alertaincompativel.enabled")) == 1) {
            if (event.habbo.getHabboInfo().getSso().contains(Emulator.getConfig().getValue("phbplugin.habboair.prefixsso"))) {
                event.habbo.getHabboStats().cache.put("habboair", "true");
              } else {
                event.habbo.getHabboStats().cache.put("habboair", "false");
            }
        } else {
            event.habbo.getHabboStats().cache.put("habboair", "false");
        }

        PHBWebSocket.sendWSForUser(new SessionDataComposer(event.habbo.getHabboInfo().getId(), event.habbo.getHabboInfo().getUsername(), event.habbo.getHabboInfo().getCredits(), event.habbo.getHabboInfo().getLook()), event.habbo);

        /// Carrega variáveis em cachê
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
    public static void onFurnitureBought(final UserCatalogItemPurchasedEvent event)
    {
        if(Integer.valueOf(Emulator.getConfig().getValue("phbplugin.comprasltd.alert.enabled")) == 1) {

            if (event.catalogItem.getBaseItems().size() == 1) {
                if (!event.catalogItem.isLimited())
                    return;

                if (event.habbo.getHabboInfo().getRank().getPermissions().get("acc_hotel_alertltdbuy").setting == PermissionSetting.DISALLOWED)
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

                final ServerMessage bubble = new BubbleAlertComposer("boughtfurniture", (THashMap)points_keys).compose();

                for (Map.Entry<Integer, Habbo> set : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
                    Habbo habbo2 = set.getValue();
                    if(habbo2.getHabboStats().cache.get("habboair") == "true"){
                        habbo2.whisper(Emulator.getTexts().getValue("generic.furniture.bought")
                                .replace("%is_limited%", event.catalogItem.isLimited() ? " LTD " : " ")
                                .replace("%limited_display%", event.catalogItem.isLimited() ? " " + firstItem.getLimitedSells() + "/" + event.catalogItem.getLimitedStack() : "")
                                .replace("%itemname%", event.catalogItem.getName())
                                .replace("%username%", event.habbo.getHabboInfo().getUsername())
                                .replace("%amount%", event.itemsList.size() == 1 ? "o" : event.itemsList.size() + ""));
                    } else {
                        habbo2.getClient().sendResponse(bubble);
                    }
                }
            }
        }
    }

    @EventHandler
    public static void onStaffCommands(UserCommandEvent event) {
    }

    @EventHandler
    public static void UserExecuteCommandEvent(UserExecuteCommandEvent e){

        /// Sistema de desativar comandos no quarto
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

        /// Log Staff Commands
        if (e.habbo.getHabboInfo().getRank().getPermissions().get("acc_command_logger").setting == PermissionSetting.ALLOWED) {
            String message = ":";
            for (String s : e.params) {
                message += s + " ";
            }
            Integer roomid = 0;
            if(e.habbo.getHabboInfo().getCurrentRoom() != null)
                roomid = e.habbo.getHabboInfo().getCurrentRoom().getId();
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("INSERT INTO phbcommandlogs (user_id, room_id, timestamp, command, params, succes) VALUES (?,?,?,?,?,?);")) {
                statement.setInt(1, e.habbo.getHabboInfo().getId());
                statement.setInt(2, roomid);
                statement.setInt(3, Emulator.getIntUnixTimestamp());
                statement.setString(4, e.command.getClass().getSimpleName());
                statement.setString(5, message);
                statement.setString(6, "yes");
                statement.executeUpdate();
            } catch (SQLException err) {
                LOGGER.error("Caught SQL exception", err);
            }
        }
    }

    @EventHandler
    public static void usernameTalkEvent(final UsernameTalkEvent event) throws Exception {
        final ServerMessage prefixMessage = new RoomUserNameChangedComposerPlugin(event.habbo, true).compose();
        event.setCustomComposer(prefixMessage);
    }

    public static String obterNick(final Habbo habbo, final boolean prefixo) {

        if (!prefixo) {
            return habbo.getHabboInfo().getUsername();
        }

        if(habbo.getHabboStats().cache.containsKey("emoji_command")) {
            habbo.getHabboStats().cache.remove("emoji_command");
            habbo.getHabboStats().cache.remove("emoji_value");
            if(habbo.getHabboStats().cache.get("emoji_command").equals("emoji")) {
                return "<img src='"+ Emulator.getConfig().getValue("phbplugin.command.emoji.url").replace("%id%", habbo.getHabboStats().cache.get("emoji_value").toString())+"' height='"+Emulator.getConfig().getInt("phbplugin.command.emoji.tamanho")+"' width='"+Emulator.getConfig().getInt("phbplugin.command.emoji.tamanho")+"'><br><br>         ";
            }
            else {
                return "<img src='"+ Emulator.getConfig().getValue("phbplugin.command.emoji.user.url").replace("%look%", habbo.getHabboStats().cache.get("emoji_value").toString()) +"'>                            <br><br><br><br><br>                      ";
            }
        }

        String Prefixo = habbo.getHabboStats().cache.get("prefixo").toString();
        String CorNome = habbo.getHabboStats().cache.get("nome_cor").toString();
        String CorPrefixo = habbo.getHabboStats().cache.get("prefixo_cor").toString();
        String PrefixoFinal = "";
        String Username = habbo.getHabboInfo().getUsername();

        if(Prefixo == null)
            Prefixo = "";
        if(CorNome == null)
            CorNome = "";
        if(CorPrefixo == null)
            CorPrefixo = "";

        /// Prefixo
        if(!Prefixo.equals("off")){
            if(CorPrefixo.equals("off")){
                PrefixoFinal = "["+Prefixo+"] ";
            } else if(CorPrefixo.contains("rainbow")){
                String newPrefixo = "";
                for (int i = 0;i < Prefixo.length(); i++){
                    newPrefixo += "<font color='"+gerarCorAleatoria()+"'>"+Prefixo.charAt(i)+"</font>";
                }
                PrefixoFinal = "<font color='"+gerarCorAleatoria()+"'>["+newPrefixo+"]</font> ";
            } else if(CorPrefixo.equals("aleatorio")){
                PrefixoFinal = "<font color='"+gerarCorAleatoria()+"'>["+Prefixo+"]</font> ";
            } else {
                PrefixoFinal = "<font color='"+CorPrefixo+"'>["+Prefixo+"]</font> ";
            }
        }

        /// Cores de nome
        if(CorNome.contains("rainbow")){
            String newUsername = "";
            for (int i = 0;i < Username.length(); i++){
                newUsername += "<font color='"+gerarCorAleatoria()+"'>"+Username.charAt(i)+"</font>";
            }
            Username = newUsername;
        } else if(CorNome.equals("aleatorio")){
            Username = "<font color='"+gerarCorAleatoria()+"'>"+Username+"</font>";
        } else if(CorNome.equals("off")){
        } else {
            Username = "<font color='"+CorNome+"'>"+Username+"</font>";
        }

        return PrefixoFinal+Username;

    }

    private static String gerarCorAleatoria(){
        String[] cores = {"#ff0000","#ffa500", "#ffff00", "#008000", "#0000ff", "#4b0082", "#ee82ee", "#0ec6c9", "#e3eb0e", "#ac0eeb", "#ac0eeb", "#0c8996"};
        int randomIndex = (int)(Math.random()*cores.length);
        return cores[randomIndex];
    }

    public static void main(String[] args)
    {
        System.out.println("Don't run this separately");
    }
}