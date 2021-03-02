package com.eu.habbo.phbplugin.override_packets.incoming.marketplace;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.marketplace.MarketPlace;
import com.eu.habbo.messages.incoming.MessageHandler;

public class OverrideBuyItemEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        int offerId = this.packet.readInt();


        if(!this.client.getHabbo().getHabboStats().allowTrade()){
            this.client.getHabbo().alert(Emulator.getTexts().getValue("phbplugin.feiralivre.tradebanned"));
            return;
        }

        if(this.client.getHabbo().getHabboStats().cache.containsKey("ViewInventoryCommand")){
            this.client.getHabbo().alert(Emulator.getTexts().getValue("commands.texts.cmd_inv.onbuyitem"));
            return;
        }

        MarketPlace.buyItem(offerId, this.client);
    }
}
