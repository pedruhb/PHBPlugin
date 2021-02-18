package com.eu.habbo.phbplugin.interactiontypes.botem;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.items.interactions.InteractionDefault;
import com.eu.habbo.habbohotel.items.interactions.totems.*;
import com.eu.habbo.habbohotel.items.interactions.totems.InteractionTotemHead;
import com.eu.habbo.habbohotel.items.interactions.totems.InteractionTotemLegs;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.users.inventory.EffectsComponent;
import com.eu.habbo.messages.outgoing.inventory.UserEffectsListComposer;
import gnu.trove.set.hash.THashSet;

import java.sql.ResultSet;
import java.sql.SQLException;

public class InteractionBotemPlanet extends InteractionDefault {
    public InteractionBotemPlanet(ResultSet set, Item baseItem) throws SQLException {
        super(set, baseItem);
    }

    public InteractionBotemPlanet(int id, int userId, Item item, String extradata, int limitedStack, int limitedSells) {
        super(id, userId, item, extradata, limitedStack, limitedSells);
    }

    public TotemPlanetType getPlanetType() {
        int extraData;
        try {
            extraData = Integer.parseInt(this.getExtradata());
        } catch(NumberFormatException ex) {
            extraData = 0;
        }
        return TotemPlanetType.fromInt(extraData);
    }

    @Override
    public void onClick(GameClient client, Room room, Object[] objects) throws Exception {
        if(client.getHabbo().getHabboInfo().getId() != this.getUserId()) {
            super.onClick(client, room, objects);
            return;
        }

        InteractionBotemLegs legs = null;
        InteractionBotemLegs head = null;

        THashSet<HabboItem> items = room.getItemsAt(room.getLayout().getTile(this.getX(), this.getY()));

        for(HabboItem item : items) {
            if(item instanceof InteractionBotemLegs && item.getZ() < this.getZ())
                legs = (InteractionBotemLegs)item;
        }

        if(legs == null) {
            super.onClick(client, room, objects);
            return;
        }

        for(HabboItem item : items) {
            if(item instanceof InteractionBotemHead && item.getZ() > legs.getZ())
                head = (InteractionBotemLegs) item;
        }

        if(head == null) {
            super.onClick(client, room, objects);
            return;
        }

        int effectId = 0;

        if(getPlanetType() == TotemPlanetType.SUN && head.getTotemType() == TotemType.BIRD && legs.getTotemType() == TotemType.BIRD && legs.getTotemColor() == TotemColor.RED) {
            effectId = Integer.parseInt(Emulator.getConfig().getValue("phbplugin.items.botem.sun.effect"));
        }
        else if(getPlanetType() == TotemPlanetType.EARTH && head.getTotemType() == TotemType.TROLL && legs.getTotemType() == TotemType.TROLL && legs.getTotemColor() == TotemColor.YELLOW) {
            effectId = Integer.parseInt(Emulator.getConfig().getValue("phbplugin.items.botem.earth.troll.effect"));
        }
        else if(getPlanetType() == TotemPlanetType.EARTH && head.getTotemType() == TotemType.SNAKE && legs.getTotemType() == TotemType.BIRD && legs.getTotemColor() == TotemColor.YELLOW) {
            effectId = Integer.parseInt(Emulator.getConfig().getValue("phbplugin.items.botem.earth.snake.effect"));
        }
        else if(getPlanetType() == TotemPlanetType.MOON && head.getTotemType() == TotemType.SNAKE && legs.getTotemType() == TotemType.SNAKE && legs.getTotemColor() == TotemColor.BLUE) {
            effectId = Integer.parseInt(Emulator.getConfig().getValue("phbplugin.items.botem.moon.effect"));
        }

        if(effectId > 0) {
            if(client.getHabbo().getInventory().getEffectsComponent().ownsEffect(effectId)) {
                client.getHabbo().getInventory().getEffectsComponent().enableEffect(effectId);
                return;
            }

            EffectsComponent.HabboEffect effect = client.getHabbo().getInventory().getEffectsComponent().createEffect(effectId);
            client.getHabbo().getInventory().getEffectsComponent().enableEffect(effectId);
            return;
        }

        super.onClick(client, room, objects);
    }
}
