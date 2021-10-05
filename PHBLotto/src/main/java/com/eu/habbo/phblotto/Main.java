package com.eu.habbo.phblotto;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.ItemInteraction;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.phblotto.interactiontypes.HabboPurchasesCatalogItemEvent;
import com.eu.habbo.phblotto.interactiontypes.InteractionLoteria;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadItemsManagerEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.eu.habbo.phblotto.eventloader.LoadPermissions.checkDatabase;
import static com.eu.habbo.phblotto.eventloader.PluginDatabaseRegister.checkPluginDB;
import static com.eu.habbo.phblotto.eventloader.loadAll.loadAll;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
        Emulator.getPluginManager().registerEvents(INSTANCE, new HabboPurchasesCatalogItemEvent());
    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) {
        checkDatabase();
        checkPluginDB();
        loadAll();
        LOGGER.info("[PHBLotto] - Started!");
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
        Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("loteria", InteractionLoteria.class));
    }

    public static void main(String[] args)
    {
        System.out.println("Don't run this separately");
    }
}