package com.eu.habbo.phbplugin.interactiontypes;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.achievements.AchievementManager;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.items.CrackableReward;
import com.eu.habbo.habbohotel.items.FurnitureType;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomLayout;
import com.eu.habbo.habbohotel.rooms.RoomTile;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboGender;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.inventory.AddHabboItemComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
import com.eu.habbo.messages.outgoing.rooms.UpdateStackHeightComposer;
import com.eu.habbo.messages.outgoing.rooms.items.AddFloorItemComposer;
import com.eu.habbo.messages.outgoing.rooms.items.RemoveFloorItemComposer;
import com.eu.habbo.messages.outgoing.rooms.items.RemoveWallItemComposer;
import com.eu.habbo.messages.outgoing.users.UserClubComposer;
import com.eu.habbo.messages.outgoing.users.UserPermissionsComposer;
import com.eu.habbo.threading.runnables.CrackableExplode;
import com.eu.habbo.util.pathfinding.Rotation;
import gnu.trove.set.hash.THashSet;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InteractionArcas extends HabboItem {
    private final Object lock = new Object();
    public boolean cracked = false;
    protected int ticks = 0;

    public InteractionArcas(ResultSet set, Item baseItem) throws SQLException {
        super(set, baseItem);
    }

    public InteractionArcas(int id, int userId, Item item, String extradata, int limitedStack, int limitedSells) {
        super(id, userId, item, extradata, limitedStack, limitedSells);
    }

    @Override
    public void serializeExtradata(ServerMessage serverMessage) {
        if (this.getExtradata().length() == 0)
            this.setExtradata("0");

        serverMessage.appendInt(7 + (this.isLimited() ? 256 : 0));

        serverMessage.appendString(Emulator.getGameEnvironment().getItemManager().calculateCrackState(Integer.valueOf(this.getExtradata()), Emulator.getGameEnvironment().getItemManager().getCrackableCount(this.getBaseItem().getId()), this.getBaseItem()) + "");
        serverMessage.appendInt(Integer.valueOf(this.getExtradata()));
        serverMessage.appendInt(Emulator.getGameEnvironment().getItemManager().getCrackableCount(this.getBaseItem().getId()));

        super.serializeExtradata(serverMessage);
    }

    @Override
    public boolean canWalkOn(RoomUnit roomUnit, Room room, Object[] objects) {
        return true;
    }

    @Override
    public boolean isWalkable() {
        return false;
    }

    @Override
    public void onClick(GameClient client, Room room, Object[] objects) throws Exception {
        if (client == null) {
            return;
        }

        super.onClick(client, room, objects);
        synchronized (this.lock) {
            if (this.getRoomId() == 0)
                return;

            if (this.cracked)
                return;

            if (this.userRequiredToBeAdjacent() && client.getHabbo().getRoomUnit().getCurrentLocation().distance(room.getLayout().getTile(this.getX(), this.getY())) > 1.5) {
                client.getHabbo().getRoomUnit().setGoalLocation(room.getLayout().getTileInFront(room.getLayout().getTile(this.getX(), this.getY()), Rotation.Calculate(client.getHabbo().getRoomUnit().getX(), client.getHabbo().getRoomUnit().getY(), this.getX(), this.getY())));
                client.getHabbo().whisper(Emulator.getTexts().getValue("interactions.arca.text.distancia"));
                return;
            }

            if (this.getExtradata().length() == 0)
                this.setExtradata("0");

            if (this.getBaseItem().getEffectF() > 0)
                if (client.getHabbo().getHabboInfo().getGender().equals(HabboGender.F) && this.getBaseItem().getEffectF() == client.getHabbo().getRoomUnit().getEffectId())
                    return;

            if (this.getBaseItem().getEffectM() > 0)
                if (client.getHabbo().getHabboInfo().getGender().equals(HabboGender.M) && this.getBaseItem().getEffectM() == client.getHabbo().getRoomUnit().getEffectId())
                    return;

            this.onTick(client.getHabbo(), room);
        }
    }

    public void onTick(Habbo habbo, Room room) {
        if (this.cracked) return;

        if (this.allowAnyone() || this.getUserId() == habbo.getHabboInfo().getId()) {

            /// Pega informação do premio na db
            Integer premio_valor = 0;
            String premio_tipo = "";
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT * FROM phbplugin_arcas WHERE item_id = ? ORDER BY rand() LIMIT 1")) {
                statement.setInt(1, getBaseItem().getId());
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        premio_valor += set.getInt("premio");
                        premio_tipo += set.getString("premio_tipo");
                    } else {
                        habbo.whisper(Emulator.getTexts().getValue("interactions.arca.text.premio.nd").replace("%itemid%", String.valueOf(getBaseItem().getId())));
                        return;

                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }


            if (premio_tipo.equals("moedas")) {
                /// Premio de moedas
                //habbo.whisper("Dar moedas: "+premio_valor);

                if (premio_valor > 0) {

                    /// Dá o prêmio
                    habbo.giveCredits(premio_valor);
                    habbo.whisper(Emulator.getTexts().getValue("interactions.arca.text.give_credits").replace("%valor%", String.valueOf(premio_valor)));

                    /// Apaga a arca
                    HabboItem item = habbo.getHabboInfo().getCurrentRoom().getHabboItem(this.getId());
                    item.setRoomId(0);
                    Emulator.getGameEnvironment().getItemManager().deleteItem(item);
                    /// Remove do quarto
                    room.removeHabboItem(item);
                    item.onPickUp(room);
                    item.setRoomId(0);
                    item.needsUpdate(true);
                    if (item.getBaseItem().getType() == FurnitureType.FLOOR) {
                        room.sendComposer(new RemoveFloorItemComposer(item).compose());
                        THashSet<RoomTile> updatedTiles = new THashSet<>();
                        Rectangle rectangle = RoomLayout.getRectangle(item.getX(), item.getY(), item.getBaseItem().getWidth(), item.getBaseItem().getLength(), item.getRotation());
                        for (short x = (short) rectangle.x; x < rectangle.x + rectangle.getWidth(); x++) {
                            for (short y = (short) rectangle.y; y < rectangle.y + rectangle.getHeight(); y++) {
                                double stackHeight = room.getStackHeight(x, y, false);
                                RoomTile tile = room.getLayout().getTile(x, y);

                                if (tile != null) {
                                    tile.setStackHeight(stackHeight);
                                    updatedTiles.add(tile);
                                }
                            }
                        }
                        room.sendComposer(new UpdateStackHeightComposer(room, updatedTiles).compose());
                        room.updateTiles(updatedTiles);
                        for (RoomTile tile : updatedTiles) {
                            room.updateHabbosAt(tile.x, tile.y);
                            room.updateBotsAt(tile.x, tile.y);
                        }
                    } else if (item.getBaseItem().getType() == FurnitureType.WALL) {
                        room.sendComposer(new RemoveWallItemComposer(item).compose());
                    }
                    //
                }
                return;

            } else if (premio_tipo.equals("duckets")) {
                /// Premio de duckets
                if (premio_valor > 0) {

                    /// Dá o prêmio
                    habbo.givePoints(0, premio_valor); // Duckets
                    habbo.whisper(Emulator.getTexts().getValue("interactions.arca.text.give_duckets").replace("%valor%", String.valueOf(premio_valor)));

                    /// Apaga a arca
                    HabboItem item = habbo.getHabboInfo().getCurrentRoom().getHabboItem(this.getId());
                    item.setRoomId(0);
                    Emulator.getGameEnvironment().getItemManager().deleteItem(item);
                    /// Remove do quarto
                    room.removeHabboItem(item);
                    item.onPickUp(room);
                    item.setRoomId(0);
                    item.needsUpdate(true);
                    if (item.getBaseItem().getType() == FurnitureType.FLOOR) {
                        room.sendComposer(new RemoveFloorItemComposer(item).compose());
                        THashSet<RoomTile> updatedTiles = new THashSet<>();
                        Rectangle rectangle = RoomLayout.getRectangle(item.getX(), item.getY(), item.getBaseItem().getWidth(), item.getBaseItem().getLength(), item.getRotation());
                        for (short x = (short) rectangle.x; x < rectangle.x + rectangle.getWidth(); x++) {
                            for (short y = (short) rectangle.y; y < rectangle.y + rectangle.getHeight(); y++) {
                                double stackHeight = room.getStackHeight(x, y, false);
                                RoomTile tile = room.getLayout().getTile(x, y);

                                if (tile != null) {
                                    tile.setStackHeight(stackHeight);
                                    updatedTiles.add(tile);
                                }
                            }
                        }
                        room.sendComposer(new UpdateStackHeightComposer(room, updatedTiles).compose());
                        room.updateTiles(updatedTiles);
                        for (RoomTile tile : updatedTiles) {
                            room.updateHabbosAt(tile.x, tile.y);
                            room.updateBotsAt(tile.x, tile.y);
                        }
                    } else if (item.getBaseItem().getType() == FurnitureType.WALL) {
                        room.sendComposer(new RemoveWallItemComposer(item).compose());
                    }
                    //

                }
                return;
            } else if (premio_tipo.equals("diamantes")) {
                /// Premio de diamantes
                if (premio_valor > 0) {

                    /// Dá o prêmio
                    habbo.givePoints(5, premio_valor); // Duckets
                    habbo.whisper(Emulator.getTexts().getValue("interactions.arca.text.give_diamantes").replace("%valor%", String.valueOf(premio_valor)));

                    /// Apaga a arca
                    HabboItem item = habbo.getHabboInfo().getCurrentRoom().getHabboItem(this.getId());
                    item.setRoomId(0);
                    Emulator.getGameEnvironment().getItemManager().deleteItem(item);
                    /// Remove do quarto
                    room.removeHabboItem(item);
                    item.onPickUp(room);
                    item.setRoomId(0);
                    item.needsUpdate(true);
                    if (item.getBaseItem().getType() == FurnitureType.FLOOR) {
                        room.sendComposer(new RemoveFloorItemComposer(item).compose());
                        THashSet<RoomTile> updatedTiles = new THashSet<>();
                        Rectangle rectangle = RoomLayout.getRectangle(item.getX(), item.getY(), item.getBaseItem().getWidth(), item.getBaseItem().getLength(), item.getRotation());
                        for (short x = (short) rectangle.x; x < rectangle.x + rectangle.getWidth(); x++) {
                            for (short y = (short) rectangle.y; y < rectangle.y + rectangle.getHeight(); y++) {
                                double stackHeight = room.getStackHeight(x, y, false);
                                RoomTile tile = room.getLayout().getTile(x, y);

                                if (tile != null) {
                                    tile.setStackHeight(stackHeight);
                                    updatedTiles.add(tile);
                                }
                            }
                        }
                        room.sendComposer(new UpdateStackHeightComposer(room, updatedTiles).compose());
                        room.updateTiles(updatedTiles);
                        for (RoomTile tile : updatedTiles) {
                            room.updateHabbosAt(tile.x, tile.y);
                            room.updateBotsAt(tile.x, tile.y);
                        }
                    } else if (item.getBaseItem().getType() == FurnitureType.WALL) {
                        room.sendComposer(new RemoveWallItemComposer(item).compose());
                    }
                    //

                }
                return;
            } else if (premio_tipo.equals("gotw")) {
                /// Premio de gotw
                if (premio_valor > 0) {

                    /// Dá o prêmio
                    habbo.givePoints(Integer.valueOf(Emulator.getConfig().getValue("interaction.arca.seasonal.id")), premio_valor); // Duckets
                    habbo.whisper(Emulator.getTexts().getValue("interactions.arca.text.give_points").replace("%valor%", String.valueOf(premio_valor)).replace("%seasonal%", Emulator.getTexts().getValue("seasonal.name." + Emulator.getConfig().getValue("interaction.arca.seasonal.id"))));

                    /// Apaga a arca
                    HabboItem item = habbo.getHabboInfo().getCurrentRoom().getHabboItem(this.getId());
                    item.setRoomId(0);
                    Emulator.getGameEnvironment().getItemManager().deleteItem(item);
                    /// Remove do quarto
                    room.removeHabboItem(item);
                    item.onPickUp(room);
                    item.setRoomId(0);
                    item.needsUpdate(true);
                    if (item.getBaseItem().getType() == FurnitureType.FLOOR) {
                        room.sendComposer(new RemoveFloorItemComposer(item).compose());
                        THashSet<RoomTile> updatedTiles = new THashSet<>();
                        Rectangle rectangle = RoomLayout.getRectangle(item.getX(), item.getY(), item.getBaseItem().getWidth(), item.getBaseItem().getLength(), item.getRotation());
                        for (short x = (short) rectangle.x; x < rectangle.x + rectangle.getWidth(); x++) {
                            for (short y = (short) rectangle.y; y < rectangle.y + rectangle.getHeight(); y++) {
                                double stackHeight = room.getStackHeight(x, y, false);
                                RoomTile tile = room.getLayout().getTile(x, y);

                                if (tile != null) {
                                    tile.setStackHeight(stackHeight);
                                    updatedTiles.add(tile);
                                }
                            }
                        }
                        room.sendComposer(new UpdateStackHeightComposer(room, updatedTiles).compose());
                        room.updateTiles(updatedTiles);
                        for (RoomTile tile : updatedTiles) {
                            room.updateHabbosAt(tile.x, tile.y);
                            room.updateBotsAt(tile.x, tile.y);
                        }
                    } else if (item.getBaseItem().getType() == FurnitureType.WALL) {
                        room.sendComposer(new RemoveWallItemComposer(item).compose());
                    }
                    //
                }
                return;
            } else if (premio_tipo.equals("item")) {
                /// Premio de item
                if (premio_valor > 0) {


                    habbo.whisper(Emulator.getTexts().getValue("interactions.arca.text.give_item").replace("%valor%", String.valueOf(premio_valor)));

                    /// Apaga a arca
                    HabboItem item = habbo.getHabboInfo().getCurrentRoom().getHabboItem(this.getId());
                    item.setRoomId(0);
                    Emulator.getGameEnvironment().getItemManager().deleteItem(item);
                    /// Remove do quarto
                    room.removeHabboItem(item);
                    item.onPickUp(room);
                    item.setRoomId(0);
                    item.needsUpdate(true);
                    if (item.getBaseItem().getType() == FurnitureType.FLOOR) {
                        room.sendComposer(new RemoveFloorItemComposer(item).compose());
                        THashSet<RoomTile> updatedTiles = new THashSet<>();
                        Rectangle rectangle = RoomLayout.getRectangle(item.getX(), item.getY(), item.getBaseItem().getWidth(), item.getBaseItem().getLength(), item.getRotation());
                        for (short x = (short) rectangle.x; x < rectangle.x + rectangle.getWidth(); x++) {
                            for (short y = (short) rectangle.y; y < rectangle.y + rectangle.getHeight(); y++) {
                                double stackHeight = room.getStackHeight(x, y, false);
                                RoomTile tile = room.getLayout().getTile(x, y);

                                if (tile != null) {
                                    tile.setStackHeight(stackHeight);
                                    updatedTiles.add(tile);
                                }
                            }
                        }
                        room.sendComposer(new UpdateStackHeightComposer(room, updatedTiles).compose());
                        room.updateTiles(updatedTiles);
                        for (RoomTile tile : updatedTiles) {
                            room.updateHabbosAt(tile.x, tile.y);
                            room.updateBotsAt(tile.x, tile.y);
                        }
                    } else if (item.getBaseItem().getType() == FurnitureType.WALL) {
                        room.sendComposer(new RemoveWallItemComposer(item).compose());
                    }
                    //

                    /// Dá o item ao usuário
                    Item rewardItem = Emulator.getGameEnvironment().getItemManager().getItem(premio_valor);

                    if (rewardItem != null) {
                        HabboItem newItem = Emulator.getGameEnvironment().getItemManager().createItem(habbo.getHabboInfo().getId(), rewardItem, 0, 0, "");
                        if (newItem != null) {
                            newItem.setX(item.getX());
                            newItem.setY(item.getY());
                            newItem.setZ(room.getStackHeight(item.getX(), item.getY(), false));
                            newItem.setRoomId(room.getId());
                            newItem.needsUpdate(true);
                            room.addHabboItem(newItem);
                            room.updateItem(newItem);
                            room.sendComposer(new AddFloorItemComposer(newItem, room.getFurniOwnerNames().get(newItem.getUserId())).compose());
                            room.updateTile(room.getLayout().getTile(item.getX(), item.getY()));
                        }
                    }
                    return;
                } else {
                    habbo.whisper(Emulator.getTexts().getValue("interactions.arca.text.premio.nd").replace("%itemid%", String.valueOf(getBaseItem().getId())));
                    return;
                }
            }
        }
    }

    @Override
    public void onWalk(RoomUnit roomUnit, Room room, Object[] objects) throws Exception {

    }

    @Override
    public void onWalkOn(RoomUnit client, Room room, Object[] objects) throws Exception {

    }

    @Override
    public void onWalkOff(RoomUnit client, Room room, Object[] objects) throws Exception {

    }

    public boolean allowAnyone() {
        return false;
    }

    protected boolean placeInRoom() {
        return true;
    }

    public boolean resetable() {
        return false;
    }

    public boolean userRequiredToBeAdjacent() {
        return true;
    }

    public void reset(Room room) {
        this.cracked = false;
        this.ticks = 0;
        this.setExtradata("0");
        room.updateItem(this);
    }

    @Override
    public boolean isUsable() {
        return false;
    }
}
