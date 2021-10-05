package com.eu.habbo.phbwireds;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.ItemInteraction;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbwireds.eventloader.LoadConfig;
import com.eu.habbo.phbwireds.eventloader.LoadTexts;
import com.eu.habbo.phbwireds.wireds.ativadores.*;
import com.eu.habbo.phbwireds.wireds.condicoes.*;
import com.eu.habbo.phbwireds.wireds.efeitos.*;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadItemsManagerEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.eu.habbo.phbwireds.eventloader.PluginDatabaseRegister.checkPluginDB;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
        if (Emulator.isReady) {
            LoadTexts.loadTexts();
            LoadConfig.loadConfig();
            checkPluginDB();
        }
    }

    @Override
    public void onDisable() throws Exception {

    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {
        LoadTexts.loadTexts();
        LoadConfig.loadConfig();
        checkPluginDB();
    }

    @Override
    public boolean hasPermission(Habbo habbo, String s) {
        return false;
    }

    @EventHandler
    public void onLoadItemsManager(EmulatorLoadItemsManagerEvent e) throws IllegalAccessException, NoSuchFieldException {
        LOGGER.info("[PHBWireds] - Loading Wireds...");

        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_moveusertofurni_phb", WiredEffectUserWalkToFurni.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_sendusertoroom_phb", WiredEffectSendUserToRoom.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userdance_phb", WiredEffectGiveUserDance.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_usereffect_phb", WiredEffectGiveUserEffect.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userhanditem_phb", WiredEffectGiveUserHanditem.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_act_userfreeze_phb", WiredEffectFreezeUserEffect.class));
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

    }

    public static void main(String[] args) {
        System.out.println("Don't run this separately");
    }
}