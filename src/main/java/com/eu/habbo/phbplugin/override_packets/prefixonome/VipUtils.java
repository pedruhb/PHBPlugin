package com.eu.habbo.phbplugin.override_packets.prefixonome;

import com.eu.habbo.habbohotel.permissions.Permission;
import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import com.eu.habbo.threading.runnables.YouAreAPirate;
import gnu.trove.set.hash.THashSet;
import gnu.trove.iterator.TIntObjectIterator;

import java.awt.Rectangle;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.items.interactions.InteractionTalkingFurniture;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.NoSuchElementException;
import com.eu.habbo.habbohotel.bots.Bot;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserShoutComposer;
import com.eu.habbo.habbohotel.rooms.RoomLayout;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserTalkComposer;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserWhisperComposer;
import com.eu.habbo.habbohotel.wired.WiredHandler;
import com.eu.habbo.habbohotel.wired.WiredTriggerType;
import com.eu.habbo.messages.outgoing.MessageComposer;
import com.eu.habbo.messages.outgoing.users.MutedWhisperComposer;
import gnu.trove.map.hash.TIntIntHashMap;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.items.interactions.InteractionMuteArea;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserTypingComposer;
import com.eu.habbo.plugin.events.users.UserIdleEvent;
import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.RoomChatType;
import com.eu.habbo.habbohotel.rooms.RoomChatMessage;
import com.eu.habbo.habbohotel.users.Habbo;
import java.lang.reflect.Field;

import com.eu.habbo.habbohotel.rooms.Room;

public class VipUtils
{
    private Room room;

    VipUtils(final Room room) {
        this.room = room;
    }

    public Object getPrivateField(final String field) {
        Object obj = null;
        try {
            final Field f = this.room.getClass().getDeclaredField(field);
            f.setAccessible(true);
            obj = f.get(this.room);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return obj;
    }

    public void talk(final Habbo habbo, final RoomChatMessage roomChatMessage, RoomChatType chatType, boolean ignoreWired) {
        if (!habbo.getHabboStats().allowTalk())
            return;

        if (habbo.getRoomUnit().isInvisible() && Emulator.getConfig().getBoolean("invisible.prevent.chat", false)) {
            if (!CommandHandler.handleCommand(habbo.getClient(), roomChatMessage.getUnfilteredMessage())) {
                habbo.whisper(Emulator.getTexts().getValue("invisible.prevent.chat.error"));
            }

            return;
        }

        if (habbo.getHabboInfo().getCurrentRoom() != this.room)
            return;

        long millis = System.currentTimeMillis();
        if (room.HABBO_CHAT_DELAY) {
            if (millis - habbo.getHabboStats().lastChat < 750) {
                return;
            }
        }
        habbo.getHabboStats().lastChat = millis;
        if (roomChatMessage != null && Emulator.getConfig().getBoolean("easter_eggs.enabled") && roomChatMessage.getMessage().contains("i am a pirate")) {
            habbo.getHabboStats().chatCounter.addAndGet(1);
            Emulator.getThreading().run(new YouAreAPirate(habbo, this.room));
            return;
        }

        UserIdleEvent event = new UserIdleEvent(habbo, UserIdleEvent.IdleReason.TALKED, false);
        Emulator.getPluginManager().fireEvent(event);

        if (!event.isCancelled()) {
            if (!event.idle) {
                this.room.unIdle(habbo);
            }
        }

        this.room.sendComposer(new RoomUserTypingComposer(habbo.getRoomUnit(), false).compose());

        if (roomChatMessage == null || roomChatMessage.getMessage() == null || roomChatMessage.getMessage().equals(""))
            return;

        if(!habbo.hasPermission(Permission.ACC_NOMUTE) && (!false || chatType != RoomChatType.WHISPER)) {
            for (HabboItem area : this.room.getRoomSpecialTypes().getItemsOfType(InteractionMuteArea.class)) {
                if (((InteractionMuteArea) area).inSquare(habbo.getRoomUnit().getCurrentLocation())) {
                    return;
                }
            }
        }

        if (!this.room.getWordFilterWords().isEmpty() && !habbo.hasPermission("acc_chat_no_filter")) {
            if (!habbo.hasPermission(Permission.ACC_CHAT_NO_FILTER)) {
                for (final String string : this.room.getWordFilterWords()) {
                    roomChatMessage.setMessage(roomChatMessage.getMessage().replace(string, Emulator.getTexts().getValue("phbplugin.texts.filtro.palavra")));
                }
            }
        }

        if (!habbo.hasPermission(Permission.ACC_NOMUTE)) {
            if (this.room.isMuted() && !this.room.hasRights(habbo)) {
                return;
            }

            if (this.room.isMuted(habbo)) {
                habbo.getClient().sendResponse((MessageComposer)new MutedWhisperComposer(((TIntIntHashMap)this.getPrivateField("mutedHabbos")).get(habbo.getHabboInfo().getId()) - Emulator.getIntUnixTimestamp()));
                return;
            }
        }

        if (chatType != RoomChatType.WHISPER) {

            /// Sistema de desativar comandos no quarto
            if(Emulator.getConfig().getInt("phbplugin.blockcmd.enabled") == 1) {
                if (habbo.getHabboInfo().getRank().getPermissions().get("acc_override_blockcmd").setting == PermissionSetting.DISALLOWED) {
                    if (roomChatMessage.getUnfilteredMessage().startsWith(":")) {
                        String[] parts = roomChatMessage.getUnfilteredMessage().split(" ");
                        if (parts.length >= 1) {
                            String comando = parts[0].toLowerCase();
                            comando = comando.replaceFirst(":", "");
                            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                                 PreparedStatement statement = connection.prepareStatement("SELECT COUNT(id) as total FROM phbplugin_roomblockcmd WHERE room_id = ? AND comando = ?;")) {
                                statement.setInt(1, room.getId());
                                statement.setString(2, comando);
                                try (ResultSet set = statement.executeQuery()) {
                                    if (set.next()) {
                                        Integer total = set.getInt("total");
                                        if (total >= 1) {
                                            habbo.whisper(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.command.error"));
                                            return;
                                        }
                                    }
                                }
                            } catch (SQLException e) {
                                Emulator.getLogging().logSQLException(e);
                            }
                        }
                    }
                }
            }

            if (CommandHandler.handleCommand(habbo.getClient(), roomChatMessage.getUnfilteredMessage())) {
                WiredHandler.handle(WiredTriggerType.SAY_COMMAND, habbo.getRoomUnit(), habbo.getHabboInfo().getCurrentRoom(), new Object[]{roomChatMessage.getMessage()});
                roomChatMessage.isCommand = true;
                return;
            } else if(Integer.valueOf(Emulator.getConfig().getValue("phbplugin.command.not.found.error.enabled")) == 1) {
               if(roomChatMessage.getUnfilteredMessage().startsWith(":")){
                   if(roomChatMessage.getUnfilteredMessage().contains(":D") || roomChatMessage.getUnfilteredMessage().contains(":)") || roomChatMessage.getUnfilteredMessage().contains(":") ||
                           roomChatMessage.getUnfilteredMessage().contains(":c") || roomChatMessage.getUnfilteredMessage().contains(":]") || roomChatMessage.getUnfilteredMessage().contains(":[") ||
                                   roomChatMessage.getUnfilteredMessage().contains(":o") || roomChatMessage.getUnfilteredMessage().contains(":v") || roomChatMessage.getUnfilteredMessage().contains(":p") || roomChatMessage.getUnfilteredMessage().contains(": ")){
                   } else {
                       if(!roomChatMessage.getMessage().contains("emoji")) {
                           habbo.whisper(Emulator.getTexts().getValue("phbplugin.texts.command.not.found"));
                           return;
                       } else {
                           return;
                       }
                   }
               }
            }


            if (!ignoreWired) {
                if (WiredHandler.handle(WiredTriggerType.SAY_SOMETHING, habbo.getRoomUnit(), habbo.getHabboInfo().getCurrentRoom(), new Object[]{roomChatMessage.getMessage()})) {
                    habbo.getClient().sendResponse(new RoomUserWhisperComposer(new RoomChatMessage(roomChatMessage.getMessage(), habbo, habbo, roomChatMessage.getBubble())));
                    return;
                }
            }
        }

        if (!habbo.hasPermission(Permission.ACC_CHAT_NO_FLOOD)) {
            final int chatCounter = habbo.getHabboStats().chatCounter.addAndGet(1);

            if (chatCounter > 3) {
                final boolean floodRights = Emulator.getConfig().getBoolean("flood.with.rights");
                final boolean hasRights = this.room.hasRights(habbo);

                if (floodRights || !hasRights) {
                    if (this.room.getChatProtection() == 0) {
                        this.room.floodMuteHabbo(habbo, Emulator.getConfig().getInt("hotel.flood.mute.time", 30));
                        return;
                    } else if (this.room.getChatProtection() == 1 && chatCounter > 4) {
                        this.room.floodMuteHabbo(habbo, Emulator.getConfig().getInt("hotel.flood.mute.time", 30));
                        return;
                    } else if (this.room.getChatProtection() == 2 && chatCounter > 5) {
                        this.room.floodMuteHabbo(habbo, Emulator.getConfig().getInt("hotel.flood.mute.time", 30));
                        return;
                    }
                }
            }
        }

        ServerMessage prefixMessage = new OverrideRoomUserNameChangedComposer(habbo, true).compose();
        ServerMessage clearPrefixMessage = new OverrideRoomUserNameChangedComposer(habbo).compose();

        Rectangle tentRectangle = this.room.getRoomSpecialTypes().tentAt(habbo.getRoomUnit().getCurrentLocation());

        String trimmedMessage = roomChatMessage.getMessage().replaceAll("\\s+$","");

        if (trimmedMessage.isEmpty()) trimmedMessage = " ";

        roomChatMessage.setMessage(trimmedMessage);

        if (chatType == RoomChatType.WHISPER) {
            if (roomChatMessage.getTargetHabbo() == null) {
                return;
            }

            RoomChatMessage staffChatMessage = new RoomChatMessage(roomChatMessage);
            staffChatMessage.setMessage(Emulator.getTexts().getValue("phbplugin.texts.staff.view.whispers") + " " + staffChatMessage.getTargetHabbo().getHabboInfo().getUsername() + ": " + staffChatMessage.getMessage());

            final ServerMessage message = new RoomUserWhisperComposer(roomChatMessage).compose();
            final ServerMessage staffMessage = new RoomUserWhisperComposer(staffChatMessage).compose();

            for (Habbo h : this.room.getHabbos()) {
                if (h == roomChatMessage.getTargetHabbo() || h == habbo) {
                    if (!h.getHabboStats().userIgnored(habbo.getHabboInfo().getId())) {
                        if (prefixMessage != null) {
                            h.getClient().sendResponse(prefixMessage);
                        }
                        h.getClient().sendResponse(message);

                        if (clearPrefixMessage != null) {
                            h.getClient().sendResponse(clearPrefixMessage);
                        }
                    }

                    continue;
                }
                if (h.hasPermission(Permission.ACC_SEE_WHISPERS)) {
                    h.getClient().sendResponse(staffMessage);
                }
            }
        } else if (chatType == RoomChatType.TALK) {
            ServerMessage message = new RoomUserTalkComposer(roomChatMessage).compose();
            boolean noChatLimit = habbo.hasPermission(Permission.ACC_CHAT_NO_LIMIT);

            for (Habbo h : this.room.getHabbos()) {
                if ((h.getRoomUnit().getCurrentLocation().distance(habbo.getRoomUnit().getCurrentLocation()) <= this.room.getChatDistance() ||
                        h.equals(habbo) ||
                        this.room.hasRights(h) ||
                        noChatLimit) && (tentRectangle == null || RoomLayout.tileInSquare(tentRectangle, h.getRoomUnit().getCurrentLocation()))) {
                    if (!h.getHabboStats().userIgnored(habbo.getHabboInfo().getId())) {
                        if (prefixMessage != null && !h.getHabboStats().preferOldChat) {
                            h.getClient().sendResponse(prefixMessage);
                        }
                        h.getClient().sendResponse(message);
                        if (clearPrefixMessage != null && !h.getHabboStats().preferOldChat) {
                            h.getClient().sendResponse(clearPrefixMessage);
                        }
                    }
                    continue;
                }
                // Staff should be able to see the tent chat anyhow
                //showTentChatMessageOutsideTentIfPermitted(h, roomChatMessage, tentRectangle);
            }
        } else if (chatType == RoomChatType.SHOUT) {
            ServerMessage message = new RoomUserShoutComposer(roomChatMessage).compose();

            for (Habbo h : this.room.getHabbos()) {
                // Show the message
                // If the receiving Habbo has not ignored the sending Habbo
                // AND the sending Habbo is NOT in a tent OR the receiving Habbo is in the same tent as the sending Habbo
                if (!h.getHabboStats().userIgnored(habbo.getHabboInfo().getId()) && (tentRectangle == null || RoomLayout.tileInSquare(tentRectangle, h.getRoomUnit().getCurrentLocation()))) {
                    if (prefixMessage != null && !h.getHabboStats().preferOldChat) {
                        h.getClient().sendResponse(prefixMessage);
                    }
                    h.getClient().sendResponse(message);
                    if (clearPrefixMessage != null && !h.getHabboStats().preferOldChat) {
                        h.getClient().sendResponse(clearPrefixMessage);
                    }
                    continue;
                }
                // Staff should be able to see the tent chat anyhow, even when not in the same tent
                //showTentChatMessageOutsideTentIfPermitted(h, roomChatMessage, tentRectangle);
            }
        }

        if (chatType == RoomChatType.TALK || chatType == RoomChatType.SHOUT) {
            synchronized (this.room.getCurrentBots()) {
                TIntObjectIterator<Bot> botIterator = this.room.getCurrentBots().iterator();

                for (int i = this.room.getCurrentBots().size(); i-- > 0; ) {
                    try {
                        botIterator.advance();
                        Bot bot = botIterator.value();
                        bot.onUserSay(roomChatMessage);

                    } catch (NoSuchElementException e) {
                        Emulator.getLogging().logErrorLine((Object)e);
                        break;
                    }
                }
            }

            if (roomChatMessage.getBubble().triggersTalkingFurniture()) {
                THashSet<HabboItem> items = this.room.getRoomSpecialTypes().getItemsOfType(InteractionTalkingFurniture.class);

                for (HabboItem item : items) {
                    if (this.room.getLayout().getTile(item.getX(), item.getY()).distance(habbo.getRoomUnit().getCurrentLocation()) <= Emulator.getConfig().getInt("furniture.talking.range")) {
                        int count = Emulator.getConfig().getInt(item.getBaseItem().getName() + ".message.count", 0);

                        if (count > 0) {
                            int randomValue = Emulator.getRandom().nextInt(count + 1);

                            RoomChatMessage itemMessage = new RoomChatMessage(Emulator.getTexts().getValue(item.getBaseItem().getName() + ".message." + randomValue, item.getBaseItem().getName() + ".message." + randomValue + " not found!"), habbo, RoomChatMessageBubbles.getBubble(Emulator.getConfig().getInt(item.getBaseItem().getName() + ".message.bubble", RoomChatMessageBubbles.PARROT.getType())));

                            this.room.sendComposer(new RoomUserTalkComposer(itemMessage).compose());

                            try {
                                item.onClick(habbo.getClient(), this.room, new Object[0]);
                                item.setExtradata("1");
                                room.updateItemState(item);

                                Emulator.getThreading().run(() -> {
                                    item.setExtradata("0");
                                    room.updateItemState(item);
                                }, 2000);

                                break;
                            } catch (Exception e) {
                                Emulator.getLogging().logErrorLine((Object)e);
                            }
                        }
                    }
                }
            }
        }
    }
}