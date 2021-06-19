package com.eu.habbo.phbplugin.composers.incoming;

import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.phbplugin.composers.outgoing.OverrideMarketplaceConfigComposer;

public class OverrideRequestMarketplaceConfigEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        this.client.sendResponse(new OverrideMarketplaceConfigComposer());
    }
}
