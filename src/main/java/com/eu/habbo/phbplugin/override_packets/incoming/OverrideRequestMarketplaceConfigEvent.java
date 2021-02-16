package com.eu.habbo.phbplugin.override_packets.incoming;

import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.messages.outgoing.catalog.marketplace.MarketplaceConfigComposer;
import com.eu.habbo.phbplugin.override_packets.outgoing.OverrideMarketplaceConfigComposer;

public class OverrideRequestMarketplaceConfigEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        this.client.sendResponse(new OverrideMarketplaceConfigComposer());
    }
}
