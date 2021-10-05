package com.eu.habbo.phbfurnis;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.ItemInteraction;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phbfurnis.interactiontypes.*;
import com.eu.habbo.phbfurnis.interactiontypes.botem.InteractionBotemHead;
import com.eu.habbo.phbfurnis.interactiontypes.botem.InteractionBotemLegs;
import com.eu.habbo.phbfurnis.interactiontypes.botem.InteractionBotemPlanet;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadItemsManagerEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
        Emulator.getPluginManager().registerEvents(INSTANCE, new HabboPurchasesCatalogItemEvent());
    }

    @Override
    public void onDisable() throws Exception {
    }

    @Override
    public boolean hasPermission(Habbo habbo, String s) {
        return false;
    }

    @EventHandler
    public void onLoadItemsManager(EmulatorLoadItemsManagerEvent e) throws IllegalAccessException, NoSuchFieldException {
        LOGGER.info("[PHBFurnis] - Loading furnis interaction...");
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("arcas", InteractionArcas.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("trocadenome", InteractionTrocaDeNome.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("conquistas", InteractionConquistas.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("phbplugin_vip", InteractionVipRank.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("phbplugin_vip_remover", InteractionVipRankRemover.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_leg", InteractionBotemPlanet.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_head", InteractionBotemHead.class));
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("botem_planet", InteractionBotemLegs.class));
    }

    public static void main(String[] args)
    {
        System.out.println("Don't run this separately");
    }
}